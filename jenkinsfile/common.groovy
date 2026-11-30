/**
 * This file is a common module that hosts methods that are called by different CI/CD scripts.
 */



/**
 * Get the MergeRequest ID for CI
 * @return MR number if job is triggered in CI. Otherwise return null.
 */
def getMrNumberInCI() {
    def branchName = env.BRANCH_NAME
    if (branchName != null && branchName.startsWith('MR-')) {
        return branchName.replace('MR-', '')
    } else {
        return null
    }
}

/**
 * Get MergeRequest ID for CD
 *
 * @return MR Number if job is triggered in CD. Otherwise return null.
 */
def getMrNumberInCD() {
    return env.gitlabMergeRequestIid
}

/**
 * send message to GitLab MR comment
 * @param message message to send
 */
void sendToMR(String message) {
    println("####### Entering common.sendToMR() #######")

    def mrNumber = getMrNumberInCD()
    if (mrNumber == null) {
        mrNumber = getMrNumberInCI()
    }

    String projectID = "278"
    if (mrNumber != null && !mrNumber.isEmpty()) {
        withCredentials([usernamePassword(credentialsId: 'Gitlab-Access-Token', usernameVariable: 'USERNAME', passwordVariable: 'TOKEN')]) {
            env.MARKDOWN_LINK = message
            env.MERGE_REQUEST_URL = "${env.GITLAB_BASE_URL}/api/v4/projects/${projectID}/merge_requests/${mrNumber}/notes"
            sh 'curl --request POST --header PRIVATE-TOKEN:$TOKEN --form body=\"${MARKDOWN_LINK}\" ${MERGE_REQUEST_URL}'
        }
    }
}

void createTag(String tag){
    String projectID = "278"

    withCredentials([usernamePassword(credentialsId: 'Gitlab-Access-Token', usernameVariable: 'USERNAME', passwordVariable: 'TOKEN')]) {
        def tagCommand = """
            curl --request POST \
                 --header "PRIVATE-TOKEN: $TOKEN" \
                 "${env.GITLAB_BASE_URL}/api/v4/projects/${projectID}/repository/tags?tag_name=${tag}&ref=main&message=${tag}"
        """
        sh(tagCommand)
    }
}

/**
 * download jenkins build console log and save to file.
 */
void downloadJenkinsConsoleLog(String targetFile) {
    withCredentials([usernameColonPassword(credentialsId: 'Jenkins-Login', variable: 'CREDENTIALS')]) {
        sh "curl -u $CREDENTIALS ${BUILD_URL}/consoleText -o ${targetFile}"
    }
}

/**
 * Upload file to GitLab and return the GitLab link
 * @param fileName the local file to be uploaded.
 * @return file link on GitLab
 */
String uploadFileToGitLab(String fileName) {
    String link = ""
    withCredentials([usernamePassword(credentialsId: 'Gitlab-Access-Token', usernameVariable: 'USERNAME', passwordVariable: 'TOKEN')]) {
        final String response = sh(script: "curl -s --request POST --header PRIVATE-TOKEN:$TOKEN --form file=@${fileName} ${env.GITLAB_BASE_URL}/api/v4/projects/278/uploads", returnStdout: true).trim()
        link = new groovy.json.JsonSlurperClassic().parseText(response).markdown
        return link
    }
    return link
}

/**
 * Check if this build is triggered by a GitLab Merge Request.
 * @return true if this build is triggered by a GitLab MR. False if this build is triggerd
 * by a plain git push.
 * This method can be used for both CI and CD pipeline.
 */
private boolean hasGitLabMergeRequest() {
    def hasMergeRequestInCD = env.gitlabMergeRequestIid != null && !env.gitlabMergeRequestIid.isEmpty()
    def hasMergeRequestInCI = env.BRANCH_NAME != null && env.BRANCH_NAME.startsWith('MR-')

    return hasMergeRequestInCD || hasMergeRequestInCI
}

/**
 * Clone the Android process-skills repo into the workspace and return the path of one skill file.
 *
 * The AI review feeds a SKILL.md to the Claude API through Gradle. The skills live in
 * mobile/android/android-process-skills, not in this repository, so they are fetched per build.
 * `main` is tracked on purpose: a skill fix reaches CI on the next build with no change needed here.
 *
 * @param skillName directory name under plugins/mega/skills, e.g. 'analytics-event-review'
 * @return path of that skill's SKILL.md
 */
String checkoutProcessSkill(String skillName) {
    String dir = "${WORKSPACE}/.process-skills"
    // The empty credential.helper turns off the macOS keychain helper, which cannot open the
    // locked keychain of the Jenkins user. The token comes from GIT_ASKPASS.
    withCredentials([gitUsernamePassword(credentialsId: 'Gitlab-Access-Token', gitToolName: 'Default')]) {
        sh """
            rm -rf ${dir}
            git -c credential.helper= clone --depth 1 --branch main ${env.GITLAB_BASE_URL}/mobile/android/android-process-skills.git ${dir}
        """
    }
    String skillFile = "${dir}/plugins/mega/skills/${skillName}/SKILL.md"
    if (!fileExists(skillFile)) {
        error("Process skill not found after clone: ${skillFile}")
    }
    println("[process-skills] ${skillName} -> ${skillFile}")
    return skillFile
}

/**
 * Call the GitLab REST API as the analytics bot (Analytics-Bot-Token credential).
 *
 * The shell reads the token, the URL and the payload from the environment, so the token is never
 * interpolated into the script or written to the build log.
 *
 * @param method HTTP method, e.g. 'GET'
 * @param path path after /api/v4, e.g. '/projects/278/merge_requests/12'
 * @param payload request body, sent as JSON, or null for none
 * @return [code: HTTP status code, or 0 if curl failed, body: the parsed JSON response, or null]
 */
Map botGitLabApi(String method, String path, Map payload = null) {
    String payloadFile = "${WORKSPACE}/.gitlab_api_payload.json"
    String responseFile = "${WORKSPACE}/.gitlab_api_response.json"
    if (payload != null) {
        writeFile(file: payloadFile, text: groovy.json.JsonOutput.toJson(payload))
    }
    String code = ''
    withCredentials([string(credentialsId: 'Analytics-Bot-Token', variable: 'BOT_TOKEN')]) {
        withEnv([
                "GITLAB_API_METHOD=${method}",
                "GITLAB_API_URL=${env.GITLAB_BASE_URL}/api/v4${path}",
                "GITLAB_API_PAYLOAD=${payload != null ? payloadFile : ''}",
                "GITLAB_API_RESPONSE=${responseFile}",
        ]) {
            code = sh(returnStdout: true, script: '''
                set +x
                rm -f "$GITLAB_API_RESPONSE"
                if [ -n "$GITLAB_API_PAYLOAD" ]; then
                    curl -s -o "$GITLAB_API_RESPONSE" -w '%{http_code}' --request "$GITLAB_API_METHOD" \
                        --header "PRIVATE-TOKEN: $BOT_TOKEN" --header "Content-Type: application/json" \
                        --data @"$GITLAB_API_PAYLOAD" "$GITLAB_API_URL" || true
                else
                    curl -s -o "$GITLAB_API_RESPONSE" -w '%{http_code}' --request "$GITLAB_API_METHOD" \
                        --header "PRIVATE-TOKEN: $BOT_TOKEN" "$GITLAB_API_URL" || true
                fi
            ''').trim()
        }
    }
    def body = null
    if (fileExists(responseFile)) {
        String text = readFile(responseFile)
        try {
            body = text ? new groovy.json.JsonSlurperClassic().parseText(text) : null
        } catch (Exception ignored) {
            body = text
        }
    }
    sh "rm -f '${payloadFile}' '${responseFile}'"
    println("[gitlab] ${method} ${path} -> HTTP ${code}")
    return [code: code.isInteger() ? code.toInteger() : 0, body: body]
}

/**
 * Remove text from a bot note that would start a Jenkins job or mention a GitLab user.
 *
 * Bot notes quote text that the merge request author controls: commit titles, event names and the
 * AI report about the diff. A quoted trigger phrase would start the build or publish job from the
 * bot's own note, and a quoted @mention would notify a user.
 *
 * @param text note body
 * @return the body with every trigger phrase replaced and every @mention broken
 */
String sanitizeBotNote(String text) {
    return (text ?: '')
            .replaceAll(/(?i)build[_\s-]*(kmm[_\s-]*analytics|ka)\b/, '[build command removed]')
            .replaceAll(/(?i)jenkins\s+rebuild/, '[build command removed]')
            .replaceAll(/(?<![\w`])@(?=[\w.-])/, '@​')
}


return this