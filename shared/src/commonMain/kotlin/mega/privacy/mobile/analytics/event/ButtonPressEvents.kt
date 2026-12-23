package mega.privacy.mobile.analytics.event

import mega.privacy.mobile.analytics.annotations.ButtonPressEvent

@ButtonPressEvent(
    buttonName = "DeleteAlbumCancelButton",
    screen = "PhotoScreen",
    dialog = "DeleteAlbumsConfirmationDialog"
)
interface DeleteAlbumCancelButtonPressed

@ButtonPressEvent(
    buttonName = "DeleteAlbumConfirmButton",
    screen = "PhotoScreen",
    dialog = "DeleteAlbumsConfirmationDialog"
)
interface DeleteAlbumConfirmButtonPressed

@ButtonPressEvent(
    buttonName = "Send decryption key separately folder",
)
interface LinkSendDecryptionKeyFolderButtonPressed

@ButtonPressEvent(
    buttonName = "Send decryption key separately file",
)
interface LinkSendDecryptionKeyFileButtonPressed

@ButtonPressEvent(
    buttonName = "Set expiry date for folder"
)
interface LinkSetExpiryDateFolderButtonPressed

@ButtonPressEvent(
    buttonName = "Set expiry date for file"
)
interface LinkSetExpiryDateFileButtonPressed

@ButtonPressEvent(
    buttonName = "Set password for folder"
)
interface LinkSetPasswordFolderButtonPressed

@ButtonPressEvent(
    buttonName = "Set password for file"
)
interface LinkSetPasswordFileButtonPressed

@ButtonPressEvent(
    buttonName = "Confirm password for folder"
)
interface LinkConfirmPasswordFolderButtonPressed

@ButtonPressEvent(
    buttonName = "Confirm password for file"
)
interface LinkConfirmPasswordFileButtonPressed

@ButtonPressEvent(
    buttonName = "Reset password tapped for folder"
)
interface LinkResetPasswordFolderButtonPressed

@ButtonPressEvent(
    buttonName = "Reset password tapped for file"
)
interface LinkResetPasswordFileButtonPressed

@ButtonPressEvent(
    buttonName = "Remove password tapped for folder"
)
interface LinkRemovePasswordFolderButtonPressed

@ButtonPressEvent(
    buttonName = "Remove password tapped for file"
)
interface LinkRemovePasswordFileButtonPressed

@ButtonPressEvent(
    buttonName = "Pro feature see plans tapped for folder",
    dialog = "LinkProFeatureSeePlanFolderDialog"
)
interface LinkProFeatureSeePlanFolderButtonPressed

@ButtonPressEvent(
    buttonName = "Pro feature see plans tapped for file",
    dialog = "LinkProFeatureSeePlanFileDialog"
)
interface LinkProFeatureSeePlanFileButtonPressed

@ButtonPressEvent(
    buttonName = "Pro feature see plans not now tapped for folder",
    dialog = "LinkProFeatureSeeNotNowPlanFolderDialog"
)
interface LinkProFeatureSeeNotNowPlanFolderButtonPressed

@ButtonPressEvent(
    buttonName = "Pro feature see plans not now tapped for file",
    dialog = "LinkProFeatureSeeNotNowPlanFileDialog"
)
interface LinkProFeatureSeeNotNowPlanFileButtonPressed

@ButtonPressEvent(
    buttonName = "Forgot Passcode"
)
interface ForgotPasscodeButtonPressed

@ButtonPressEvent(
    buttonName = "Logout"
)
interface PasscodeLogoutButtonPressed

@ButtonPressEvent(
    buttonName = "InAppUpdate Update"
)
interface InAppUpdateUpdateButtonPressed

@ButtonPressEvent(
    buttonName = "InAppUpdate Cancel"
)
interface InAppUpdateCancelButtonPressed

@ButtonPressEvent(
    buttonName = "InAppUpdate Restart"
)
interface InAppUpdateRestartButtonPressed

@ButtonPressEvent(
    buttonName = "Docs",
    screen = "Home screen"
)
interface HomeScreenDocsTilePressed

@ButtonPressEvent(
    buttonName = "Audio",
    screen = "Home screen"
)
interface HomeScreenAudioTilePressed

@ButtonPressEvent(
    buttonName = "Videos",
    screen = "Home screen"
)
interface HomeScreenVideosTilePressed

@ButtonPressEvent(
    buttonName = "Full screen",
    screen = "Video player controller"
)
interface VideoPlayerFullScreenPressed

@ButtonPressEvent(
    buttonName = "Original",
    screen = "Video player controller"
)
interface VideoPlayerOriginalPressed

@ButtonPressEvent(
    buttonName = "Speed Option 0.25X",
    screen = "Video player controller",
    dialog = "SpeedSelectedPopup"
)
interface VideoSpeedOptionPressed_0_25X

@ButtonPressEvent(
    buttonName = "Speed Option 0.5X",
    screen = "Video player controller",
    dialog = "SpeedSelectedPopup"
)
interface SpeedOption0_5XPressed

@ButtonPressEvent(
    buttonName = "Speed Option 0.75X",
    screen = "Video player controller",
    dialog = "SpeedSelectedPopup"
)
interface VideoSpeedOptionPressed_0_75X

@ButtonPressEvent(
    buttonName = "Speed Option 1X",
    screen = "Video player controller",
    dialog = "SpeedSelectedPopup"
)
interface VideoSpeedOptionPressed_1X

@ButtonPressEvent(
    buttonName = "Speed Option 1.25X",
    screen = "Video player controller",
    dialog = "SpeedSelectedPopup"
)
interface VideoSpeedOptionPressed_1_25X

@ButtonPressEvent(
    buttonName = "Speed Option 1.5X",
    screen = "Video player controller",
    dialog = "SpeedSelectedPopup"
)
interface SpeedOption1_5XPressed

@ButtonPressEvent(
    buttonName = "Speed Option 1.75X",
    screen = "Video player controller",
    dialog = "SpeedSelectedPopup"
)
interface VideoSpeedOptionPressed_1_75X

@ButtonPressEvent(
    buttonName = "Speed Option 2X",
    screen = "Video player controller",
    dialog = "SpeedSelectedPopup"
)
interface SpeedOption2XPressed

@ButtonPressEvent(
    buttonName = "Off Option",
    screen = "Video player controller",
    dialog = "AddSubtitleDialog"
)
interface OffOptionForHideSubtitlePressed

@ButtonPressEvent(
    buttonName = "Auto Match Subtitle Option",
    screen = "Video player controller",
    dialog = "AddSubtitleDialog"
)
interface AutoMatchSubtitleOptionPressed

@ButtonPressEvent(
    buttonName = "Add Subtitles Option",
    screen = "Video player controller",
    dialog = "AddSubtitleDialog"
)
interface AddSubtitlesOptionPressed

@ButtonPressEvent(
    buttonName = "Search Mode",
    screen = "SelectSubtitleView"
)
interface SearchModeEnablePressed

@ButtonPressEvent(
    buttonName = "Add Subtitle",
    screen = "SelectSubtitleView"
)
interface AddSubtitlePressed

@ButtonPressEvent(
    buttonName = "Cancel Select Subtitle",
    screen = "SelectSubtitleView"
)
interface CancelSelectSubtitlePressed

@ButtonPressEvent(
    buttonName = "Loop Button",
    screen = "Video player controller"
)
interface LoopButtonPressed

@ButtonPressEvent(
    buttonName = "Lock Button",
    screen = "Video player controller"
)
interface LockButtonPressed

@ButtonPressEvent(
    buttonName = "Unlock Button",
    screen = "Video player controller"
)
interface UnlockButtonPressed

@ButtonPressEvent(
    buttonName = "Snapshot Button",
    screen = "Video player controller"
)
interface SnapshotButtonPressed

@ButtonPressEvent(
    buttonName = "Create Album Dialog Button",
    screen = "Photos screen album tab",
)
interface CreateAlbumDialogButtonPressed

@ButtonPressEvent(
    buttonName = "Add Items to New Album FAB",
    screen = "Select photos screen",
)
interface AddItemsToNewAlbumFAB

@ButtonPressEvent(
    buttonName = "Add Items to New Album Button",
    screen = "Select photos screen",
)
interface AddItemsToNewAlbumButton

@ButtonPressEvent(
    buttonName = "Add Items to Existing Album FAB",
    screen = "Select photos screen",
)
interface AddItemsToExistingAlbumFAB

@ButtonPressEvent(
    buttonName = "Remove Items from Album Button",
    screen = "Album content screen",
)
interface RemoveItemsFromAlbumDialogButton

@ButtonPressEvent(
    buttonName = "Slideshow preference repeat ON toggle",
    screen = "Slideshow settings screen"
)
class SlideshowSettingRepeatOnButton

@ButtonPressEvent(
    buttonName = "Slideshow preference repeat OFF toggle",
    screen = "Slideshow settings screen"
)
class SlideshowSettingRepeatOffButton

@ButtonPressEvent(
    buttonName = "Slideshow preference videos ON toggle",
    screen = "Slideshow settings screen"
)
class SlideshowSettingVideosOnButton

@ButtonPressEvent(
    buttonName = "Slideshow preference videos OFF toggle",
    screen = "Slideshow settings screen"
)
class SlideshowSettingVideosOffButton

@ButtonPressEvent(
    buttonName = "Slideshow mute button",
    screen = "Slideshow screen"
)
class SlideshowMuteButton

@ButtonPressEvent(
    buttonName = "Slideshow unmute button",
    screen = "Slideshow screen"
)
class SlideshowUnmuteButton

@ButtonPressEvent(
    buttonName = "Slideshow preference speed slow 8s",
    screen = "Slideshow settings screen",
    dialog = "SlideshowSpeedDialog"
)
interface SlideshowSettingSpeedSlowButton

@ButtonPressEvent(
    buttonName = "Slideshow preference speed normal 4s",
    screen = "Slideshow settings screen",
    dialog = "SlideshowSpeedDialog"
)
interface SlideshowSettingSpeedNormalButton

@ButtonPressEvent(
    buttonName = "Slideshow preference speed fast 2s",
    screen = "Slideshow settings screen",
    dialog = "SlideshowSpeedDialog"
)
interface SlideshowSettingSpeedFastButton

@ButtonPressEvent(
    buttonName = "Slideshow preference speed very slow 15s",
    screen = "Slideshow settings screen",
    dialog = "SlideshowSpeedDialog"
)
interface SlideshowSettingSpeedVerySlowButton

@ButtonPressEvent(
    buttonName = "Slideshow preference order shuffle",
    screen = "Slideshow settings screen",
    dialog = "SlideshowOrderDialog"
)
interface SlideshowSettingOrderShuffleButton

@ButtonPressEvent(
    buttonName = "Slideshow preference order newest",
    screen = "Slideshow settings screen",
    dialog = "SlideshowOrderDialog"
)
interface SlideshowSettingOrderNewestButton

@ButtonPressEvent(
    buttonName = "Slideshow preference order oldest",
    screen = "Slideshow settings screen",
    dialog = "SlideshowOrderDialog"
)
interface SlideshowSettingOrderOldestButton

@ButtonPressEvent(
    buttonName = "Scheduled meeting recurrence option",
    screen = "Scheduled meeting options screen"
)
interface ScheduledMeetingSettingRecurrenceButton

@ButtonPressEvent(
    buttonName = "Scheduled meeting enable meeting link option",
    screen = "Scheduled meeting options screen"
)
interface ScheduledMeetingSettingEnableMeetingLinkButton

@ButtonPressEvent(
    buttonName = "Scheduled meeting enable send calendar invite option",
    screen = "Scheduled meeting options screen"
)
interface ScheduledMeetingSettingSendCalendarInviteButton

@ButtonPressEvent(
    buttonName = "Scheduled meeting create confirmation button",
    screen = "Scheduled meeting options screen"
)
interface ScheduledMeetingCreateConfirmButton

@ButtonPressEvent(
    buttonName = "Scheduled meeting share meeting link button",
    screen = "Scheduled meeting info screen"
)
interface ScheduledMeetingShareMeetingLinkButton

@ButtonPressEvent(
    buttonName = "Scheduled meeting reminder notification join button",
    dialog = "Scheduled meeting reminder notification"
)
interface ScheduledMeetingReminderNotificationJoinButton

@ButtonPressEvent(
    buttonName = "Scheduled meeting reminder notification message button",
    dialog = "Scheduled meeting reminder notification"
)
interface ScheduledMeetingReminderNotificationMessageButton

@ButtonPressEvent(
    buttonName = "Scheduled meeting enable open invite option (allow non-hosts to add participants)",
    screen = "Scheduled meeting options and info screens"
)
interface ScheduledMeetingSettingEnableOpenInviteButton

@ButtonPressEvent(
    buttonName = "Waiting room enable option",
    screen = "Scheduled meeting options and info screens"
)
interface WaitingRoomEnableButton

@ButtonPressEvent(
    buttonName = "Waiting room leave button",
    screen = "Waiting room screen"
)
interface WaitingRoomLeaveButton

@ButtonPressEvent(
    buttonName = "Scheduled meeting join as a guest button",
    screen = "Join as a guest screen"
)
interface ScheduledMeetingJoinGuestButton

@ButtonPressEvent(
    buttonName = "Create album FAB",
    screen = "Photos screen albums tab"
)
interface CreateAlbumFAB

@ButtonPressEvent(
    buttonName = "Album photos selection filter all locations",
    screen = "Album photos selection screen",
    dialog = "Album photos selection select location dialog"
)
interface AlbumPhotosSelectionAllLocationsButton

@ButtonPressEvent(
    buttonName = "Album photos selection filter cloud drive",
    screen = "Album photos selection screen",
    dialog = "Album photos selection select location dialog"
)
interface AlbumPhotosSelectionCloudDriveButton

@ButtonPressEvent(
    buttonName = "Album photos selection filter camera uploads",
    screen = "Album photos selection screen",
    dialog = "Album photos selection select location dialog"
)
interface AlbumPhotosSelectionCameraUploadsButton

@ButtonPressEvent(
    buttonName = "Album add photos FAB",
    screen = "Album content screen"
)
interface AlbumAddPhotosFAB

@ButtonPressEvent(
    buttonName = "View Pro plans",
    screen = "Onboarding Pro Plan Upselling dialog - Variant A"
)
interface OnboardingUpsellingDialogVariantAViewProPlansButton

@ButtonPressEvent(
    buttonName = "Buy Pro plan",
    screen = "Onboarding Pro Plan Upselling dialog - Variant B"
)
interface OnboardingUpsellingDialogVariantBBuyProPlanButton

@ButtonPressEvent(
    buttonName = "Album import Save to Cloud Drive",
    screen = "Album import screen"
)
interface AlbumImportSaveToCloudDriveButton

@ButtonPressEvent(
    buttonName = "Album import Save to Device",
    screen = "Album import screen"
)
interface AlbumImportSaveToDeviceButton

@ButtonPressEvent(
    buttonName = "Albums storage overquota upgrade account button",
    dialog = "Albums Storage Over Quota"
)
interface AlbumsStorageOverQuotaUpgradeAccountButton

@ButtonPressEvent(
    buttonName = "Transfer overquota upgrade account button",
    dialog = "Transfer Over Quota Dialog"
)
interface TransferOverQuotaUpgradeAccountButton

@ButtonPressEvent(
    buttonName = "Android Sync Get Started button"
)
interface AndroidSyncGetStartedButton

@ButtonPressEvent(
    buttonName = "Android Sync Start Sync button"
)
interface AndroidSyncStartSyncButton

@ButtonPressEvent(
    buttonName = "Android Sync FAB button"
)
interface AndroidSyncFABButton

@ButtonPressEvent(
    buttonName = "iOS Start conversation button",
    screen = "iOS Home screen"
)
interface IOSStartConversationButton

@ButtonPressEvent(
    buttonName = "iOS Upload files button",
    screen = "iOS Home screen"
)
interface IOSUploadFilesButton

@ButtonPressEvent(
    buttonName = "Device Center entrypoint button",
    screen = "Home screen"
)
interface DeviceCenterEntrypointButton

@ButtonPressEvent(
    buttonName = "Device Center save new device name button",
    screen = "Device Center screen"
)
interface DeviceCenterSaveNewDeviceNameButton

@ButtonPressEvent(
    buttonName = "Device Center device options button",
    screen = "Device Center screen"
)
interface DeviceCenterDeviceOptionsButton

@ButtonPressEvent(
    buttonName = "Add attachment button",
    screen = "Chat Conversation Screen"
)
interface ChatConversationAddAttachmentButtonPressed

@ButtonPressEvent(
    buttonName = "Send image files floating action button",
    screen = "Chat Conversation Screen"
)
interface ChatConversationSendImageFilesFloatingActionButtonPressed

@ButtonPressEvent(
    buttonName = "Onboarding Upselling Dialog Variant B Free Plan Continue button",
    screen = "Onboarding Pro Plan List Screen"
)
interface OnboardingUpsellingDialogVariantBFreePlanContinueButtonPressed

@ButtonPressEvent(
    buttonName = "Onboarding Upselling Dialog Variant B ProI Plan Continue button",
    screen = "Onboarding Pro Plan List Screen"
)
interface OnboardingUpsellingDialogVariantBProIPlanContinueButtonPressed

@ButtonPressEvent(
    buttonName = "Onboarding Upselling Dialog Variant B ProII Plan Continue button",
    screen = "Onboarding Pro Plan List Screen"
)
interface OnboardingUpsellingDialogVariantBProIIPlanContinueButtonPressed

@ButtonPressEvent(
    buttonName = "Onboarding Upselling Dialog Variant B ProIII Plan Continue button",
    screen = "Onboarding Pro Plan List Screen"
)
interface OnboardingUpsellingDialogVariantBProIIIPlanContinueButtonPressed

@ButtonPressEvent(
    buttonName = "Onboarding Upselling Dialog Variant B Pro Lite Plan Continue button",
    screen = "Onboarding Pro Plan List Screen"
)
interface OnboardingUpsellingDialogVariantBProLitePlanContinueButtonPressed

@ButtonPressEvent(
    buttonName = "Sign Up button on USP page",
    screen = "USP Welcome Screen"
)
interface SignUpButtonOnUSPPagePressed

@ButtonPressEvent(
    buttonName = "Sign Up button on Login page",
    screen = "Login Screen"
)
interface SignUpButtonOnLoginPagePressed

@ButtonPressEvent(
    buttonName = "Create Account button on Sign Up page",
    screen = "Sign Up Screen"
)
interface CreateAccountButtonPressed

@ButtonPressEvent(
    buttonName = "Resend Email button on Email Confirmation page",
    screen = "Email Confirmation Screen"
)
interface ResendEmailConfirmationButtonPressed

@ButtonPressEvent(
    buttonName = "Shortcut widget upload file button",
    screen = "Shortcut widget"
)
interface ShortcutWidgetUploadFileButtonPressed

@ButtonPressEvent(
    buttonName = "Shortcut widget scan document button",
    screen = "Shortcut widget"
)
interface ShortcutWidgetScanDocumentButtonPressed

@ButtonPressEvent(
    buttonName = "Shortcut widget start conversation button",
    screen = "Shortcut widget"
)
interface ShortcutWidgetStartConversationButtonPressed

@ButtonPressEvent(
    buttonName = "Shortcut widget add contact button",
    screen = "Shortcut widget"
)
interface ShortcutWidgetAddContactButtonPressed

@ButtonPressEvent(
    buttonName = "Quick access widget recents",
    screen = "Quick access widget"
)
interface QuickAccessWidgetRecentsPressed

@ButtonPressEvent(
    buttonName = "Quick access widget favourites",
    screen = "Quick access widget"
)
interface QuickAccessWidgetFavouritesPressed

@ButtonPressEvent(
    buttonName = "Quick access widget offile",
    screen = "Quick access widget"
)
interface QuickAccessWidgetOffilePressed

@ButtonPressEvent(
    buttonName = "File Type Dropdown Chip",
    screen = "Search Results Screen"
)
interface SearchFileTypeDropdownChipPressed

@ButtonPressEvent(
    buttonName = "Last Modified Dropdown Chip",
    screen = "Search Results Screen"
)
interface SearchLastModifiedDropdownChipPressed

@ButtonPressEvent(
    buttonName = "Date Added Dropdown Chip",
    screen = "Search Results Screen"
)
interface SearchDateAddedDropdownChipPressed

@ButtonPressEvent(
    buttonName = "Subscribe button",
    screen = "Subscription Screen"
)
interface SubscribeButtonPressed

@ButtonPressEvent(
    buttonName = "Subscribe button on Home screen's banner",
    screen = "Home Screen"
)
interface SubscribeButtonHomeBannerPressed

@ButtonPressEvent(
    buttonName = "Subscribe button on Settings screen's banner",
    screen = "Settings Screen"
)
interface SubscribeButtonSettingsBannerPressed

@ButtonPressEvent(
    buttonName = "Connect to VPN toggle button",
    screen = "Home Screen"
)
interface ConnectVPNTogglePressed

@ButtonPressEvent(
    buttonName = "Upgrade button on Sync list screen's empty state",
    screen = "Sync list"
)
interface SyncListEmptyStateUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "Upgrade button on Sync list screen's banner",
    screen = "Sync list"
)
interface SyncListBannerUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "Upgrade button of the Upgrade dialog on Device Center and Sync list screens",
    screen = "Device center and Sync list"
)
interface SyncFeatureUpgradeDialogUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "Cancel button of the Upgrade dialog on Device Center and Sync list screens",
    screen = "Device center and Sync list"
)
interface SyncFeatureUpgradeDialogCancelButtonPressed

@ButtonPressEvent(
    buttonName = "Login button on Login screen",
    screen = "Login Screen"
)
interface LoginButtonPressed

@ButtonPressEvent(
    buttonName = "Close button on Terms of Service screen",
    screen = "Terms of Service Screen"
)
interface TermsOfServiceCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Logout button",
)
interface LogoutButtonPressed

@ButtonPressEvent(
    buttonName = "Upgrade account buy button"
)
interface UpgradeAccountBuyButtonPressed

@ButtonPressEvent(
    buttonName = "Home FAB button",
    screen = "Home Screen"
)
interface HomeFABExpanded

@ButtonPressEvent(
    buttonName = "Home New Chat FAB",
    screen = "Home Screen"
)
interface HomeNewChatFABPressed

@ButtonPressEvent(
    buttonName = "Home Upload FAB",
    screen = "Home Screen"
)
interface HomeUploadFABPressed

@ButtonPressEvent(
    buttonName = "Home FAB button",
    screen = "Home Screen"
)
interface HomeFABClosed

@ButtonPressEvent(
    buttonName = "Start New Conversation FAB",
    screen = "Chat Screen"
)
interface ChatTabFABPressed

@ButtonPressEvent(
    buttonName = "Cloud Drive FAB button",
    screen = "Cloud Drive Screen"
)
interface CloudDriveFABPressed

@ButtonPressEvent(
    buttonName = "Cancel Subscription button"
)
interface CancelSubscriptionButtonPressed

@ButtonPressEvent(
    buttonName = "Cancel Subscription Keep plan button",
    screen = "Cancel Subscription screen"
)
interface CancelSubscriptionKeepPlanButtonPressed

@ButtonPressEvent(
    buttonName = "Cancel Subscription Continue Cancellation button",
    screen = "Cancel Subscription screen"
)
interface CancelSubscriptionContinueCancellationButtonPressed

@ButtonPressEvent(
    buttonName = "Subscription Cancellation Survey Cancel View button",
    screen = "Subscription Cancellation Survey screen"
)
interface SubscriptionCancellationSurveyCancelViewButton

@ButtonPressEvent(
    buttonName = "Subscription Cancellation Survey Cancel Subscription button",
    screen = "Subscription Cancellation Survey screen"
)
interface SubscriptionCancellationSurveyCancelSubscriptionButton

@ButtonPressEvent(
    buttonName = "Subscription Cancellation Survey Don't Cancel button",
    screen = "Subscription Cancellation Survey screen"
)
interface SubscriptionCancellationSurveyDontCancelButton

@ButtonPressEvent(
    buttonName = "Upgrade now",
    screen = "Max Call Duration Reached Modal"
)
interface MaxCallDurationReachedModal

@ButtonPressEvent(
    buttonName = "Upgrade now",
    screen = "Create Meeting"
)
interface CreateMeetingMaxDurationReached

@ButtonPressEvent(
    buttonName = "Upgrade now",
    screen = "Edit Meeting"
)
interface EditMeetingMaxDurationReached

@ButtonPressEvent(
    buttonName = "Upgrade now",
    screen = "Edit Meeting"
)
interface EditSingleOccurrenceMeetingMaxDurationReached

@ButtonPressEvent(
    buttonName = "Raise hand",
    screen = "Call Floating Panel"
)
interface CallRaiseHand

@ButtonPressEvent(
    buttonName = "Lower hand",
    screen = "Call Floating Panel"
)
interface CallLowerHand

@ButtonPressEvent(
    buttonName = "Home FAB button",
    screen = "Home Screen"
)
interface HomeFABPressed

@ButtonPressEvent(
    buttonName = "Home New Chat text",
    screen = "Home Screen"
)
interface HomeNewChatTextPressed

@ButtonPressEvent(
    buttonName = "Home Upload text",
    screen = "Home Screen"
)
interface HomeUploadTextPressed

@ButtonPressEvent(
    buttonName = "Business restrictions banner action button",
)
interface BusinessRestrictionsBannerActionButtonPressed

@ButtonPressEvent(
    buttonName = "Upgrade",
    screen = "My Account Hall"
)
interface UpgradeMyAccount

@ButtonPressEvent(
    buttonName = "Cancel upgrade",
    screen = "Upgrade Account Plan"
)
interface CancelUpgradeMyAccount

@ButtonPressEvent(
    buttonName = "Buy Pro Lite",
    screen = "Upgrade Account Plan"
)
interface BuyProLite

@ButtonPressEvent(
    buttonName = "Buy Pro I",
    screen = "Upgrade Account Plan"
)
interface BuyProI

@ButtonPressEvent(
    buttonName = "Buy Pro II",
    screen = "Upgrade Account Plan"
)
interface BuyProII

@ButtonPressEvent(
    buttonName = "Buy Pro III",
    screen = "Upgrade Account Plan"
)
interface BuyProIII

@ButtonPressEvent(
    buttonName = "Upgrade",
    screen = "Hidden Node Upgrade Screen"
)
interface HiddenNodeUpgradeUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "Close",
    screen = "Hidden Node Upgrade Screen"
)
interface HiddenNodeUpgradeCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Continue",
    screen = "Hidden Node Onboarding Screen"
)
interface HiddenNodeOnboardingContinueButtonPressed

@ButtonPressEvent(
    buttonName = "Close",
    screen = "Hidden Node Onboarding Screen"
)
interface HiddenNodeOnboardingCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Share Link Bar Button",
    screen = "Call UI - Navigation Bar"
)
interface ShareLinkBarButtonPressed

@ButtonPressEvent(
    buttonName = "Send Link To Chat",
    screen = "Call UI - Share link alert"
)
interface SendLinkToChatPressed

@ButtonPressEvent(
    buttonName = "Copy Link To Pasteboard",
    screen = "Call UI - Share link alert"
)
interface CopyLinkToPasteboardPressed

@ButtonPressEvent(
    buttonName = "Share Link",
    screen = "Call UI - Share link alert"
)
interface ShareLinkPressed

@ButtonPressEvent(
    buttonName = "Invite participants",
    screen = "Call UI - Share link alert"
)
interface InviteParticipantsPressed

@ButtonPressEvent(
    buttonName = "More",
    screen = "CallScreen"
)
interface CallUIMoreButtonPressed

@ButtonPressEvent(
    buttonName = "Invite Participants",
    screen = "CallScreen"
)
interface ParticipantListInviteParticipantRowPressed

@ButtonPressEvent(
    buttonName = "Share meeting link",
    screen = "CallScreen"
)
interface ParticipantListShareMeetingLinkPressed

@ButtonPressEvent(
    buttonName = "Learn more invite contacts ",
    screen = "Chat Screen"
)
interface InviteFriendsLearnMorePressed

@ButtonPressEvent(
    buttonName = "Invite friends",
    screen = "Chat Screen"
)
interface InviteFriendsPressed

@ButtonPressEvent(
    buttonName = "Invite contacts",
    screen = "New Chat Screen"
)
interface InviteContactsPressed

@ButtonPressEvent(
    buttonName = "Invite to MEGA",
    screen = "New Chat Screen"
)
interface InviteToMEGAPressed

@ButtonPressEvent(
    buttonName = "Group Chat",
    screen = "New Chat Screen"
)
interface GroupChatPressed

@ButtonPressEvent(
    buttonName = "Start Meeting Now",
    screen = "Meetings Landing Screen"
)
interface StartMeetingNowPressed

@ButtonPressEvent(
    buttonName = "Join Meeting",
    screen = "Meetings Landing Screen"
)
interface JoinMeetingPressed

@ButtonPressEvent(
    buttonName = "Schedule Meeting",
    screen = "Meetings Landing Screen"
)
interface ScheduleMeetingPressed

@ButtonPressEvent(
    buttonName = "Widget button to connect to the VPN"
)
interface WidgetConnectVPNButtonPressed

@ButtonPressEvent(
    buttonName = "Widget button to disconnect from the VPN"
)
interface WidgetDisconnectVPNButtonPressed

@ButtonPressEvent(
    buttonName = "Full Storage Upgrade Now Button"
)
interface FullStorageOverQuotaBannerUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "Almost Full Storage Upgrade Now Button"
)
interface AlmostFullStorageOverQuotaBannerUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "Almost Full Storage Close Banner Button"
)
interface AlmostFullStorageOverQuotaBannerCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Scan QR code Button",
    screen = "Invite Contact"
)
interface ScanQRCodeButtonPressed

@ButtonPressEvent(
    buttonName = "Invite contacts Button",
    screen = "Invite Contact"
)
interface InviteContactsButtonPressed

@ButtonPressEvent(
    buttonName = "Start your free trial"
)
interface StartFreeTrialButtonPressed

@ButtonPressEvent(
    buttonName = "Add new password item",
    screen = "Home Screen"
)
interface AddNewPasswordItemButtonPressed

@ButtonPressEvent(
    buttonName = "Copy username",
    screen = "Item Detail"
)
interface CopyUserNameButtonPressed

@ButtonPressEvent(
    buttonName = "View password",
    screen = "Item Detail"
)
interface ViewPasswordButtonPressed

@ButtonPressEvent(
    buttonName = "Copy password",
    screen = "Item Detail"
)
interface CopyPasswordButtonPressed

@ButtonPressEvent(
    buttonName = "Launch WebSite",
    screen = "Item Detail"
)
interface LaunchWebSiteButtonPressed

@ButtonPressEvent(
    buttonName = "Copy notes",
    screen = "Item Detail"
)
interface CopyNotesButtonPressed

@ButtonPressEvent(
    buttonName = "Generate password",
    screen = "Add Item"
)
interface GeneratePasswordButtonPressed

@ButtonPressEvent(
    buttonName = "Copy password",
    screen = "Generate Password Widget Screen"
)
interface GeneratePasswordCopyPasswordButtonPressed

@ButtonPressEvent(
    buttonName = "Use Capital letter ON toggle",
    screen = "Generate Password Widget Screen"
)
interface UseCapitalLettersOnTogglePressed

@ButtonPressEvent(
    buttonName = "Use Capital letter OFF toggle",
    screen = "Generate Password Widget Screen"
)
interface UseCapitalLettersOffTogglePressed

@ButtonPressEvent(
    buttonName = "Use Digits ON toggle",
    screen = "Generate Password Widget Screen"
)
interface UseDigitsOnTogglePressed

@ButtonPressEvent(
    buttonName = "Use Digits OFF toggle",
    screen = "Generate Password Widget Screen"
)
interface UseDigitsOffTogglePressed

@ButtonPressEvent(
    buttonName = "Use Symbols ON toggle",
    screen = "Generate Password Widget Screen"
)
interface UseSymbolsOnTogglePressed

@ButtonPressEvent(
    buttonName = "Use Symbols OFF toggle",
    screen = "Generate Password Widget Screen"
)
interface UseSymbolsOffTogglePressed

@ButtonPressEvent(
    buttonName = "Use password",
    screen = "Generate Password Widget Screen"
)
interface UsePasswordButtonPressed

@ButtonPressEvent(
    buttonName = "Regenerate",
    screen = "Generate Password Widget Screen"
)
interface RegenerateButtonPressed

@ButtonPressEvent(
    buttonName = "Turn on autofill toggle",
    screen = "Settings Screen"
)
interface AutofillToggleEnabled

@ButtonPressEvent(
    buttonName = "Turn off autofill toggle",
    screen = "Settings Screen"
)
interface AutofillToggleDisabled

@ButtonPressEvent(
    buttonName = "Sync folders button of the Sync Promotion Bottom Sheet",
    screen = "Sync Promotion Bottom Sheet"
)
interface SyncPromotionBottomSheetSyncFoldersButtonPressed

@ButtonPressEvent(
    buttonName = "Learn more button of the Sync Promotion Bottom Sheet",
    screen = "Sync Promotion Bottom Sheet"
)
interface SyncPromotionBottomSheetLearnMoreButtonPressed

@ButtonPressEvent(
    buttonName = "Meeting link enabled on edit scheduled meeting",
    screen = "Edit Scheduled Meeting"
)
interface EditScheduledMeetingSettingEnableMeetingLinkButton

@ButtonPressEvent(
    buttonName = "Meeting link enabled on edit scheduled meeting occurrence",
    screen = "Edit Scheduled Meeting"
)
interface EditScheduledMeetingOccurrenceSettingEnableMeetingLinkButton

@ButtonPressEvent(
    buttonName = "Send meeting link to chat",
    screen = "Share link dialog"
)
interface SendMeetingLinkToChatScheduledMeeting

@ButtonPressEvent(
    buttonName = "Share meeting link",
    screen = "Share link dialog"
)
interface ShareMeetingLinkScheduledMeeting

@ButtonPressEvent(
    buttonName = "Back up Recovery key",
    screen = "Profile screen"
)
interface BackupRecoveryKeyButtonPressed

@ButtonPressEvent(
    buttonName = "Copy",
    screen = "Recovery key screen"
)
interface RecoveryKeyCopyButtonPressed

@ButtonPressEvent(
    buttonName = "OK",
    screen = "Recovery key screen's copy dialog"
)
interface RecoveryKeyCopyOkButtonPressed

@ButtonPressEvent(
    buttonName = "Save",
    screen = "Recovery key screen"
)
interface RecoveryKeySaveButtonPressed

@ButtonPressEvent(
    buttonName = "OK",
    screen = "Recovery key screen's save dialog"
)
interface RecoveryKeySaveOkButtonPressed

@ButtonPressEvent(
    buttonName = "Why do I need a Recovery key",
    screen = "Recovery key screen"
)
interface RecoveryKeyWhyDoINeedARecoveryKeyButtonPressed

@ButtonPressEvent(
    buttonName = "Close",
    screen = "Password reminder screen"
)
interface PasswordReminderCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Test Password",
    screen = "Password reminder screen"
)
interface PasswordReminderTestPasswordButtonPressed

@ButtonPressEvent(
    buttonName = "Proceed to log out",
    screen = "Password reminder screen"
)
interface PasswordReminderProceedToLogoutButtonPressed

@ButtonPressEvent(
    buttonName = "Export recovery key",
    screen = "Password reminder screen"
)
interface PasswordReminderExportRecoveryKeyButtonPressed

@ButtonPressEvent(
    buttonName = "OK",
    screen = "Password reminder screen's export recovery key dialog"
)
interface PasswordReminderExportRecoveryKeyOkButtonPressed

@ButtonPressEvent(
    buttonName = "Confirm",
    screen = "Test Password screen"
)
interface TestPasswordConfirmButtonPressed

@ButtonPressEvent(
    buttonName = "Export recovery key",
    screen = "Test Password screen"
)
interface TestPasswordExportRecoveryKeyButtonPressed

@ButtonPressEvent(
    buttonName = "Proceed to log out",
    screen = "Test Password screen"
)
interface TestPasswordProceedToLogoutButtonPressed

@ButtonPressEvent(
    buttonName = "OK",
    screen = "Test Password screen's export recovery key dialog"
)
interface TestPasswordExportRecoveryKeyOkButtonPressed

@ButtonPressEvent(
    buttonName = "Kill Switch",
    screen = "Settings screen"
)
interface KillSwitchToggleEnabledPressed

@ButtonPressEvent(
    buttonName = "Kill Switch",
    screen = "Settings screen"
)
interface KillSwitchToggleDisabledPressed

@ButtonPressEvent(
    buttonName = "Kill Switch",
    screen = "Notification"
)
interface KillSwitchNotificationDisabledPressed

@ButtonPressEvent(
    buttonName = "Notifications",
    screen = "My Account Hall"
)
interface NotificationsEntryButtonPressed

@ButtonPressEvent(
    buttonName = "Add Participant",
    screen = "Scheduled meeting info screen"
)
interface MeetingInfoAddParticipantButtonTapped

@ButtonPressEvent(
    buttonName = "Leave meeting",
    screen = "Scheduled meeting info screen"
)
interface MeetingInfoLeaveMeetingButtonTapped

@ButtonPressEvent(
    buttonName = "Audio player queue",
    screen = "Audio player controller"
)
interface AudioPlayerQueueButtonPressed

@ButtonPressEvent(
    buttonName = "Android Sync Multi FAB Button",
    screen = "Sync list screen"
)
interface AndroidSyncMultiFABButtonPressed

@ButtonPressEvent(
    buttonName = "Android Backup FAB Button",
    screen = "Sync list screen"
)
interface AndroidBackupFABButtonPressed

@ButtonPressEvent(
    buttonName = "Android Sync select device folder button",
    screen = "Add new sync screen"
)
interface AndroidSyncSelectDeviceFolderButtonPressed

@ButtonPressEvent(
    buttonName = "Android Sync all files access permission dialog confirm button",
    screen = "Sync List and New Sync screens"
)
interface AndroidSyncAllFilesAccessDialogConfirmButtonPressed

@ButtonPressEvent(
    buttonName = "Android Sync all files access permission dialog dismiss button",
    screen = "Sync List and New Sync screens"
)
interface AndroidSyncAllFilesAccessDialogDismissButtonPressed

@ButtonPressEvent(
    buttonName = "Sync card open device folder button",
    screen = "Sync Card and Sync List"
)
interface SyncCardOpenDeviceFolderButtonPressed

@ButtonPressEvent(
    buttonName = "Sync card open MEGA folder button",
    screen = "Sync Card and Sync List"
)
interface SyncCardOpenMegaFolderButtonPressed

@ButtonPressEvent(
    buttonName = "Sync card pause/run button",
    screen = "Sync Card and Sync List"
)
interface SyncCardPauseRunButtonPressed

@ButtonPressEvent(
    buttonName = "Sync card stop button",
    screen = "Sync Card and Sync List"
)
interface SyncCardStopButtonPressed

@ButtonPressEvent(
    buttonName = "Sync card issues info button",
    screen = "Sync Card and Sync List"
)
interface SyncCardIssuesInfoButtonPressed

@ButtonPressEvent(
    buttonName = "Text editor edit button",
    screen = "Text Editor Screen"
)
interface TextEditorEditButtonPressed

@ButtonPressEvent(
    buttonName = "Copy",
    screen = "CSV editor screen",
    dialog = "CSV cell value"
)
interface CsvEditorCellValueCopyButtonPressed

@ButtonPressEvent(
    buttonName = "Save",
    screen = "CSV editor screen"
)
interface CsvEditorSaveButtonPressed

@ButtonPressEvent(
    buttonName = "Discard",
    screen = "CSV editor screen",
    dialog = "CSV discard changes"
)
interface CsvEditorDiscardChangesDiscardButtonPressed

@ButtonPressEvent(
    buttonName = "Cancel",
    screen = "CSV editor screen",
    dialog = "CSV discard changes"
)
interface CsvEditorDiscardChangesCancelButtonPressed

@ButtonPressEvent(
    buttonName = "Turn on autolock toggle",
    screen = "Settings Screen"
)
interface AutolockToggleEnabled

@ButtonPressEvent(
    buttonName = "Turn off autolock toggle",
    screen = "Settings Screen"
)
interface AutolockToggleDisabled

@ButtonPressEvent(
    buttonName = "Video playlist creation button",
    screen = "Video Section Screen"
)
interface VideoPlaylistCreationButtonPressed

@ButtonPressEvent(
    buttonName = "Open recently watched video button",
    screen = "Video Section Screen"
)
interface RecentlyWatchedOpenedButtonPressed

@ButtonPressEvent(
    buttonName = "Search button",
    screen = "Video Section Screen"
)
interface VideoSectionSearchButtonPressed

@ButtonPressEvent(
    buttonName = "Close Ads button",
    screen = "Ads banner view"
)
interface AdsBannerCloseAdsButtonPressed

@ButtonPressEvent(
    buttonName = "View pro plans",
    screen = "Ad-free dialog screen"
)
interface AdFreeDialogScreenViewProPlansButtonPressed

@ButtonPressEvent(
    buttonName = "Skip",
    screen = "Ad-free dialog screen"
)
interface AdFreeDialogScreenSkipButtonPressed

@ButtonPressEvent(
    buttonName = "Buy plan",
    screen = "Ad-free dialog screen's upgrade plan page"
)
interface AdFreeDialogUpgradeAccountPlanPageBuyButtonPressed

@ButtonPressEvent(
    buttonName = "Buy plan",
    screen = "Upgrade account plan page"
)
interface AdsUpgradeAccountPlanPageBuyButtonPressed

@ButtonPressEvent(
    buttonName = "Auto-connect VPN Toggle",
    screen = "Auto-connect VPN page"
)
interface AutoConnectVPNToggleEnablePressed

@ButtonPressEvent(
    buttonName = "Auto-connect VPN Toggle",
    screen = "Auto-connect VPN page"
)
interface AutoConnectVPNToggleDisablePressed

@ButtonPressEvent(
    buttonName = "Add Trusted Network",
    screen = "Auto-connect VPN page"
)
interface AddTrustedNetworkButtonPressed

@ButtonPressEvent(
    buttonName = "Remove Trusted Network",
    screen = "Auto-connect VPN page"
)
interface RemoveTrustedNetworkButtonPressed

@ButtonPressEvent(
    buttonName = "Skip",
    screen = "Cancellation Survey"
)
interface SkipCancellationSurveyButtonPressed

@ButtonPressEvent(
    buttonName = "Not now",
    screen = "Onboarding Initial Page Screen"
)
interface OnboardingInitialPageNotNowButtonPressed

@ButtonPressEvent(
    buttonName = "Set up MEGA",
    screen = "Onboarding Initial Page Screen"
)
interface OnboardingInitialPageSetUpMegaButtonPressed

@ButtonPressEvent(
    buttonName = "Skip set up",
    screen = "Initial launch Page Screen"
)
interface InitialLaunchSkipSetUpButtonPressed

@ButtonPressEvent(
    buttonName = "Set up MEGA",
    screen = "Initial launch Page Screen"
)
interface InitialLaunchSetUpButtonPressed

@ButtonPressEvent(
    buttonName = "Help",
    screen = "Login Page Screen"
)
interface LoginHelpButtonPressed

@ButtonPressEvent(
    buttonName = "Pause",
    screen = "Home Screen"
)
interface PauseVpnButtonPressed

@ButtonPressEvent(
    buttonName = "Resume",
    screen = "Home Screen"
)
interface ResumeVpnButtonPressed

@ButtonPressEvent(
    buttonName = "Begin network test",
    screen = "Network Test Screen"
)
interface BeginNetworkTestButtonPressed

@ButtonPressEvent(
    buttonName = "Learn more",
    screen = "Network Test Screen"
)
interface NetworkErrorLearnMoreButtonPressed

@ButtonPressEvent(
    buttonName = "Back up folders button of the Sync Promotion Bottom Sheet",
    screen = "Sync Promotion Bottom Sheet"
)
interface SyncPromotionBottomSheetBackUpFoldersButtonPressed

@ButtonPressEvent(
    buttonName = "Promotional Sheet Primary Button",
    screen = "Promotional Sheet"
)
interface PromotionalSheetPrimaryButtonPressed

@ButtonPressEvent(
    buttonName = "Promotional Sheet Secondary Button",
    screen = "Promotional Sheet"
)
interface PromotionalSheetSecondaryButtonPressed

@ButtonPressEvent(
    buttonName = "Hide Node Info Button"
)
interface HideNodeInfoButtonPressed

@ButtonPressEvent(
    buttonName = "Submit",
    screen = "Debug Logs Screen"
)
interface SubmitDebugLogsButtonPressed

@ButtonPressEvent(
    buttonName = "Folders",
    screen = "Sync List Screen"
)
interface SyncListFoldersButtonPressed

@ButtonPressEvent(
    buttonName = "Issues",
    screen = "Sync List Screen"
)
interface SyncListIssuesButtonPressed

@ButtonPressEvent(
    buttonName = "Solved Issues",
    screen = "Sync List Screen"
)
interface SyncListSolvedIssuesButtonPressed

@ButtonPressEvent(
    buttonName = "Allow LAN Connections",
    screen = "Settings Screen"
)
interface AllowLANConnectionsToggleEnabledPressed

@ButtonPressEvent(
    buttonName = "Allow LAN Connections",
    screen = "Settings Screen"
)
interface AllowLANConnectionsToggleDisabledPressed

@ButtonPressEvent(
    buttonName = "Send to chat folder link no account logged",
    screen = "Folder link"
)
interface SendToChatFolderLinkNoAccountLoggedButtonPressed

@ButtonPressEvent(
    buttonName = "Send to chat folder link",
    screen = "Folder link"
)
interface SendToChatFolderLinkButtonPressed

@ButtonPressEvent(
    buttonName = "Send to chat file link no account logged",
    screen = "File link"
)
interface SendToChatFileLinkNoAccountLoggedButtonPressed

@ButtonPressEvent(
    buttonName = "Send to chat file link",
    screen = "File link"
)
interface SendToChatFileLinkButtonPressed

@ButtonPressEvent(
    buttonName = "Archive note to self"
)
interface ArchiveNoteToSelfButtonPressed

@ButtonPressEvent(
    buttonName = "Create note to self",
    screen = "New chat"
)
interface CreateNoteToSelfButtonPressed

@ButtonPressEvent(
    buttonName = "Open note to self",
    screen = "Chats list"
)
interface OpenNoteToSelfButtonPressed

@ButtonPressEvent(
    buttonName = "Forgot password",
    screen = "Login screen"
)
interface ForgotPasswordButtonPressed

@ButtonPressEvent(
    buttonName = "Change email address",
    screen = "Login screen"
)
interface ChangeEmailAddressButtonPressed

@ButtonPressEvent(
    buttonName = "Maybe later",
    screen = "Upgrade Account Plan Screen"
)
interface MaybeLaterUpgradeAccountButtonPressed

@ButtonPressEvent(
    buttonName = "Get started for free",
    screen = "Upgrade Account Plan Screen"
)
interface GetStartedForFreeUpgradePlanButtonPressed

@ButtonPressEvent(
    buttonName = "Enable notifications",
    screen = "Notifications CTA Screen"
)
interface EnableNotificationsCTAButtonPressed

@ButtonPressEvent(
    buttonName = "Skip for now on Notifications CTA screen",
    screen = "Notifications CTA Screen"
)
interface SkipNotificationsCTAButtonPressed

@ButtonPressEvent(
    buttonName = "Don't allow button on notifications permission dialog",
    screen = "Notifications CTA Screen"
)
interface DontAllowNotificationsCTAButtonPressed

@ButtonPressEvent(
    buttonName = "Allow button on notifications permission dialog",
    screen = "Notifications CTA Screen"
)
interface AllowNotificationsCTAButtonPressed

@ButtonPressEvent(
    buttonName = "Enable camera uploads",
    screen = "Camera Backups CTA Screen"
)
interface EnableCameraBackupsCTAButtonPressed

@ButtonPressEvent(
    buttonName = "Skip for now on Camera Backups CTA screen",
    screen = "Camera Backups CTA Screen"
)
interface SkipCameraBackupsCTAButtonPressed

@ButtonPressEvent(
    buttonName = "Limited Access button on Photos permission dialog",
    screen = "Camera Backups CTA Screen"
)
interface LimitedAccessCameraBackupsCTAButtonPressed

@ButtonPressEvent(
    buttonName = "Allow Full Access button on Photos permission dialog",
    screen = "Camera Backups CTA Screen"
)
interface FullAccessCameraBackupsCTAButtonPressed

@ButtonPressEvent(
    buttonName = "Don't allow button on Photos permission dialog",
    screen = "Camera Backups CTA Screen"
)
interface DontAllowCameraBackupsCTAButtonPressed

@ButtonPressEvent(
    buttonName = "Add new credit card item",
    screen = "Home Screen"
)
interface AddNewCreditCardItemButtonPressed

@ButtonPressEvent(
    buttonName = "Save add credit card item",
    screen = "Add Credit Card Item Screen"
)
interface SaveAddCreditCardItemButtonPressed

@ButtonPressEvent(
    buttonName = "Save edit credit card item",
    screen = "Edit Credit Card Item Screen"
)
interface SaveEditCreditCardItemButtonPressed

@ButtonPressEvent(
    buttonName = "Close add credit card",
    screen = "Add Credit Card Item Screen"
)
interface AddCreditCardCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Close edit credit card",
    screen = "Edit Credit Card Item Screen"
)
interface EditCreditCardCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Discard add credit card dialog keep editing button",
    screen = "Add Credit Card Item Screen"
)
interface DiscardAddCreditCardDialogKeepEditingButtonPressed

@ButtonPressEvent(
    buttonName = "Discard edit credit card dialog keep editing button",
    screen = "Edit Credit Card Item Screen"
)
interface DiscardEditCreditCardDialogKeepEditingButtonPressed

@ButtonPressEvent(
    buttonName = "Discard add credit card dialog discard button",
    screen = "Add Credit Card Item Screen"
)
interface DiscardAddCreditCardDialogDiscardButtonPressed

@ButtonPressEvent(
    buttonName = "Discard edit credit card dialog discard button",
    screen = "Edit Credit Card Item Screen"
)
interface DiscardEditCreditCardDialogDiscardButtonPressed

@ButtonPressEvent(
    buttonName = "Edit credit card button",
    screen = "Credit Card Detail Screen"
)
interface CreditCardDetailEditButtonPressed

@ButtonPressEvent(
    buttonName = "Delete credit card button",
    screen = "Credit Card Detail Screen"
)
interface CreditCardDetailDeleteButtonPressed

@ButtonPressEvent(
    buttonName = "Copy cardholder name button",
    screen = "Credit Card Detail Screen "
)
interface CopyCardholderNameButtonPressed

@ButtonPressEvent(
    buttonName = "Copy card number button",
    screen = "Credit Card Detail Screen "
)
interface CopyCardNumberButtonPressed

@ButtonPressEvent(
    buttonName = "Copy expiration date button",
    screen = "Credit Card Detail Screen "
)
interface CopyExpirationDateButtonPressed

@ButtonPressEvent(
    buttonName = "Copy CVV button",
    screen = "Credit Card Detail Screen "
)
interface CopyCVVButtonPressed

@ButtonPressEvent(
    buttonName = "Delete credit card dialog cancel button",
    screen = "Credit Card Detail Screen "
)
interface DeleteCreditCardDialogCancelButtonPressed

@ButtonPressEvent(
    buttonName = "Delete credit card dialog delete button",
    screen = "Credit Card Detail Screen "
)
interface DeleteCreditCardDialogDeleteButtonPressed

@ButtonPressEvent(
    buttonName = "Active transfers individual play button",
    screen = "Transfers Section Screen"
)
interface ActiveTransfersIndividualPlayButtonButtonPressed

@ButtonPressEvent(
    buttonName = "Active transfers individual pause button",
    screen = "Transfers Section Screen"
)
interface ActiveTransfersIndividualPauseButtonButtonPressed

@ButtonPressEvent(
    buttonName = "Spotlight search node button",
    screen = "Spotlight search"
)
interface SpotlightNodeButtonPressed

@ButtonPressEvent(
    buttonName = "Enable Ad-blocking",
    screen = "Ad-blocking Onboarding Screen"
)
interface EnableAdBlockingOnboardingButtonPressed

@ButtonPressEvent(
    buttonName = "Skip Ad-blocking",
    screen = "Ad-blocking Onboarding Screen"
)
interface SkipAdBlockingOnboardingButtonPressed

@ButtonPressEvent(
    buttonName = "Continue setup VPN",
    screen = "VPN Setup Onboarding Screen"
)
interface ContinueSetupVPNOnboardingButtonPressed

@ButtonPressEvent(
    buttonName = "Skip setup VPN",
    screen = "VPN Setup Onboarding Screen"
)
interface SkipSetupVPNOnboardingButtonPressed

@ButtonPressEvent(
    buttonName = "Continue setup Notification",
    screen = "Notification Setup Onboarding Screen",
)
interface ContinueSetupNotificationOnboardingButtonPressed

@ButtonPressEvent(
    buttonName = "Skip setup Notification",
    screen = "Notification Setup Onboarding Screen",
)
interface SkipSetupNotificationOnboardingButtonPressed

@ButtonPressEvent(
    buttonName = "Privacy Suite Expanded",
    screen = "Menu Screen"
)
interface PrivacySuiteExpanded

@ButtonPressEvent(
    buttonName = "Upgrade for free users",
    screen = "Menu Screen"
)
interface UpgradeForFreeUsersInMenu

@ButtonPressEvent(
    buttonName = "Upgrade for paid users",
    screen = "Menu Screen"
)
interface UpgradeForPaidUsersInMenu

@ButtonPressEvent(
    buttonName = "Start MEGA VPN free trial",
    screen = "Achievements Screen"
)
interface StartMEGAVPNFreeTrial

@ButtonPressEvent(
    buttonName = "Start MEGA PWM free trial",
    screen = "Achievements Screen"
)
interface StartMEGAPWMFreeTrial

@ButtonPressEvent(
    buttonName = "Active transfers undo swipe to cancel snackbar action",
    screen = "Transfers Section Screen"
)
interface ActiveTransfersUndoSwipeToCancelSnackbarAction


@ButtonPressEvent(
    buttonName = "Failed transfers retry snackbar action",
    screen = "Transfers Section Screen"
)
interface FailedTransfersRetrySnackbarAction

@ButtonPressEvent(
    buttonName = "Edit text file action",
    screen = "The text file browser screen"
)
interface EditTextFileAction

@ButtonPressEvent(
    buttonName = "Picture in picture pressed in Video Player",
    screen = "The video player screen"
)
interface VideoPlayerPictureInPicturePressed

@ButtonPressEvent(
    buttonName = "Login button",
    screen = "USP Welcome Screen"
)
interface LoginButtonOnUSPPagePressed

@ButtonPressEvent(
    buttonName = "Accept",
    screen = "Terms of Service Screen"
)
interface AcceptTermsOfServiceButtonPressed

@ButtonPressEvent(
    buttonName = "Change email address",
    screen = "Email Confirmation Screen"
)
interface EmailConfirmationChangeEmailButtonPressed

@ButtonPressEvent(
    buttonName = "Close email confirmation screen",
    screen = "Email Confirmation Screen"
)
interface CloseEmailConfirmationButtonPressed

@ButtonPressEvent(
    buttonName = "Confirm close email confirmation screen",
    screen = "Email Confirmation Screen"
)
interface ConfirmCloseEmailConfirmationButtonPressed

@ButtonPressEvent(
    buttonName = "Cancel close email confirmation screen",
    screen = "Email Confirmation Screen"
)
interface CancelCloseEmailConfirmationButtonPressed

@ButtonPressEvent(
    buttonName = "Cloud Drive search bar",
    screen = "Cloud Drive Screen"
)
interface CloudDriveSearchBarPressed

@ButtonPressEvent(
    buttonName = "Home Screen search bar",
    screen = "Home Screen"
)
interface HomeSearchBarPressed

@ButtonPressEvent(
    buttonName = "Transfers Toolbar Widget"
)
interface TransfersToolbarWidgetPressed

@ButtonPressEvent(
    buttonName = "Cloud Drive search bar's cancel",
    screen = "Cloud Drive Screen"
)
interface CloudDriveSearchBarCancelPressed

@ButtonPressEvent(
    buttonName = "Cloud Drive empty state's `Add Files`",
    screen = "Cloud Drive Screen"
)
interface CloudDriveEmptyStateAddFilesPressed

@ButtonPressEvent(
    buttonName = "Cloud Drive parent node's more button",
    screen = "Cloud Drive Screen"
)
interface CloudDriveParentNodeMoreButtonPressed

@ButtonPressEvent(
    buttonName = "Cloud Drive child node's more button",
    screen = "Cloud Drive Screen"
)
interface CloudDriveChildNodeMoreButtonPressed

@ButtonPressEvent(
    buttonName = "Sort button"
)
interface SortButtonPressed

@ButtonPressEvent(
    buttonName = "Cloud Drive item's swipe gesture - download",
    screen = "Cloud Drive Screen"
)
interface CloudDriveSwipeGestureDownloadButtonPressed

@ButtonPressEvent(
    buttonName = "Cloud Drive item's swipe gesture - Link",
    screen = "Cloud Drive Screen"
)
interface CloudDriveSwipeGestureLinkButtonPressed

@ButtonPressEvent(
    buttonName = "Cloud Drive item's swipe gesture - Remove",
    screen = "Cloud Drive Screen"
)
interface CloudDriveSwipeGestureRemoveButtonPressed

@ButtonPressEvent(
    buttonName = "View mode button"
)
interface ViewModeButtonPressed

@ButtonPressEvent(
    buttonName = "Location filter button",
    screen = "All video screen"
)
interface LocationFilterButtonPressed

@ButtonPressEvent(
    buttonName = "Duration filter button",
    screen = "All video screen"
)
interface DurationFilterButtonPressed

@ButtonPressEvent(
    buttonName = "Favourites chip button",
    screen = "Home screen"
)
interface FavouritesChipButtonPressed

@ButtonPressEvent(
    buttonName = "Videos chip button",
    screen = "Home screen"
)
interface VideosChipButtonPressed

@ButtonPressEvent(
    buttonName = "Offline chip button",
    screen = "Home screen"
)
interface OfflineChipButtonPressed

@ButtonPressEvent(
    buttonName = "Chat chip button",
    screen = "Home screen"
)
interface ChatChipButtonPressed

@ButtonPressEvent(
    buttonName = "Back button"
)
interface BackButtonPressed

@ButtonPressEvent(
    buttonName = "Send decryption key separately folder enabled",
    screen = "share and manage link screen"
)
interface LinkSendDecryptionKeyFolderButtonEnabled

@ButtonPressEvent(
    buttonName = "Send decryption key separately file enabled",
    screen = "share and manage link screen"
)
interface LinkSendDecryptionKeyFileButtonEnabled

@ButtonPressEvent(
    buttonName = "Send decryption key separately folder disabled",
    screen = "share and manage link screen"
)
interface LinkSendDecryptionKeyFolderButtonDisabled

@ButtonPressEvent(
    buttonName = "Send decryption key separately file disabled",
    screen = "share and manage link screen"
)
interface LinkSendDecryptionKeyFileButtonDisabled

@ButtonPressEvent(
    buttonName = "Send decryption key separately album enabled",
    screen = "share and manage link screen"
)
interface LinkSendDecryptionKeyAlbumButtonEnabled

@ButtonPressEvent(
    buttonName = "Send decryption key separately album disabled",
    screen = "share and manage link screen"
)
interface LinkSendDecryptionKeyAlbumButtonDisabled

@ButtonPressEvent(
    buttonName = "Set expiry date for folder enabled",
    screen = "share and manage link screen"
)
interface LinkSetExpiryDateFolderButtonPressedEnabled

@ButtonPressEvent(
    buttonName = "Set expiry date for file enabled",
    screen = "share and manage link screen"
)
interface LinkSetExpiryDateFileButtonPressedEnabled

@ButtonPressEvent(
    buttonName = "Set expiry date for folder disabled",
    screen = "share and manage link screen"
)
interface LinkSetExpiryDateFolderButtonPressedDisabled

@ButtonPressEvent(
    buttonName = "Set expiry date for file disabled",
    screen = "share and manage link screen"
)
interface LinkSetExpiryDateFileButtonPressedDisabled

@ButtonPressEvent(
    buttonName = "Encrypt button tapped for folder",
    screen = "share and manage link screen"
)
interface LinkEncryptFolderButtonPressed

@ButtonPressEvent(
    buttonName = "Encrypt button tapped for file",
    screen = "share and manage link screen"
)
interface LinkEncryptFileButtonPressed

@ButtonPressEvent(
    buttonName = "Home FAB options button",
    screen = "Home Screen"
)
interface HomeFabOptionsButtonPressed

@ButtonPressEvent(
    buttonName = "Download button",
    screen = "Media Screen"
)
interface MediaScreenDownloadButtonPressed

@ButtonPressEvent(
    buttonName = "Link button",
    screen = "Media Screen"
)
interface MediaScreenLinkButtonPressed

@ButtonPressEvent(
    buttonName = "Respond button",
    screen = "Media Screen"
)
interface MediaScreenRespondButtonPressed

@ButtonPressEvent(
    buttonName = "Share button",
    screen = "Media Screen"
)
interface MediaScreenShareButtonPressed

@ButtonPressEvent(
    buttonName = "Trash button",
    screen = "Media Screen"
)
interface MediaScreenTrashButtonPressed

@ButtonPressEvent(
    buttonName = "More button",
    screen = "Media Screen"
)
interface MediaScreenMoreButtonPressed

@ButtonPressEvent(
    buttonName = "Add items button",
    screen = "Media Screen"
)
interface MediaScreenAlbumAddItemsButtonPressed

@ButtonPressEvent(
    buttonName = "Recents Empty State Upload Button",
    screen = "Home Screen"
)
interface RecentsEmptyStateUploadButtonPressed

@ButtonPressEvent(
    buttonName = "Recents View all Button",
    screen = "Home Screen"
)
interface RecentsViewAllButtonPressed

@ButtonPressEvent(
    buttonName = "Recents Child Node More Button",
    screen = "Home Screen"
)
interface RecentsChildNodeMoreButtonPressed

@ButtonPressEvent(
    buttonName = "Close PWM Home Banner",
    screen = "Home Screen"
)
interface PwmBannerCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Close VPN Home Banner",
    screen = "Home Screen"
)
interface VpnBannerCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Close Transfer it Home Banner",
    screen = "Home Screen"
)
interface TransferItBannerCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Open My Account Screen from Account Widget",
    screen = "Home Screen"
)
interface MyAccountHomeWidgetButtonPressed

@ButtonPressEvent(
    buttonName = "Open Upgrade Account Screen from Account Widget",
    screen = "Home Screen"
)
interface UpgradeAccountHomeWidgetButtonPressed

@ButtonPressEvent(
    buttonName = "Privacy Suite Collapsed",
    screen = "Menu Screen"
)
interface PrivacySuiteCollapsed

@ButtonPressEvent(
    buttonName = "Add to album button",
    screen = "Media Screen"
)
interface MediaScreenAddToAlbumButtonPressed

@ButtonPressEvent(
    buttonName = "Copy button",
    screen = "Media Screen"
)
interface MediaScreenCopyButtonPressed

@ButtonPressEvent(
    buttonName = "Hide button",
    screen = "Media Screen"
)
interface MediaScreenHideButtonPressed

@ButtonPressEvent(
    buttonName = "Move button",
    screen = "Media Screen"
)
interface MediaScreenMoveButtonPressed

@ButtonPressEvent(
    buttonName = "Remove link button",
    screen = "Media Screen"
)
interface MediaScreenRemoveLinkButtonPressed

@ButtonPressEvent(
    buttonName = "Date header select all button",
    screen = "Media Screen"
)
interface MediaScreenDateHeaderSelectAllPressed

@ButtonPressEvent(
    buttonName = "Audio chip button",
    screen = "Home screen"
)
interface AudiosChipButtonPressed

@ButtonPressEvent(
    buttonName = "Upload shortcut action",
    screen = "App Shortcut"
)
interface ShortcutActionUploadButtonPressed

@ButtonPressEvent(
    buttonName = "Scan document shortcut action",
    screen = "App Shortcut"
)
interface ShortcutActionScanDocumentButtonPressed

@ButtonPressEvent(
    buttonName = "Chat shortcut action",
    screen = "App Shortcut"
)
interface ShortcutActionChatButtonPressed

@ButtonPressEvent(
    buttonName = "Audio chip button",
    screen = "Home screen"
)
interface AudioChipButtonPressed

@ButtonPressEvent(
    buttonName = "Rotate to landscape",
    screen = "Video player controller"
)
interface VideoPlayerRotateToLandscapePressed

@ButtonPressEvent(
    buttonName = "Rotate to portrait",
    screen = "Video player controller"
)
interface VideoPlayerRotateToPortraitPressed

@ButtonPressEvent(
    buttonName = "Watch Ad",
    dialog = "Rewarded Ad Dialog"
)
interface RewardedAdDialogWatchAdButtonPressed

@ButtonPressEvent(
    buttonName = "Upgrade to Pro",
    dialog = "Rewarded Ad Dialog"
)
interface RewardedAdDialogUpgradeToProButtonPressed

@ButtonPressEvent(
    buttonName = "Close",
    dialog = "Rewarded Ad Dialog"
)
interface RewardedAdDialogCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Close folder link guest banner",
    screen = "Folder link"
)
interface SaveToMegaBannerCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Create a free account button in folder link guest banner",
    screen = "Folder link"
)
interface SaveToMegaBannerCreateAccountButtonPressed

@ButtonPressEvent(
    buttonName = "Log in button in folder link guest banner",
    screen = "Folder link"
)
interface SaveToMegaBannerLogInButtonPressed

@ButtonPressEvent(
    buttonName = "Close folder link guest bottom sheet",
    screen = "Folder link"
)
interface SaveToMegaBottomSheetCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Sign up button in folder link guest bottom sheet",
    screen = "Folder link"
)
interface SaveToMegaBottomSheetSignUpButtonPressed

@ButtonPressEvent(
    buttonName = "Log in button in folder link guest bottom sheet",
    screen = "Folder link"
)
interface SaveToMegaBottomSheetLogInButtonPressed

@ButtonPressEvent(
    buttonName = "RemoveContactConfirmButton",
    dialog = "RemoveContactConfirmationDialog"
)
interface RemoveContactConfirmButtonPressed

@ButtonPressEvent(
    buttonName = "RemoveContactDismissButton",
    dialog = "RemoveContactConfirmationDialog"
)
interface RemoveContactDismissButtonPressed

@ButtonPressEvent(
    buttonName = "Add Contact FAB",
    screen = "ContactListScreen",
)
interface AddContactFAB

@ButtonPressEvent(
    buttonName = "Cancel",
    screen = "CloudExplorerScreen"
)
interface CloudExplorerCancelButtonPressed

@ButtonPressEvent(
    buttonName = "Close",
    screen = "CloudExplorerScreen"
)
interface CloudExplorerCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Confirm Cloud Drive",
    screen = "CloudExplorerScreen"
)
interface CloudExplorerConfirmedCloudButtonPressed

@ButtonPressEvent(
    buttonName = "Confirm Incoming Shares",
    screen = "CloudExplorerScreen"
)
interface CloudExplorerConfirmedIncomingButtonPressed

@ButtonPressEvent(
    buttonName = "Confirm Favourites",
    screen = "CloudExplorerScreen"
)
interface CloudExplorerConfirmedFavouritesButtonPressed

@ButtonPressEvent(
    buttonName = "Confirm Chat",
    screen = "CloudExplorerScreen"
)
interface CloudExplorerConfirmedChatButtonPressed

@ButtonPressEvent(
    buttonName = "Search",
    screen = "CloudExplorerScreen"
)
interface CloudExplorerSearchButtonPressed

@ButtonPressEvent(
    buttonName = "Confirm Search",
    screen = "CloudExplorerScreen"
)
interface CloudExplorerConfirmedSearchButtonPressed

@ButtonPressEvent(
    buttonName = "Copy link",
    screen = "share and manage link screen"
)
interface LinkCopyLinkButtonPressed

@ButtonPressEvent(
    buttonName = "Copy all links",
    screen = "share and manage link screen"
)
interface LinkCopyAllLinksButtonPressed

@ButtonPressEvent(
    buttonName = "Copy decryption key",
    screen = "share and manage link screen"
)
interface LinkCopyDecryptionKeyButtonPressed

@ButtonPressEvent(
    buttonName = "Copy password",
    screen = "share and manage link screen"
)
interface LinkCopyPasswordButtonPressed

@ButtonPressEvent(
    buttonName = "Share link",
    screen = "share and manage link screen"
)
interface LinkShareButtonPressed

@ButtonPressEvent(
    buttonName = "Copyright agree",
    screen = "share and manage link screen"
)
interface LinkCopyrightAgreeButtonPressed

@ButtonPressEvent(
    buttonName = "Copyright cancel",
    screen = "share and manage link screen"
)
interface LinkCopyrightCancelButtonPressed

@ButtonPressEvent(
    buttonName = "Hidden items warning continue",
    screen = "share and manage link screen",
    dialog = "Hidden items warning"
)
interface LinkHiddenItemsContinueButtonPressed

@ButtonPressEvent(
    buttonName = "Hidden items warning cancel",
    screen = "share and manage link screen",
    dialog = "Hidden items warning"
)
interface LinkHiddenItemsCancelButtonPressed

@ButtonPressEvent(
    buttonName = "Save link settings",
    screen = "link settings screen"
)
interface LinkSettingsSaveButtonPressed

@ButtonPressEvent(
    buttonName = "Separate link and key learn more",
    screen = "link settings screen"
)
interface LinkSeparateKeyLearnMoreButtonPressed

@ButtonPressEvent(
    buttonName = "Discard changes discard",
    screen = "link settings screen",
    dialog = "Discard changes"
)
interface LinkDiscardChangesDiscardButtonPressed

@ButtonPressEvent(
    buttonName = "Discard changes cancel",
    screen = "link settings screen",
    dialog = "Discard changes"
)
interface LinkDiscardChangesCancelButtonPressed

@ButtonPressEvent(
    buttonName = "Share password share",
    screen = "share and manage link screen",
    dialog = "Share password"
)
interface LinkSharePasswordShareButtonPressed

@ButtonPressEvent(
    buttonName = "Share password not now",
    screen = "share and manage link screen",
    dialog = "Share password"
)
interface LinkSharePasswordNotNowButtonPressed

@ButtonPressEvent(
    buttonName = "Share via QR code share",
    screen = "share and manage link screen",
    dialog = "Share via QR code"
)
interface LinkQRCodeShareButtonPressed

@ButtonPressEvent(
    buttonName = "Share via QR code save",
    screen = "share and manage link screen",
    dialog = "Share via QR code"
)
interface LinkQRCodeSaveButtonPressed

@ButtonPressEvent(
    buttonName = "Locked Pro expiry date row",
    screen = "link settings screen"
)
interface LinkLockedProExpiryDateRowButtonPressed

@ButtonPressEvent(
    buttonName = "Locked Pro password row",
    screen = "link settings screen"
)
interface LinkLockedProPasswordRowButtonPressed

@ButtonPressEvent(
    buttonName = "Remove links confirmation remove",
    dialog = "Remove links confirmation"
)
interface LinkRemoveConfirmationRemoveButtonPressed

@ButtonPressEvent(
    buttonName = "Remove links confirmation cancel",
    dialog = "Remove links confirmation"
)
interface LinkRemoveConfirmationCancelButtonPressed

@ButtonPressEvent(
    buttonName = "Close without copying close",
    screen = "protected link screen",
    dialog = "Close without copying"
)
interface LinkCloseWithoutCopyingCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Close without copying go back",
    screen = "protected link screen",
    dialog = "Close without copying"
)
interface LinkCloseWithoutCopyingGoBackButtonPressed

@ButtonPressEvent(
    buttonName = "Remove link",
    screen = "link settings screen"
)
interface LinkSettingsRemoveLinkButtonPressed

@ButtonPressEvent(
    buttonName = "Tag chip",
    screen = "Search Screen"
)
interface SearchTagChipPressed

@ButtonPressEvent(
    buttonName = "Tags show all",
    screen = "Search Screen"
)
interface SearchTagsShowAllPressed

@ButtonPressEvent(
    buttonName = "Tags show less",
    screen = "Search Screen"
)
interface SearchTagsShowLessPressed

@ButtonPressEvent(
    buttonName = "Tag filter chip remove",
    screen = "Search Results Screen"
)
interface SearchTagFilterRemoved

@ButtonPressEvent(
    buttonName = "Save",
    screen = "CustomiseNavigation"
)
interface CustomiseNavigationSaveButtonPressed

@ButtonPressEvent(
    buttonName = "Reset to default",
    screen = "CustomiseNavigation"
)
interface CustomiseNavigationResetButtonPressed

@ButtonPressEvent(
    buttonName = "Upgrade button for free user",
    dialog = "Storage Almost Full Dialog"
)
interface StorageAlmostFullFreeUserUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "View all plans button for free user",
    dialog = "Storage Almost Full Dialog"
)
interface StorageAlmostFullFreeUserViewAllPlansButtonPressed

@ButtonPressEvent(
    buttonName = "Upgrade button for pro user",
    dialog = "Storage Almost Full Dialog"
)
interface StorageAlmostFullProUserUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "View all plans button for pro user",
    dialog = "Storage Almost Full Dialog"
)
interface StorageAlmostFullProUserViewAllPlansButtonPressed

@ButtonPressEvent(
    buttonName = "Upgrade button for free user",
    dialog = "Storage Full Dialog"
)
interface StorageFullFreeUserUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "View all plans button for free user",
    dialog = "Storage Full Dialog"
)
interface StorageFullFreeUserViewAllPlansButtonPressed

@ButtonPressEvent(
    buttonName = "Upgrade button for pro user",
    dialog = "Storage Full Dialog"
)
interface StorageFullProUserUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "View all plans button for pro user",
    dialog = "Storage Full Dialog"
)
interface StorageFullProUserViewAllPlansButtonPressed

@ButtonPressEvent(
    buttonName = "Upgrade button for not logged in user",
    dialog = "Transfer Almost Used Dialog"
)
interface TransferAlmostUsedNotLoggedInUserUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "View all plans button for not logged in user",
    dialog = "Transfer Almost Used Dialog"
)
interface TransferAlmostUsedNotLoggedInUserViewAllPlansButtonPressed

@ButtonPressEvent(
    buttonName = "Upgrade button for free user",
    dialog = "Transfer Almost Used Dialog"
)
interface TransferAlmostUsedFreeUserUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "View all plans button for free user",
    dialog = "Transfer Almost Used Dialog"
)
interface TransferAlmostUsedFreeUserViewAllPlansButtonPressed

@ButtonPressEvent(
    buttonName = "Upgrade button for pro user",
    dialog = "Transfer Almost Used Dialog"
)
interface TransferAlmostUsedProUserUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "View all plans button for pro user",
    dialog = "Transfer Almost Used Dialog"
)
interface TransferAlmostUsedProUserViewAllPlansButtonPressed

@ButtonPressEvent(
    buttonName = "Upgrade button for not logged in user",
    dialog = "Transfer All Used Dialog"
)
interface TransferAllUsedNotLoggedInUserUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "View all plans button for not logged in user",
    dialog = "Transfer All Used Dialog"
)
interface TransferAllUsedNotLoggedInUserViewAllPlansButtonPressed

@ButtonPressEvent(
    buttonName = "Upgrade button for free user",
    dialog = "Transfer All Used Dialog"
)
interface TransferAllUsedFreeUserUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "View all plans button for free user",
    dialog = "Transfer All Used Dialog"
)
interface TransferAllUsedFreeUserViewAllPlansButtonPressed

@ButtonPressEvent(
    buttonName = "Upgrade button for pro user",
    dialog = "Transfer All Used Dialog"
)
interface TransferAllUsedProUserUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "View all plans button for pro user",
    dialog = "Transfer All Used Dialog"
)
interface TransferAllUsedProUserViewAllPlansButtonPressed

@ButtonPressEvent(
    buttonName = "Save",
    screen = "Video Editor Screen"
)
interface VideoEditorSaveButtonPressed

@ButtonPressEvent(
    buttonName = "Trim tool",
    screen = "Video Editor Screen"
)
interface VideoEditorTrimToolPressed

@ButtonPressEvent(
    buttonName = "Crop tool",
    screen = "Video Editor Screen"
)
interface VideoEditorCropToolPressed

@ButtonPressEvent(
    buttonName = "Rotate tool",
    screen = "Video Editor Screen"
)
interface VideoEditorRotateToolPressed

@ButtonPressEvent(
    buttonName = "Speed tool",
    screen = "Video Editor Screen"
)
interface VideoEditorSpeedToolPressed

@ButtonPressEvent(
    buttonName = "Volume tool",
    screen = "Video Editor Screen"
)
interface VideoEditorVolumeToolPressed

@ButtonPressEvent(
    buttonName = "Monthly billing period",
    screen = "Upgrade Account Plan"
)
interface UpgradeAccountPlanMonthlyPeriodTogglePressed

@ButtonPressEvent(
    buttonName = "Yearly billing period",
    screen = "Upgrade Account Plan"
)
interface UpgradeAccountPlanYearlyPeriodTogglePressed

@ButtonPressEvent(
    buttonName = "Offer CTA on auto-opened offer",
    screen = "Subscription Offer Screen"
)
interface SubscriptionOfferAutoOpenCtaButtonPressed

@ButtonPressEvent(
    buttonName = "Dismiss auto-opened offer",
    screen = "Subscription Offer Screen"
)
interface SubscriptionOfferAutoOpenDismissButtonPressed

@ButtonPressEvent(
    buttonName = "View all plans on auto-opened offer",
    screen = "Subscription Offer Screen"
)
interface SubscriptionOfferAutoOpenViewAllPlansButtonPressed

@ButtonPressEvent(
    buttonName = "Offer CTA on triggered offer",
    screen = "Subscription Offer Screen"
)
interface SubscriptionOfferTriggeredCtaButtonPressed

@ButtonPressEvent(
    buttonName = "Dismiss triggered offer",
    screen = "Subscription Offer Screen"
)
interface SubscriptionOfferTriggeredDismissButtonPressed

@ButtonPressEvent(
    buttonName = "View all plans on triggered offer",
    screen = "Subscription Offer Screen"
)
interface SubscriptionOfferTriggeredViewAllPlansButtonPressed

@ButtonPressEvent(
    buttonName = "Subscription offer banner",
    screen = "Home Screen"
)
interface HomeSubscriptionOfferBannerPressed

@ButtonPressEvent(
    buttonName = "Dismiss subscription offer banner",
    screen = "Home Screen"
)
interface HomeSubscriptionOfferBannerDismissButtonPressed

@ButtonPressEvent(
    buttonName = "Subscription offer banner",
    screen = "Menu Screen"
)
interface MenuSubscriptionOfferBannerPressed

@ButtonPressEvent(
    buttonName = "Dismiss subscription offer banner",
    screen = "Menu Screen"
)
interface MenuSubscriptionOfferBannerDismissButtonPressed

@ButtonPressEvent(
    buttonName = "Explore",
    screen = "Home",
    dialog = "CustomiseNavigationTooltip"
)
interface CustomiseNavigationTooltipExploreButtonPressed

@ButtonPressEvent(
    buttonName = "Dismiss",
    screen = "Home",
    dialog = "CustomiseNavigationTooltip"
)
interface CustomiseNavigationTooltipDismissButtonPressed

@ButtonPressEvent(
    buttonName = "Purge banner Learn more",
    screen = "Cloud Drive Screen"
)
interface InactivityPurgeBannerLearnMoreButtonPressed

@ButtonPressEvent(
    buttonName = "Purge banner Close button",
    screen = "Cloud Drive Screen"
)
interface InactivityPurgeBannerCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Free User Buy Pro Lite",
    screen = "Upgrade Account Plan"
)
interface FreeUserBuyProLite

@ButtonPressEvent(
    buttonName = "Free User Buy Pro I",
    screen = "Upgrade Account Plan"
)
interface FreeUserBuyProI

@ButtonPressEvent(
    buttonName = "Free User Buy Pro II",
    screen = "Upgrade Account Plan"
)
interface FreeUserBuyProII

@ButtonPressEvent(
    buttonName = "Free User Buy Pro III",
    screen = "Upgrade Account Plan"
)
interface FreeUserBuyProIII

@ButtonPressEvent(
    buttonName = "Paid User Buy Pro Lite",
    screen = "Upgrade Account Plan"
)
interface PaidUserBuyProLite

@ButtonPressEvent(
    buttonName = "Paid User Buy Pro I",
    screen = "Upgrade Account Plan"
)
interface PaidUserBuyProI

@ButtonPressEvent(
    buttonName = "Paid User Buy Pro II",
    screen = "Upgrade Account Plan"
)
interface PaidUserBuyProII

@ButtonPressEvent(
    buttonName = "Paid User Buy Pro III",
    screen = "Upgrade Account Plan"
)
interface PaidUserBuyProIII

@ButtonPressEvent(
    buttonName = "Free User Monthly billing period",
    screen = "Upgrade Account Plan"
)
interface FreeUserUpgradeAccountPlanMonthlyPeriodTogglePressed

@ButtonPressEvent(
    buttonName = "Paid User Monthly billing period",
    screen = "Upgrade Account Plan"
)
interface PaidUserUpgradeAccountPlanMonthlyPeriodTogglePressed

@ButtonPressEvent(
    buttonName = "Free User Yearly billing period",
    screen = "Upgrade Account Plan"
)
interface FreeUserUpgradeAccountPlanYearlyPeriodTogglePressed

@ButtonPressEvent(
    buttonName = "Paid User Yearly billing period",
    screen = "Upgrade Account Plan"
)
interface PaidUserUpgradeAccountPlanYearlyPeriodTogglePressed

@ButtonPressEvent(
    buttonName = "Camera uploads button on Home screen's Do more with MEGA section",
    screen = "Home Screen"
)
interface DoMoreWithMegaCameraUploadsButtonPressed

@ButtonPressEvent(
    buttonName = "Add sync button on Home screen's Do more with MEGA section",
    screen = "Home Screen"
)
interface DoMoreWithMegaAddSyncButtonPressed

@ButtonPressEvent(
    buttonName = "Scan document button on Home screen's Do more with MEGA section",
    screen = "Home Screen"
)
interface DoMoreWithMegaScanDocumentButtonPressed

@ButtonPressEvent(
    buttonName = "Create album button on Home screen's Do more with MEGA section",
    screen = "Home Screen"
)
interface DoMoreWithMegaCreateAlbumButtonPressed

@ButtonPressEvent(
    buttonName = "Add contact button on Home screen's Do more with MEGA section",
    screen = "Home Screen"
)
interface DoMoreWithMegaAddContactButtonPressed

@ButtonPressEvent(
    buttonName = "Schedule meeting button on Home screen's Do more with MEGA section",
    screen = "Home Screen"
)
interface DoMoreWithMegaScheduleMeetingButtonPressed

@ButtonPressEvent(
    buttonName = "File link save to MEGA anchored button",
    screen = "File link"
)
interface FileLinkSaveToMegaAnchoredButtonPressed

@ButtonPressEvent(
    buttonName = "File link save to MEGA more options row",
    screen = "File link"
)
interface FileLinkSaveToMegaMoreOptionsButtonPressed

@ButtonPressEvent(
    buttonName = "File link download anchored button",
    screen = "File link"
)
interface FileLinkDownloadAnchoredButtonPressed

@ButtonPressEvent(
    buttonName = "File link download more options row",
    screen = "File link"
)
interface FileLinkDownloadMoreOptionsButtonPressed

@ButtonPressEvent(
    buttonName = "File link save to photos more options row",
    screen = "File link"
)
interface FileLinkSaveToPhotosMoreOptionsButtonPressed

@ButtonPressEvent(
    buttonName = "File link copy to offline more options row",
    screen = "File link"
)
interface FileLinkCopyToOfflineMoreOptionsButtonPressed

@ButtonPressEvent(
    buttonName = "Folder link save to MEGA anchored button",
    screen = "Folder link"
)
interface FolderLinkSaveToMegaAnchoredButtonPressed

@ButtonPressEvent(
    buttonName = "Folder link save to MEGA more options row",
    screen = "Folder link"
)
interface FolderLinkSaveToMegaMoreOptionsButtonPressed

@ButtonPressEvent(
    buttonName = "Folder link save to MEGA selection toolbar button",
    screen = "Folder link"
)
interface FolderLinkSaveToMegaSelectionToolbarButtonPressed

@ButtonPressEvent(
    buttonName = "Folder link download anchored button",
    screen = "Folder link"
)
interface FolderLinkDownloadAnchoredButtonPressed

@ButtonPressEvent(
    buttonName = "Folder link download selection toolbar button",
    screen = "Folder link"
)
interface FolderLinkDownloadSelectionToolbarButtonPressed

@ButtonPressEvent(
    buttonName = "Album link download selection toolbar button",
    screen = "Album import screen"
)
interface AlbumLinkDownloadSelectionToolbarButtonPressed

@ButtonPressEvent(
    buttonName = "Album link copy to offline more options row",
    screen = "Album import screen"
)
interface AlbumLinkCopyToOfflineMoreOptionsButtonPressed

@ButtonPressEvent(
    buttonName = "Podcast mode",
    screen = "Audio player controller"
)
interface AudioPlayerPodcastModeEnabled

@ButtonPressEvent(
    buttonName = "Music mode",
    screen = "Audio player controller"
)
interface AudioPlayerMusicModeEnabled

@ButtonPressEvent(
    buttonName = "Restart from beginning snackbar action",
    screen = "Audio player controller"
)
interface AudioPlayerRestartFromBeginning

@ButtonPressEvent(
    buttonName = "Confirm button",
    dialog = "CreateVideoPlaylistDialog"
)
interface MediaScreenCreateVideoPlaylistDialogConfirmed

@ButtonPressEvent(
    buttonName = "Sync card exclusions button",
    screen = "Sync Card and Sync List"
)
interface SyncCardExclusionsButtonPressed

@ButtonPressEvent(
    buttonName = "Android Sync manage exclusions row",
    screen = "Add new sync screen"
)
interface AndroidSyncSetupManageExclusionsButtonPressed

@ButtonPressEvent(
    buttonName = "Android Sync add exclusion button",
    screen = "Android Sync exclusions screen"
)
interface AndroidSyncExclusionsAddButtonPressed

@ButtonPressEvent(
    buttonName = "Chat message notification reply button",
    dialog = "Chat message notification"
)
interface ChatMessageNotificationReplyButtonPressed

@ButtonPressEvent(
    buttonName = "Continue where you left off widget item",
    screen = "Home Screen"
)
interface ContinueWhereLeftOffWidgetItemPressed

@ButtonPressEvent(
    buttonName = "Continue where you left off View all button",
    screen = "Home Screen"
)
interface ContinueWhereLeftOffViewAllButtonPressed

@ButtonPressEvent(
    buttonName = "Continue where you left off More card",
    screen = "Home Screen"
)
interface ContinueWhereLeftOffWidgetMoreCardPressed

@ButtonPressEvent(
    buttonName = "Continue where you left off list item",
    screen = "Continue where you left off screen"
)
interface ContinueWhereLeftOffListItemPressed

@ButtonPressEvent(
    buttonName = "More button",
    screen = "Continue where you left off screen"
)
interface ContinueWhereLeftOffMoreButtonPressed

@ButtonPressEvent(
    buttonName = "Clear button",
    screen = "Continue where you left off screen",
    dialog = "Clear history dialog"
)
interface ContinueWhereLeftOffClearHistoryDialogConfirmed

@ButtonPressEvent(
    buttonName = "Viewed links View all Button",
    screen = "Home Screen"
)
interface ViewedLinksViewAllButtonPressed

@ButtonPressEvent(
    buttonName = "Viewed links clear history confirm button",
    screen = "Viewed links screen",
    dialog = "Clear history"
)
interface ViewedLinksClearHistoryConfirmButtonPressed

@ButtonPressEvent(
    buttonName = "Viewed links remove selected confirm button",
    screen = "Viewed links screen",
    dialog = "Remove selected links"
)
interface ViewedLinksRemoveSelectedConfirmButtonPressed

@ButtonPressEvent(
    buttonName = "Customise home toolbar button",
    screen = "Home"
)
interface WidgetCustomisationToolbarButtonPressed

@ButtonPressEvent(
    buttonName = "Explore",
    screen = "Home",
    dialog = "WidgetCustomisationTooltip"
)
interface WidgetCustomisationTooltipExploreButtonPressed

@ButtonPressEvent(
    buttonName = "Dismiss",
    screen = "Home",
    dialog = "WidgetCustomisationTooltip"
)
interface WidgetCustomisationTooltipDismissButtonPressed

@ButtonPressEvent(
    buttonName = "Explore",
    dialog = "WidgetCustomisationPromo"
)
interface WidgetCustomisationPromoExploreButtonPressed

@ButtonPressEvent(
    buttonName = "Dismiss",
    dialog = "WidgetCustomisationPromo"
)
interface WidgetCustomisationPromoDismissButtonPressed

@ButtonPressEvent(
    buttonName = "Folder shortcut action",
    screen = "App Shortcut"
)
interface ShortcutActionFolderButtonPressed

@ButtonPressEvent(
    buttonName = "Open Settings",
    dialog = "HomeScreenShortcutPermissionDialog"
)
interface HomeScreenShortcutPermissionDialogOpenSettingsButtonPressed

@ButtonPressEvent(
    buttonName = "Cloud Drive empty state's `Import from another cloud`",
    screen = "Cloud Drive Screen"
)
interface CloudDriveEmptyStateImportFromAnotherCloudPressed

@ButtonPressEvent(
    buttonName = "Migration tool PSA positive button",
    dialog = "MigrationToolPsa"
)
interface MigrationToolPsaPositiveButtonPressed

@ButtonPressEvent(
    buttonName = "Close Migration tool Home Banner",
    screen = "Home Screen"
)
interface MigrationToolBannerCloseButtonPressed

@ButtonPressEvent(
    buttonName = "Clear button",
    screen = "Continue where you left off screen",
    dialog = "Clear selected files dialog"
)
interface ContinueWhereLeftOffRemoveSelectedConfirmButtonPressed

@ButtonPressEvent(
    buttonName = "Sync card progress panel",
    screen = "Sync Card and Sync List"
)
interface SyncCardProgressPanelButtonPressed

@ButtonPressEvent(
    buttonName = "Sync card review issues row",
    screen = "Sync Card and Sync List"
)
interface SyncCardReviewIssuesButtonPressed

@ButtonPressEvent(
    buttonName = "Upgrade banner button",
    screen = "Sync progress"
)
interface SyncProgressUpgradeButtonPressed

@ButtonPressEvent(
    buttonName = "Allow mobile data banner button",
    screen = "Sync progress"
)
interface SyncProgressAllowMobileDataButtonPressed

@ButtonPressEvent(
    buttonName = "Resume banner button",
    screen = "Sync progress"
)
interface SyncProgressResumeBannerButtonPressed

@ButtonPressEvent(
    buttonName = "Sync progress completed transfer more button",
    screen = "Sync progress"
)
interface SyncProgressCompletedTransferMoreButtonPressed

@ButtonPressEvent(
    buttonName = "Pinned items Add pin button",
    screen = "Home Screen"
)
interface PinnedItemsWidgetAddPinButtonPressed

@ButtonPressEvent(
    buttonName = "Pinned items Add pin button",
    screen = "Pinned items screen"
)
interface PinnedItemsAddPinButtonPressed

@ButtonPressEvent(
    buttonName = "Pinned items View all button",
    screen = "Home Screen"
)
interface PinnedItemsViewAllButtonPressed

@ButtonPressEvent(
    buttonName = "Shuffle Button",
    screen = "Video player controller"
)
interface VideoPlayerShuffleEnabled

@ButtonPressEvent(
    buttonName = "Shuffle Button",
    screen = "Video player controller"
)
interface VideoPlayerShuffleDisabled

@ButtonPressEvent(
    buttonName = "Play",
    screen = "Audio mini player"
)
interface AudioMiniPlayerPlayPressed

@ButtonPressEvent(
    buttonName = "Pause",
    screen = "Audio mini player"
)
interface AudioMiniPlayerPausePressed

@ButtonPressEvent(
    buttonName = "Close",
    screen = "Audio mini player"
)
interface AudioMiniPlayerClosePressed

@ButtonPressEvent(
    buttonName = "Open full player",
    screen = "Audio mini player"
)
interface AudioMiniPlayerOpenedFullPlayer

@ButtonPressEvent(
    buttonName = "Next track",
    screen = "Audio player controller"
)
interface AudioPlayerNextButtonPressed

@ButtonPressEvent(
    buttonName = "Previous track",
    screen = "Audio player controller"
)
interface AudioPlayerPreviousButtonPressed

@ButtonPressEvent(
    buttonName = "Batch rename Add text rename",
    dialog = "Batch rename"
)
interface BatchRenameAddTextRenameButtonPressed

@ButtonPressEvent(
    buttonName = "Batch rename Replace text rename",
    dialog = "Batch rename"
)
interface BatchRenameReplaceTextRenameButtonPressed

@ButtonPressEvent(
    buttonName = "Batch rename extension change Change anyway",
    dialog = "Batch rename extension change"
)
interface BatchRenameExtensionChangeConfirmed

@ButtonPressEvent(
    buttonName = "Batch rename progress Cancel",
    dialog = "Batch rename"
)
interface BatchRenameInProgressCancelled

/**
 * The user tapped Move in the shared-folder confirmation of the media preview.
 */
@ButtonPressEvent(
    buttonName = "Move",
    screen = "Media preview screen",
    dialog = "Move to Rubbish bin shared folder confirmation"
)
interface MediaPreviewMoveToRubbishBinSharedFolderDialogMoveButton

/**
 * The user tapped Cancel in the shared-folder confirmation of the media preview.
 */
@ButtonPressEvent(
    buttonName = "Cancel",
    screen = "Media preview screen",
    dialog = "Move to Rubbish bin shared folder confirmation"
)
interface MediaPreviewMoveToRubbishBinSharedFolderDialogCancelButton

/**
 * The user tapped Retry on the snackbar that the media preview shows when a file was not moved to
 * the Rubbish bin.
 */
@ButtonPressEvent(
    buttonName = "Move to Rubbish bin Retry",
    screen = "Media preview screen"
)
interface MediaPreviewMoveToRubbishBinRetryButton

/**
 * The user tapped Upgrade on the sync transfer over quota notification and the quota warning
 * opened.
 */
@ButtonPressEvent(
    buttonName = "Upgrade action on Sync transfer over quota notification"
)
interface SyncTransferOverQuotaNotificationUpgradeButtonPressed

/**
 * The user tapped Upgrade on the quota warning that a sync opened. It is sent in addition to the
 * scenario event of the quota warning.
 */
@ButtonPressEvent(
    buttonName = "Upgrade button for sync",
    dialog = "Sync Transfer Over Quota Warning Dialog"
)
interface SyncTransferOverQuotaWarningUpgradeButtonPressed

/**
 * The user tapped View all plans on the quota warning that a sync opened. It is sent in addition
 * to the scenario event of the quota warning.
 */
@ButtonPressEvent(
    buttonName = "View all plans button for sync",
    dialog = "Sync Transfer Over Quota Warning Dialog"
)
interface SyncTransferOverQuotaWarningViewAllPlansButtonPressed

/**
 * The user tapped Upgrade on the transfer over quota banner of the Sync list.
 */
@ButtonPressEvent(
    buttonName = "Upgrade button on Sync list screen's transfer over quota banner",
    screen = "Sync list"
)
interface SyncListTransferOverQuotaBannerUpgradeButtonPressed

/**
 * The user tapped Close on the transfer over quota banner of the Sync list. The banner shows Close
 * only for Free accounts.
 */
@ButtonPressEvent(
    buttonName = "Close button on Sync list screen's transfer over quota banner",
    screen = "Sync list"
)
interface SyncListTransferOverQuotaBannerCloseButtonPressed

/**
 * The user tapped Upgrade on the transfer over quota banner of a sync in Sync progress. It is sent
 * in addition to [SyncProgressUpgradeButtonPressed].
 */
@ButtonPressEvent(
    buttonName = "Transfer over quota banner Upgrade button",
    screen = "Sync progress"
)
interface SyncProgressTransferOverQuotaBannerUpgradeButtonPressed

/**
 * The user tapped Upgrade on the sync storage over quota notification and the storage warning
 * opened.
 */
@ButtonPressEvent(
    buttonName = "Upgrade action on Sync storage over quota notification"
)
interface SyncStorageOverQuotaNotificationUpgradeButtonPressed

/**
 * The user tapped "Upgrade now" on the free account limit dialog.
 */
@ButtonPressEvent(buttonName = "Upgrade now", dialog = "Free account limit dialog")
interface FreeAccountLimitUpgradeButtonPressed

/**
 * The user tapped the "Clear" button with the selected size, for example "Clear 120 MB", on
 * the Storage cache screen. The app clears the cache without a confirmation dialog.
 */
@ButtonPressEvent(buttonName = "Clear", screen = "Storage cache screen")
interface StorageCacheClearButtonPressed

/**
 * The user tapped "Remove" in the remove offline files dialog on the Storage offline files
 * screen.
 */
@ButtonPressEvent(
    buttonName = "Remove",
    screen = "Storage offline files screen",
    dialog = "Remove offline files dialog"
)
interface StorageOfflineFilesRemoveDialogConfirmed

/**
 * The user tapped "Stop" while the app was clearing the cache on the Storage cache screen or
 * removing offline files on the Storage offline files screen. Both screens send this event.
 */
@ButtonPressEvent(buttonName = "Stop")
interface StorageClearStopButtonPressed

/**
 * The user tapped "Explore" in the one-time start screen tooltip above the bottom navigation
 * bar on the Home screen. The app opens the Customise navigation screen.
 */
@ButtonPressEvent(
    buttonName = "Explore",
    screen = "Home",
    dialog = "StartScreenTooltip"
)
interface StartScreenTooltipExploreButtonPressed

/**
 * The user tapped the close button of the one-time start screen tooltip above the bottom
 * navigation bar on the Home screen.
 */
@ButtonPressEvent(
    buttonName = "Dismiss",
    screen = "Home",
    dialog = "StartScreenTooltip"
)
interface StartScreenTooltipDismissButtonPressed

/**
 * The user with a Free account tapped the Home row on the Customise navigation screen. For a
 * Free account the row shows the "Pro only" label, because only accounts with a paid plan can
 * change the start screen. The app opens the upgrade screen.
 */
@ButtonPressEvent(
    buttonName = "Start screen upsell",
    screen = "CustomiseNavigation"
)
interface CustomiseNavigationStartScreenUpsellButtonPressed

/**
 * The user tapped Retry on the failed files banner or on the Failed section header of the Camera
 * Uploads Progress screen. The app queues all failed files again.
 */
@ButtonPressEvent(
    buttonName = "Retry all failed files",
    screen = "CameraUploadProgress"
)
interface CameraUploadProgressRetryAllButtonPressed

/**
 * The user retried one failed file on the Camera Uploads Progress screen with its Retry swipe
 * action, a full swipe or the VoiceOver action. The app queues the file again.
 */
@ButtonPressEvent(
    buttonName = "Failed file swipe gesture - Retry",
    screen = "CameraUploadProgress"
)
interface CameraUploadProgressSwipeGestureRetryButtonPressed

/**
 * The user cancelled the upload of one failed file on the Camera Uploads Progress screen with its
 * Cancel swipe action or the VoiceOver action.
 */
@ButtonPressEvent(
    buttonName = "Failed file swipe gesture - Cancel",
    screen = "CameraUploadProgress"
)
interface CameraUploadProgressSwipeGestureCancelButtonPressed

@ButtonPressEvent(
    buttonName = "File link export download sheet row",
    screen = "File link"
)
interface FileLinkExportDownloadSheetButtonPressed

@ButtonPressEvent(
    buttonName = "File link copy to offline download sheet row",
    screen = "File link"
)
interface FileLinkCopyToOfflineDownloadSheetButtonPressed

@ButtonPressEvent(
    buttonName = "File link save to photos download sheet row",
    screen = "File link"
)
interface FileLinkSaveToPhotosDownloadSheetButtonPressed

@ButtonPressEvent(
    buttonName = "Folder link export download sheet row",
    screen = "Folder link"
)
interface FolderLinkExportDownloadSheetButtonPressed

@ButtonPressEvent(
    buttonName = "Folder link copy to offline download sheet row",
    screen = "Folder link"
)
interface FolderLinkCopyToOfflineDownloadSheetButtonPressed

@ButtonPressEvent(
    buttonName = "Folder link save to photos download sheet row",
    screen = "Folder link"
)
interface FolderLinkSaveToPhotosDownloadSheetButtonPressed

@ButtonPressEvent(
    buttonName = "Album link export download sheet row",
    screen = "Album import screen"
)
interface AlbumLinkExportDownloadSheetButtonPressed

@ButtonPressEvent(
    buttonName = "Album link copy to offline download sheet row",
    screen = "Album import screen"
)
interface AlbumLinkCopyToOfflineDownloadSheetButtonPressed

@ButtonPressEvent(
    buttonName = "Album link download anchored button",
    screen = "Album import screen"
)
interface AlbumLinkDownloadAnchoredButtonPressed
