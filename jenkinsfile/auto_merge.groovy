/**
 * Analytics-Auto-Merge job: reviews a merge request that only adds analytics events, then approves
 * and merges it without a human, or sends it to a human with the "Analytics needs review" label.
 *
 * The MR pipeline (build_status.groovy) starts this job after all its stages succeed. The job is
 * configured as "Pipeline script from SCM" on main and runs its tools from a checkout of main, so a
 * merge request cannot change its own judge. The merge request commit is only read as git data.
 *
 * The deterministic gate (verifyAutoMergeEligibility) decides whether the merge request may be
 * merged without a human. The AI review can only veto: it runs only when the gate passes, and its
 * output never widens what the gate allows.
 *
 * Modes (AUTO_MERGE_MODE, or the global env ANALYTICS_AUTO_MERGE_MODE, which wins):
 * - off: does nothing.
 * - shadow: posts the result note with "would auto-merge: yes/no" and changes nothing else.
 * - approve: also approves an approved merge request, or adds the "Analytics needs review" label.
 * - merge: also merges an approved merge request.
 */

PROJECT_PATH = '/projects/278'
MODES = ['shadow', 'off', 'approve', 'merge']
PROCESS_SKILL = 'analytics-event-review'
MANUAL_REVIEW_LABEL = 'Analytics manual review'
NEEDS_REVIEW_LABEL = 'Analytics needs review'
// The GitLab commit status names that build_status.groovy reports
REQUIRED_STATUSES = ['Preparation', 'Event IDs', 'Event API', 'Publishing', 'iOS Package']

TRUSTED_DIR = 'trusted'
REPORTS_DIR = "${TRUSTED_DIR}/shared/build/reports"
ELIGIBILITY_REPORT = "${REPORTS_DIR}/autoMergeEligibility.json"
REVIEW_DIFF = "${REPORTS_DIR}/autoMergeDiff.patch"
REVIEW_CONTEXT = "${REPORTS_DIR}/autoMergeContext.md"
REVIEW_OUTPUT_FILE = 'review.md'
VERDICT_FILE = 'verdict.json'
REVIEW_ERROR_FILE = 'review_error.txt'
MR_REF = 'refs/remotes/origin/auto-merge-mr'

BUILD_STEP = ''
MODE = ''
STOPPED = false
MR = null
GATE = null
VERDICT = null
REVIEW_ERROR = ''
APPROVED = false

common = null

pipeline {
    agent { label 'mac-jenkins-slave-android || mac-jenkins-slave' }
    parameters {
        string(name: 'MR_IID', defaultValue: '', description: 'IID of the merge request in mobile/kmm/mobile-analytics')
        string(name: 'MR_SHA', defaultValue: '', description: 'Head commit of the merge request that the pipeline verified')
        // The first choice is the default, which applies when the MR pipeline starts the job.
        choice(name: 'AUTO_MERGE_MODE', choices: MODES, description: 'off | shadow | approve | merge')
    }
    options {
        buildDiscarder(logRotator(numToKeepStr: '50', artifactNumToKeepStr: '20'))
        // The nested Gradle builds of the gate take a few minutes, and a long AI reply about 15.
        timeout(time: 45, unit: 'MINUTES')
        skipDefaultCheckout()
    }
    environment {
        LC_ALL = 'en_US.UTF-8'
        LANG = 'en_US.UTF-8'
        JAVA_HOME = '/opt/buildtools/zulu17.42.19-ca-jdk17.0.7-macosx'
        ANDROID_HOME = '/opt/buildtools/android-sdk'
        PATH = "/opt/buildtools/zulu17.42.19-ca-jdk17.0.7-macosx/bin:/opt/brew/bin:/opt/brew/opt/gnu-sed/libexec/gnubin:/opt/brew/opt/gnu-tar/libexec/gnubin:$PATH"
    }
    post {
        failure {
            script {
                reportFailure()
            }
        }
        always {
            archiveArtifacts artifacts: "${ELIGIBILITY_REPORT},${REVIEW_CONTEXT},${REVIEW_DIFF},${REVIEW_OUTPUT_FILE},${VERDICT_FILE},${REVIEW_ERROR_FILE}", allowEmptyArchive: true
        }
        cleanup {
            cleanWs(cleanWhenFailure: true)
        }
    }
    stages {
        stage('Mode') {
            steps {
                script {
                    BUILD_STEP = 'Mode'
                    MODE = effectiveMode()
                    currentBuild.description = "!${params.MR_IID} ${MODE}"
                    if (MODE == 'off') {
                        echo 'Auto-merge is off, nothing to do'
                        STOPPED = true
                        return
                    }
                    if (!(params.MR_IID ==~ /\d+/) || !(params.MR_SHA ==~ /[0-9a-f]{40}/)) {
                        error("MR_IID must be a number and MR_SHA a full commit hash, got '${params.MR_IID}' and '${params.MR_SHA}'")
                    }
                }
            }
        }
        stage('Checkout main') {
            when { expression { !STOPPED } }
            steps {
                script {
                    BUILD_STEP = 'Checkout main'
                    // Pinned to main on purpose, so that a changed job configuration cannot run
                    // other tools. The gate needs the full history for merge bases.
                    dir(TRUSTED_DIR) {
                        checkout([
                                $class           : 'GitSCM',
                                branches         : [[name: 'refs/heads/main']],
                                userRemoteConfigs: scm.userRemoteConfigs,
                                extensions       : [[$class: 'CloneOption', shallow: false, noTags: true]],
                        ])
                    }
                    common = load("${TRUSTED_DIR}/jenkinsfile/common.groovy")
                }
            }
        }
        stage('Preconditions') {
            when { expression { !STOPPED } }
            steps {
                script {
                    BUILD_STEP = 'Preconditions'
                    STOPPED = !checkPreconditions()
                }
            }
        }
        stage('Eligibility Gate') {
            when { expression { !STOPPED } }
            steps {
                script {
                    BUILD_STEP = 'Eligibility Gate'
                    fetchMergeRequest()
                    dir(TRUSTED_DIR) {
                        sh "./gradlew --no-daemon :shared:verifyAutoMergeEligibility -PautoMergeMrSha=${params.MR_SHA}"
                    }
                    GATE = parseJson(readFile(ELIGIBILITY_REPORT))
                    echo "Gate: eligible=${GATE.eligible}, reasons=${GATE.reasons}"
                }
            }
        }
        stage('AI Review') {
            when { expression { !STOPPED && GATE?.eligible } }
            steps {
                script {
                    BUILD_STEP = 'AI Review'
                    runAiReview()
                }
            }
        }
        stage('Decide') {
            when { expression { !STOPPED } }
            steps {
                script {
                    BUILD_STEP = 'Decide'
                    decideAndAct()
                }
            }
        }
    }
}

/**
 * The global env ANALYTICS_AUTO_MERGE_MODE wins over the parameter, so that auto-merge can be
 * turned off for every run at once without a change to main.
 */
String effectiveMode() {
    String mode = (env.ANALYTICS_AUTO_MERGE_MODE ?: params.AUTO_MERGE_MODE ?: 'shadow').trim().toLowerCase()
    if (!(mode in MODES)) {
        error("Unknown auto-merge mode '${mode}', expected one of ${MODES}")
    }
    return mode
}

boolean isActing() {
    return MODE == 'approve' || MODE == 'merge'
}

/**
 * Checks the merge request state through the GitLab API.
 *
 * Most failures stop the job quietly, with a log line and no note, because the next pipeline run
 * of the merge request starts the job again. A merge request that is behind main is rebased, which
 * also starts a new pipeline run.
 *
 * @return true when the job must continue to the gate
 */
boolean checkPreconditions() {
    def response = common.botGitLabApi('GET', "${mrPath()}?include_diverged_commits_count=true")
    if (response.code != 200) {
        error("Cannot read merge request !${params.MR_IID}: HTTP ${response.code}")
    }
    MR = response.body

    if (MR.state != 'opened') return stopQuietly("the merge request is ${MR.state}")
    if (MR.draft || MR.work_in_progress) return stopQuietly('the merge request is a draft')
    if (MR.target_branch != 'main') return stopQuietly("the merge request targets ${MR.target_branch}")
    if (MR.sha != params.MR_SHA) return stopQuietly("the head moved from ${params.MR_SHA} to ${MR.sha}")
    if ((MR.labels ?: []).contains(MANUAL_REVIEW_LABEL)) return stopQuietly("the author opted out with ${MANUAL_REVIEW_LABEL}")

    List<String> statusProblems = commitStatusProblems()
    if (statusProblems) return stopQuietly("commit statuses are not all successful: ${statusProblems.join(', ')}")

    if (!(MR.title =~ /^[A-Z][A-Z0-9]*-\d+:? /).find()) {
        postNote("### Analytics auto-merge\n\n" +
                "This merge request cannot be merged automatically, because its title does not start with " +
                "a Jira key followed by a space, or by a colon and a space, for example " +
                "`AND-12345 Add the album analytics events` or `IOS-12345: Add the album analytics events`. " +
                "Change the title and run the pipeline again.")
        if (isActing()) addLabel(NEEDS_REVIEW_LABEL)
        echo 'Stopped: the title does not start with a Jira key'
        return false
    }

    if ((MR.diverged_commits_count ?: 0) > 0) {
        // The job's own rebase is the only push the bot makes. If the head is still behind after
        // that rebase, main moved again during the pipeline, and a second rebase could repeat forever.
        if (lastPushWasByBot()) {
            if (isActing()) addLabel(NEEDS_REVIEW_LABEL)
            return stopQuietly('the merge request is behind main again after the bot rebased it')
        }
        if (!isActing()) return stopQuietly('the merge request is behind main, would rebase it')
        def rebase = common.botGitLabApi('PUT', "${mrPath()}/rebase")
        return stopQuietly("the merge request is behind main, rebase requested (HTTP ${rebase.code}); the new pipeline starts this job again")
    }
    return true
}

boolean stopQuietly(String reason) {
    echo "Stopped: ${reason}"
    currentBuild.description = "!${params.MR_IID} ${MODE}: stopped"
    return false
}

/**
 * @return the required commit statuses of MR_SHA that are missing or not successful
 */
List<String> commitStatusProblems() {
    def response = common.botGitLabApi('GET', "${PROJECT_PATH}/repository/commits/${params.MR_SHA}/statuses?all=true&per_page=100")
    if (response.code != 200) {
        error("Cannot read the commit statuses of ${params.MR_SHA}: HTTP ${response.code}")
    }
    // A name can have several statuses, one for each run; the newest one counts.
    Map latest = [:]
    for (def status : response.body) {
        def previous = latest[status.name]
        if (previous == null || (status.id as long) > (previous.id as long)) {
            latest[status.name] = status
        }
    }
    List<String> problems = []
    for (String name : REQUIRED_STATUSES) {
        String state = latest[name]?.status
        if (state != 'success') {
            problems.add("${name}=${state ?: 'missing'}")
        }
    }
    return problems
}

/**
 * Finds the push that made MR_SHA the head of the merge request and checks whether the bot made it.
 */
boolean lastPushWasByBot() {
    def user = common.botGitLabApi('GET', '/user')
    if (user.code != 200) {
        error("Cannot read the bot user: HTTP ${user.code}")
    }
    def events = common.botGitLabApi('GET', "${PROJECT_PATH}/events?action=pushed&per_page=100")
    if (events.code != 200) {
        error("Cannot read the push events: HTTP ${events.code}")
    }
    for (def event : events.body) {
        if (event.push_data?.commit_to == params.MR_SHA) {
            return event.author_username == user.body.username
        }
    }
    return false
}

/**
 * Fetches main and the merge request head into the trusted checkout. Plain `sh` has no GitLab
 * credentials, so they are passed through a credential helper. The script is single-quoted so the
 * token is never interpolated into it or written to the git config.
 */
void fetchMergeRequest() {
    dir(TRUSTED_DIR) {
        withCredentials([usernamePassword(credentialsId: 'Gitlab-Access-Token', usernameVariable: 'GIT_USERNAME', passwordVariable: 'GIT_PASSWORD')]) {
            withEnv(["MR_FETCH_REFSPEC=+refs/merge-requests/${params.MR_IID}/head:${MR_REF}"]) {
                sh '''
                    GIT_TERMINAL_PROMPT=0 git -c credential.helper= \
                        -c credential.helper='!f() { echo "username=${GIT_USERNAME}"; echo "password=${GIT_PASSWORD}"; }; f' \
                        fetch --no-tags origin +refs/heads/main:refs/remotes/origin/main "$MR_FETCH_REFSPEC"
                '''
            }
        }
        if (sh(script: "git cat-file -e ${params.MR_SHA}^{commit}", returnStatus: true) != 0) {
            error("${params.MR_SHA} is not in the merge request history")
        }
    }
}

/**
 * Runs the megagradle codeReview task on the diff and context that the gate wrote.
 *
 * The task comes from the separate build in tools/ai-review, so that the main build does not
 * depend on megagradle. The task resolves relative paths against the working directory of the
 * Gradle daemon, so every path must be absolute.
 *
 * A failed review is not a job failure: the verdict is then unknown, so the merge request goes to
 * a human.
 */
void runAiReview() {
    String skillFile = common.checkoutProcessSkill(PROCESS_SKILL)
    int exitCode
    withCredentials([string(credentialsId: 'ANTHROPIC_API_KEY', variable: 'ANTHROPIC_API_KEY')]) {
        dir(TRUSTED_DIR) {
            exitCode = sh(returnStatus: true, script: "./gradlew --no-daemon -p tools/ai-review codeReview " +
                    "--skill '${skillFile}' " +
                    "--diff-file '${WORKSPACE}/${REVIEW_DIFF}' " +
                    "--context-file '${WORKSPACE}/${REVIEW_CONTEXT}' " +
                    "--output '${WORKSPACE}/${REVIEW_OUTPUT_FILE}' " +
                    "--verdict '${WORKSPACE}/${VERDICT_FILE}' " +
                    "--error-report '${WORKSPACE}/${REVIEW_ERROR_FILE}'")
        }
    }
    if (exitCode != 0) {
        REVIEW_ERROR = fileExists(REVIEW_ERROR_FILE) ? readFile(REVIEW_ERROR_FILE).trim() : "codeReview exited with ${exitCode}"
        echo "AI review failed: ${REVIEW_ERROR}"
    }
    if (fileExists(VERDICT_FILE)) {
        VERDICT = parseJson(readFile(VERDICT_FILE))
    }
}

/**
 * Parses JSON outside the CPS transform. Jenkins saves the program state at every step, and the
 * parser object is not serializable, so it must not be alive while a step such as readFile runs.
 */
@NonCPS
Map parseJson(String text) {
    return new groovy.json.JsonSlurperClassic().parseText(text) as Map
}

/**
 * The AI approves only with a complete reply that has no critical and no major finding. Any other
 * verdict, or none, is a veto.
 */
boolean isAiApproved() {
    return VERDICT != null && VERDICT.status == 'approved' && VERDICT.critical == 0 && VERDICT.major == 0
}

/**
 * Approves and merges, or labels, depending on the mode, then posts one note with the result.
 */
void decideAndAct() {
    boolean eligible = GATE?.eligible == true
    boolean approved = eligible && isAiApproved()
    String decision

    if (MODE == 'shadow') {
        decision = "Mode `shadow`: would auto-merge: **${approved ? 'yes' : 'no'}**"
    } else if (!approved) {
        addLabel(NEEDS_REVIEW_LABEL)
        decision = "Mode `${MODE}`: a human must review this merge request (label `${NEEDS_REVIEW_LABEL}` added)."
    } else {
        decision = approveAndMerge()
    }
    currentBuild.description = "!${params.MR_IID} ${MODE}: ${approved ? 'approved' : 'not approved'}"
    postNote(resultNote(eligible, decision))
}

/**
 * @return the decision line for the note
 */
String approveAndMerge() {
    def approval = common.botGitLabApi('POST', "${mrPath()}/approve", [sha: params.MR_SHA])
    if (approval.code != 201 && !approvedByBot()) {
        addLabel(NEEDS_REVIEW_LABEL)
        return "Mode `${MODE}`: could not approve (HTTP ${approval.code}: ${apiMessage(approval)}). A human must review it."
    }
    APPROVED = true
    removeLabel(NEEDS_REVIEW_LABEL)
    if (MODE == 'approve') {
        return 'Mode `approve`: approved. A human merges it.'
    }

    // Squash follows the project setting. Passing sha makes GitLab refuse to merge any other commit.
    def merge = common.botGitLabApi('PUT', "${mrPath()}/merge", [sha: params.MR_SHA, should_remove_source_branch: true])
    if (merge.code == 200) {
        notifySlack('good', "Auto-merged analytics !${params.MR_IID}: ${addedEventNames()}\n${MR.web_url}")
        return 'Mode `merge`: approved and merged.'
    }
    String problem
    switch (merge.code) {
        case 405: problem = 'GitLab cannot merge it yet, for example because a pipeline or an approval is missing'; break
        case 406: problem = 'the branch cannot be merged, for example because of a conflict'; break
        case 409: problem = 'the head changed after the review, so the reviewed commit is not the head'; break
        default: problem = 'the merge request failed'
    }
    addLabel(NEEDS_REVIEW_LABEL)
    return "Mode `merge`: approved, but could not merge: ${problem} (HTTP ${merge.code}: ${apiMessage(merge)})."
}

boolean approvedByBot() {
    def user = common.botGitLabApi('GET', '/user')
    def approvals = common.botGitLabApi('GET', "${mrPath()}/approvals")
    if (user.code != 200 || approvals.code != 200) return false
    for (def approval : (approvals.body.approved_by ?: [])) {
        if (approval.user?.username == user.body.username) return true
    }
    return false
}

String resultNote(boolean eligible, String decision) {
    StringBuilder note = new StringBuilder()
    note.append("### Analytics auto-merge\n\n")
    note.append("Commit `${truncate(params.MR_SHA, 12)}`\n\n")
    note.append("**Eligibility gate:** ${eligible ? 'eligible' : 'not eligible'}\n")
    for (def reason : (GATE?.reasons ?: [])) {
        note.append("- ${truncate(reason.toString().replace('\n', ' '), 500)}\n")
    }
    def added = GATE?.addedEvents ?: []
    if (added) {
        note.append("\n**Added events**\n\n| Event | Type | Index | Android ID | iOS ID |\n|---|---|---|---|---|\n")
        for (def event : added) {
            note.append("| ${event.name} | ${event.type} | ${event.index} | ${event.androidId ?: '-'} | ${event.iosId ?: '-'} |\n")
        }
    }
    note.append("\n**AI review:** ${aiSummary(eligible)}\n")
    if (fileExists(REVIEW_OUTPUT_FILE)) {
        note.append("\n<details><summary>AI review report</summary>\n\n${readFile(REVIEW_OUTPUT_FILE)}\n\n</details>\n")
    }
    note.append("\n**Decision:** ${decision}\n")
    note.append("\nTo keep this merge request for a human, add the label `${MANUAL_REVIEW_LABEL}`.\n")
    return note.toString()
}

String aiSummary(boolean eligible) {
    if (!eligible) return 'not run, because the gate did not pass'
    if (VERDICT == null) return "no verdict${REVIEW_ERROR ? ': ' + truncate(REVIEW_ERROR, 500) : ''}"
    return "${VERDICT.status} (critical ${VERDICT.critical}, major ${VERDICT.major}, minor ${VERDICT.minor}, info ${VERDICT.info})" +
            (isAiApproved() ? '' : ', so it vetoes the auto-merge')
}

String addedEventNames() {
    List<String> names = []
    for (def event : (GATE?.addedEvents ?: [])) {
        names.add(event.name.toString())
    }
    return names.join(', ')
}

String truncate(String text, int length) {
    return text.length() > length ? text.substring(0, length) : text
}

String mrPath() {
    return "${PROJECT_PATH}/merge_requests/${params.MR_IID}"
}

String apiMessage(Map response) {
    def body = response.body
    String message = body instanceof Map ? (body.message ?: body.error ?: '') : (body ?: '')
    return truncate(message.toString(), 300)
}

void postNote(String body) {
    def response = common.botGitLabApi('POST', "${mrPath()}/notes", [body: common.sanitizeBotNote(body)])
    if (response.code != 201) {
        error("Cannot post the note to !${params.MR_IID}: HTTP ${response.code}")
    }
}

void addLabel(String label) {
    common.botGitLabApi('PUT', mrPath(), [add_labels: label])
}

void removeLabel(String label) {
    common.botGitLabApi('PUT', mrPath(), [remove_labels: label])
}

/**
 * Sends to the channel in the global env ANALYTICS_AUTO_MERGE_SLACK_CHANNEL, or else to the
 * default channel of the Slack plugin.
 */
void notifySlack(String color, String message) {
    if (env.ANALYTICS_AUTO_MERGE_SLACK_CHANNEL) {
        slackSend channel: env.ANALYTICS_AUTO_MERGE_SLACK_CHANNEL, color: color, message: message
    } else {
        slackSend color: color, message: message
    }
}

/**
 * A failed run never approves, because nothing after a failure approves. The note tells the
 * author that a human must review the merge request.
 */
void reportFailure() {
    String message = "Analytics auto-merge failed for !${params.MR_IID} at '${BUILD_STEP}' (${env.BUILD_URL}). " +
            (APPROVED ? 'The bot approved it before the failure. Check the merge request state.' :
                    'The merge request was not approved, so a human must review it.')
    notifySlack('danger', message)
    if (common == null || !(params.MR_IID ==~ /\d+/)) {
        return
    }
    try {
        postNote("### Analytics auto-merge\n\n:x: ${message}")
        if (isActing()) addLabel(NEEDS_REVIEW_LABEL)
    } catch (Exception e) {
        echo "Cannot report the failure to the merge request: ${e.message}"
    }
}

// -----------------------------------------------------------------------------
// Setup checklist (one-time, not executed):
//
//   1. Jenkins job "Analytics-Auto-Merge":
//        - Pipeline script from SCM, repository mobile/kmm/mobile-analytics, branch main,
//          script path jenkinsfile/auto_merge.groovy. Never a branch other than main.
//        - No build triggers: build_status.groovy starts it with MR_IID and MR_SHA.
//        - Parameters come from this file; AUTO_MERGE_MODE defaults to shadow (first choice).
//        - Optional global env ANALYTICS_AUTO_MERGE_MODE (off | shadow | approve | merge) wins over
//          the parameter. Set it to off as the kill switch.
//        - Credentials: Analytics-Bot-Token (secret text), ANTHROPIC_API_KEY (secret text),
//          Gitlab-Access-Token (git fetch and the process-skills clone).
//        - Approve the script signatures if the sandbox asks (groovy.json.JsonOutput.toJson).
//
//   2. Bot: a project access token on project 278, named analytics-bot, role Developer, scope api.
//      Store it as Analytics-Bot-Token. Rotate it before it expires.
//
//   3. GitLab project 278 settings:
//        - Merge requests: pipelines must succeed; fast-forward merge; approvals are reset on push
//          (remove all approvals when commits are added); the author cannot approve; approval rules
//          cannot be overridden per merge request.
//        - Approval rule: 1 approval required; eligible approvers are the team and analytics-bot.
//        - Protected branch main: Developers may merge, nobody may push.
//
//   4. Labels on project 278: "Analytics manual review" (author opt-out) and "Analytics needs review"
//      (set by this job when a human must review).
//
//   5. Slack: set the global env ANALYTICS_AUTO_MERGE_SLACK_CHANNEL to the analytics channel, or the
//      job posts to the Slack plugin's default channel. It posts every auto-merge and every failure.
//
//   6. Loop prevention:
//        - The job has no comment trigger. Its notes pass through common.sanitizeBotNote(), so they
//          never contain the build_status or publish trigger phrases.
//        - The only push the bot makes is a rebase. If the head is behind main again after a bot
//          rebase, the job labels the merge request instead of rebasing again.
// -----------------------------------------------------------------------------
