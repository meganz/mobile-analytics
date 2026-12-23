package mega.privacy.mobile.analytics.event

import mega.privacy.mobile.analytics.annotations.DialogDisplayedEvent

@DialogDisplayedEvent(dialog = "DeleteAlbumsConfirmationDialog", screen = "PhotoScreen")
interface DeleteAlbumsConfirmationDialog

@DialogDisplayedEvent(dialog = "RemoveLinksConfirmationDialog", screen = "PhotoScreen")
interface RemoveLinksConfirmationDialog

@DialogDisplayedEvent(dialog = "CreateNewAlbumDialog", screen = "PhotoScreen")
interface CreateNewAlbumDialog

@DialogDisplayedEvent(dialog = "AlbumImportInputDecryptionKeyDialog", screen = "AlbumImportScreen")
interface AlbumImportInputDecryptionKeyDialog

@DialogDisplayedEvent(dialog = "PasscodeUnlockDialog")
interface PasscodeUnlockDialog

@DialogDisplayedEvent(dialog = "PasscodeBiometricUnlockDialog")
interface PasscodeBiometricUnlockDialog

@DialogDisplayedEvent(dialog = "SpeedSelectedDialog", screen = "SpeedSelectedPopup")
interface SpeedSelectedDialog

/**
 * The rebuilt video player showed the playback speed sheet. Kept apart from [SpeedSelectedDialog],
 * which the legacy audio player also sends.
 */
@DialogDisplayedEvent(dialog = "Playback speed", screen = "Video player controller")
interface VideoPlayerPlaybackSpeedDialogDisplayed

@DialogDisplayedEvent(dialog = "AddSubtitleDialog", screen = "AddSubtitleDialog")
interface AddSubtitleDialog

@DialogDisplayedEvent(dialog = "AlbumImportStorageOverQuota", screen = "AlbumImportScreen")
interface AlbumImportStorageOverQuotaDialog

@DialogDisplayedEvent(dialog = "TransferOverQuotaWarningDialog")
interface TransferOverQuotaDialog

@DialogDisplayedEvent(dialog = "IOSGuestEndCallFreePlanUsersLimitDialog")
interface IOSGuestEndCallFreePlanUsersLimitDialog

@DialogDisplayedEvent(dialog = "Sync Feature Upgrade Dialog", screen = "Device Center and Sync List screens")
interface SyncFeatureUpgradeDialogDisplayed

@DialogDisplayedEvent(dialog = "Upgrade to Pro to get unlimited calls", screen = "Call UI and MainTabBar screens")
interface UpgradeToProToGetUnlimitedCallsDialog

@DialogDisplayedEvent(dialog = "Android Sync all files access permission", screen = "Sync List and New Sync screens")
interface AndroidSyncAllFilesAccessDialogDisplayed

@DialogDisplayedEvent(dialog = "Upgrade to Pro Feature Dialog for Folder", screen = "Share/Manage Link Screen")
interface LinkUpgradeToProFeatureFolderDialog

@DialogDisplayedEvent(dialog = "Upgrade to Pro Feature Dialog for File", screen = "Share/Manage Link Screen")
interface LinkUpgradeToProFeatureFileDialog

@DialogDisplayedEvent(dialog = "Picker to choose preferred download connections", screen = "Transfers Setting screen")
interface DownloadConnectionsDialog

@DialogDisplayedEvent(dialog = "Picker to choose preferred upload connections", screen = "Transfers Setting screen")
interface UploadConnectionsDialog

@DialogDisplayedEvent(dialog = "Rewarded Ad Dialog")
interface RewardedAdDialogDisplayed

@DialogDisplayedEvent(dialog = "RemoveContactConfirmationDialog", screen = "ContactList")
interface RemoveContactConfirmationDialog

@DialogDisplayedEvent(dialog = "Copyright warning", screen = "Share/Manage Link Screen")
interface LinkCopyrightWarningDialog

@DialogDisplayedEvent(dialog = "Hidden items warning", screen = "Share/Manage Link Screen")
interface LinkHiddenItemsWarningDialog

@DialogDisplayedEvent(dialog = "Discard changes", screen = "Link settings screen")
interface LinkDiscardChangesDialog

@DialogDisplayedEvent(dialog = "Share password", screen = "Share/Manage Link Screen")
interface LinkSharePasswordDialog

@DialogDisplayedEvent(dialog = "Share via QR code", screen = "Share/Manage Link Screen")
interface LinkQRCodeDialog

@DialogDisplayedEvent(dialog = "Remove links confirmation")
interface LinkRemoveConfirmationDialog

@DialogDisplayedEvent(dialog = "Close without copying", screen = "Protected link screen")
interface LinkCloseWithoutCopyingDialog

@DialogDisplayedEvent(dialog = "CustomiseNavigationTooltip", screen = "Home")
interface CustomiseNavigationTooltipDisplayed

@DialogDisplayedEvent(dialog = "CustomiseNavigationMaxItemsSnackbar", screen = "CustomiseNavigation")
interface CustomiseNavigationMaxItemsSnackbarDisplayed

@DialogDisplayedEvent(dialog = "CustomiseNavigationMinItemsSnackbar", screen = "CustomiseNavigation")
interface CustomiseNavigationMinItemsSnackbarDisplayed

@DialogDisplayedEvent(dialog = "CustomiseNavigationTooManyItemsWarning", screen = "CustomiseNavigation")
interface CustomiseNavigationTooManyItemsWarningDisplayed

@DialogDisplayedEvent(dialog = "Clear history", screen = "Viewed links screen")
interface ViewedLinksClearHistoryDialog

@DialogDisplayedEvent(dialog = "WidgetCustomisationTooltip", screen = "Home")
interface WidgetCustomisationTooltipDisplayed

@DialogDisplayedEvent(dialog = "WidgetCustomisationPromo")
interface WidgetCustomisationPromoDisplayed

@DialogDisplayedEvent(dialog = "WidgetCustomisationLastWidgetSnackbar", screen = "WidgetCustomisation")
interface WidgetCustomisationLastWidgetSnackbarDisplayed

@DialogDisplayedEvent(dialog = "HomeScreenShortcutPermissionDialog")
interface HomeScreenShortcutPermissionDialogDisplayed

/**
 * The batch rename dialog was opened for 2 or more selected items.
 */
@DialogDisplayedEvent(dialog = "Batch rename")
interface BatchRenameDialogDisplayed

/**
 * The batch rename confirmation for a changed file extension was shown.
 */
@DialogDisplayedEvent(dialog = "Batch rename extension change")
interface BatchRenameExtensionChangeDialogDisplayed

/**
 * The media preview showed the confirmation before it moves a file in a shared folder to the
 * Rubbish bin.
 */
@DialogDisplayedEvent(
    dialog = "Move to Rubbish bin shared folder confirmation",
    screen = "Media preview screen"
)
interface MediaPreviewMoveToRubbishBinSharedFolderDialogDisplayed

/**
 * The quota warning opened from a sync. It is sent in addition to the scenario screen view of the
 * quota warning, for example [TransferAllUsedFreeUserDialogScreen].
 */
@DialogDisplayedEvent(dialog = "Sync Transfer Over Quota Warning Dialog")
interface SyncTransferOverQuotaWarningDisplayed

/**
 * The account switcher sheet opened, which lists the registered accounts.
 */
@DialogDisplayedEvent(dialog = "Switch account sheet", screen = "Menu Screen")
interface SwitchAccountSheetDisplayed

/**
 * The free account limit dialog opened, because more than one free account is in the account
 * switcher. It includes the dialog for an expired Pro plan.
 */
@DialogDisplayedEvent(dialog = "Free account limit dialog")
interface FreeAccountLimitDialogDisplayed

/**
 * The "All cache cleared" dialog opened on the Storage cache screen, because no cache is left
 * after the app finished clearing.
 */
@DialogDisplayedEvent(dialog = "All cache cleared dialog", screen = "Storage cache screen")
interface StorageCacheAllClearedDialog

/**
 * The account switcher sheet opened from the "+N" button of the saved accounts on the login
 * screen, because the saved accounts do not fit in one row.
 */
@DialogDisplayedEvent(dialog = "Switch account sheet", screen = "Login Screen")
interface LoginSwitchAccountSheetDisplayed

/**
 * The colour theme dialog opened on the Appearance settings screen, because the user tapped the
 * Colour theme row. The dialog lists the Light, Dark and System options.
 */
@DialogDisplayedEvent(dialog = "Colour theme dialog", screen = "Appearance settings screen")
interface ColourThemeDialogDisplayed

/**
 * The one-time start screen tooltip opened above the bottom navigation bar on the Home screen.
 * The tooltip tells the user that accounts with a paid plan can change the screen that the app
 * opens on.
 */
@DialogDisplayedEvent(dialog = "StartScreenTooltip", screen = "Home")
interface StartScreenTooltipDisplayed

@DialogDisplayedEvent(dialog = "CSV cell value", screen = "CSV editor screen")
interface CsvEditorCellValueDialog

@DialogDisplayedEvent(dialog = "CSV discard changes", screen = "CSV editor screen")
interface CsvEditorDiscardChangesDialog
