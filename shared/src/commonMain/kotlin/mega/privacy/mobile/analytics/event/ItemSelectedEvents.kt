package mega.privacy.mobile.analytics.event

import mega.privacy.mobile.analytics.annotations.ItemSelectedEvent

@ItemSelectedEvent
class AlbumSelected(val selectionType: SelectionType, imageCount: Int?, videoCount: Int?) {
    enum class SelectionType {
        /**
         * When the user selects an album to open
         */
        Single,

        /**
         * When the user adds to/starts the multi-selection of albums
         */
        MultiAdd,

        /**
         * When the user removes from the multi-selection of albums
         */
        MultiRemove,
    }
}

@ItemSelectedEvent
class AlbumSelectAll(val albumsCount: Int)

@ItemSelectedEvent
class AlbumDeselectAll

@ItemSelectedEvent
class SearchItemSelected(val searchItemType: SearchItemType) {
    enum class SearchItemType {
        /**
         * When user selects folder to open
         */
        File,

        /**
         * When user selects file to open
         */
        Folder
    }
}

@ItemSelectedEvent
class SearchImageFilterPressed

@ItemSelectedEvent
class SearchDocsFilterPressed

@ItemSelectedEvent
class SearchAudioFilterPressed

@ItemSelectedEvent
class SearchVideosFilterPressed

@ItemSelectedEvent
class SearchResetFilterPressed

@ItemSelectedEvent
class PhotoItemSelected(val selectionType: SelectionType) {
    enum class SelectionType {
        /**
         * When the user selects an item to open
         */
        Single,

        /**
         * When the user adds to/starts the multi-selection of items
         */
        MultiAdd,

        /**
         * When the user removes from the multi-selection of items
         */
        MultiRemove,
    }
}

@ItemSelectedEvent
class SyncOptionSelected(val selectionType: SelectionType) {
    enum class SelectionType {
        /**
         * When user selects option wifi only
         */
        SyncOptionWifiOnlySelected,

        /**
         * When user selects option SyncOptionWifiAndMobilePressed
         */
        SyncOptionWifiAndMobileSelected
    }
}

@ItemSelectedEvent
class SyncPowerOptionSelected(val selectionType: SelectionType) {
    enum class SelectionType {
        /**
         * When user selects option Sync always
         */
        SyncAlways,

        /**
         * When user selects option Sync only when charging
         */
        SyncOnlyWhenCharging,
    }
}

@ItemSelectedEvent
class DeviceCenterItemClicked(val itemType: ItemType) {
    enum class ItemType {
        /**
         * When user selects a device to open
         */
        Device,

        /**
         * When user selects a sync/backup/CU connection to open
         */
        Connection
    }
}

@ItemSelectedEvent
class ChatMessageLongPressed

@ItemSelectedEvent
class ChatImageAttachmentItemSelected(val selectionType: SelectionType, val imageCount: Int) {
    enum class SelectionType {
        /**
         * When user selects single image
         */
        SingleMode,

        /**
         * When user selects multiple images
         */
        MultiSelectMode
    }
}

@ItemSelectedEvent
class SearchFileTypeImagesOptionClicked

@ItemSelectedEvent
class SearchFileTypeDocumentsOptionClicked

@ItemSelectedEvent
class SearchFileTypeAudioOptionClicked

@ItemSelectedEvent
class SearchFileTypeVideoOptionClicked

@ItemSelectedEvent
class SearchFileTypePdfOptionClicked

@ItemSelectedEvent
class SearchFileTypePresentationOptionClicked

@ItemSelectedEvent
class SearchFileTypeSpreadsheetOptionClicked

@ItemSelectedEvent
class SearchFileTypeFolderOptionClicked

@ItemSelectedEvent
class SearchFileTypeOtherOptionClicked

@ItemSelectedEvent
class SearchLastModifiedTodayClicked

@ItemSelectedEvent
class SearchLastModifiedLastSevenDaysClicked

@ItemSelectedEvent
class SearchLastModifiedLastThirtyDaysClicked

@ItemSelectedEvent
class SearchLastModifiedThisYearClicked

@ItemSelectedEvent
class SearchLastModifiedLastYearClicked

@ItemSelectedEvent
class SearchLastModifiedOlderClicked

@ItemSelectedEvent
class SearchDateAddedTodayClicked

@ItemSelectedEvent
class SearchDateAddedLastSevenDaysClicked

@ItemSelectedEvent
class SearchDateAddedLastThirtyDaysClicked

@ItemSelectedEvent
class SearchDateAddedThisYearClicked

@ItemSelectedEvent
class SearchDateAddedLastYearClicked

@ItemSelectedEvent
class SearchDateAddedOlderClicked

@ItemSelectedEvent
class LocationFilterAllLocationsClicked

@ItemSelectedEvent
class LocationFilterCloudDriveClicked

@ItemSelectedEvent
class LocationFilterCameraUploadClicked

@ItemSelectedEvent
class LocationFilterSharedItemClicked

@ItemSelectedEvent
class DurationFilterAllDurationsClicked

@ItemSelectedEvent
class DurationFilterLessThan10SecondsClicked

@ItemSelectedEvent
class DurationFilterBetween10and60SecondsClicked

@ItemSelectedEvent
class DurationFilterBetween1and4MinutesClicked

@ItemSelectedEvent
class DurationFilterBetween4and20MinutesClicked

@ItemSelectedEvent
class DurationFilterMoreThan20MinutesClicked

@ItemSelectedEvent
interface RegionSearchResultItemSelected

@ItemSelectedEvent
interface RegionSearchBarClicked

@ItemSelectedEvent
interface AutoConnectVpnAllNetworksSelected

@ItemSelectedEvent
interface AutoConnectVpnWifiOnlySelected

@ItemSelectedEvent
interface AutoConnectVpnCellularOnlySelected

@ItemSelectedEvent
interface AutoLockUnlockWithOptionSelected

@ItemSelectedEvent
interface AutoLockUnlockWithNoneOptionSelected

@ItemSelectedEvent
interface AutoLockUnlockWithBiometricsOptionSelected

@ItemSelectedEvent
interface AutoLockUnlockWithPinCodeOptionSelected

@ItemSelectedEvent
interface PauseVpnDurationSmallOptionSelected

@ItemSelectedEvent
interface PauseVpnDurationMediumOptionSelected

@ItemSelectedEvent
interface PauseVpnDurationLargeOptionSelected

@ItemSelectedEvent
interface MyAccountSettingsItemSelected

@ItemSelectedEvent
interface AppearanceSettingsItemSelected

@ItemSelectedEvent
interface FileManagementSettingsItemSelected

@ItemSelectedEvent
interface CameraUploadsSettingsItemSelected

@ItemSelectedEvent
interface SyncSettingsItemSelected

@ItemSelectedEvent
interface MediaSettingsItemSelected

@ItemSelectedEvent
interface ChatAndMeetingsSettingsItemSelected

@ItemSelectedEvent
interface SecuritySettingsItemSelected

@ItemSelectedEvent
interface AdvancedSettingsItemSelected

@ItemSelectedEvent
interface HelpAndFeedbackSettingsItemSelected

@ItemSelectedEvent
interface AboutSettingsItemSelected

@ItemSelectedEvent
interface QASettingsItemSelected

@ItemSelectedEvent
interface VpnSmartBannerItemSelected

@ItemSelectedEvent
interface PwmSmartBannerItemSelected

@ItemSelectedEvent
interface TransferItSmartBannerItemSelected

@ItemSelectedEvent
interface MigrationToolSmartBannerItemSelected

@ItemSelectedEvent
interface CompletedTransfersItemTapAndHoldSelected

@ItemSelectedEvent
interface FailedTransfersItemTapAndHoldSelected

@ItemSelectedEvent
interface CameraUploadsTargetFolderIncomingShareSelected

@ItemSelectedEvent
interface FreeTrialMonthlyPlanSelected

@ItemSelectedEvent
interface FreeTrialAnnualPlanSelected

@ItemSelectedEvent
interface MediaScreenYearsFilterSelected

@ItemSelectedEvent
interface MediaScreenMonthsFilterSelected

@ItemSelectedEvent
interface MediaScreenDaysFilterSelected

@ItemSelectedEvent
interface MediaScreenAllFilterSelected

@ItemSelectedEvent
interface MediaScreenSortByNewestSelected

@ItemSelectedEvent
interface MediaScreenFilterAllLocationsSelected

@ItemSelectedEvent
interface MediaScreenFilterCloudDriveSelected

@ItemSelectedEvent
interface MediaScreenFilterCameraUploadsSelected

@ItemSelectedEvent
interface MediaScreenFilterAllMediaSelected

@ItemSelectedEvent
interface MediaScreenFilterImagesSelected

@ItemSelectedEvent
interface MediaScreenFilterVideosSelected

@ItemSelectedEvent
interface MediaScreenGridSizeCompactSelected

@ItemSelectedEvent
interface MediaScreenGridSizeDefaultSelected

@ItemSelectedEvent
interface MediaScreenGridSizeLargeSelected

@ItemSelectedEvent
interface MediaScreenSortByOldestSelected

@ItemSelectedEvent
interface ContactItemSelected

@ItemSelectedEvent
interface ContactItemAvatarSelected

@ItemSelectedEvent
class CustomiseNavigationItemAdded(val section: String)

@ItemSelectedEvent
class CustomiseNavigationItemRemoved(val section: String)

@ItemSelectedEvent
interface MediaScreenSortByNewestDateTakenSelected

@ItemSelectedEvent
interface MediaScreenSortByOldestDateTakenSelected

@ItemSelectedEvent
interface AudioPlayerSleepTimer5Minutes

@ItemSelectedEvent
interface AudioPlayerSleepTimer15Minutes

@ItemSelectedEvent
interface AudioPlayerSleepTimer30Minutes

@ItemSelectedEvent
interface AudioPlayerSleepTimer60Minutes

@ItemSelectedEvent
interface AudioPlayerSleepTimerEndOfTrack

@ItemSelectedEvent
interface AudioPlayerSleepTimerTurnOff

@ItemSelectedEvent
interface ContinueWhereLeftOffSortByNameAscendingSelected

@ItemSelectedEvent
interface ContinueWhereLeftOffSortByNameDescendingSelected

@ItemSelectedEvent
interface ContinueWhereLeftOffSortByDateNewestSelected

@ItemSelectedEvent
interface ContinueWhereLeftOffSortByDateOldestSelected

@ItemSelectedEvent
interface ContinueWhereLeftOffListViewSelected

@ItemSelectedEvent
interface ContinueWhereLeftOffGridViewSelected

@ItemSelectedEvent
interface ViewedLinksWidgetFileLinkItemSelected

@ItemSelectedEvent
interface ViewedLinksWidgetFolderLinkItemSelected

@ItemSelectedEvent
interface ViewedLinksFileLinkItemSelected

@ItemSelectedEvent
interface ViewedLinksFolderLinkItemSelected

@ItemSelectedEvent
class WidgetCustomisationWidgetEnabled(val widget: String)

@ItemSelectedEvent
class WidgetCustomisationWidgetDisabled(val widget: String)

@ItemSelectedEvent
interface PdfViewerThumbnailSelected

@ItemSelectedEvent
interface PdfViewerContentsItemSelected

@ItemSelectedEvent
interface PdfViewerSearchResultItemSelected

@ItemSelectedEvent
class PdfViewerMoreActionSelected(val action: String, val source: String)

/**
 * A pinned folder was opened from the Pinned items section on Home.
 */
@ItemSelectedEvent
interface PinnedItemsWidgetFolderItemSelected

/**
 * A pinned file was opened from the Pinned items section on Home.
 */
@ItemSelectedEvent
interface PinnedItemsWidgetFileItemSelected

/**
 * "Add text" was picked in the mode menu of the batch rename dialog.
 */
@ItemSelectedEvent
interface BatchRenameAddTextModeSelected

/**
 * "Replace text" was picked in the mode menu of the batch rename dialog.
 */
@ItemSelectedEvent
interface BatchRenameReplaceTextModeSelected

/**
 * The user selected another account in the account switcher sheet to switch to it.
 */
@ItemSelectedEvent
interface SwitchAccountSheetAccountSelected

/**
 * The user selected the Light option in the colour theme dialog of the Appearance settings screen.
 * It is sent also when Light is already the colour theme.
 */
@ItemSelectedEvent
interface ColourThemeLightOptionSelected

/**
 * The user selected the Dark option in the colour theme dialog of the Appearance settings screen.
 * It is sent also when Dark is already the colour theme.
 */
@ItemSelectedEvent
interface ColourThemeDarkOptionSelected

/**
 * The user selected the System option in the colour theme dialog of the Appearance settings
 * screen, so that the app uses the colour theme of the device. On Android 9 and lower, the app
 * uses dark colours when the Battery Saver is on. It is sent also when System is already the
 * colour theme.
 */
@ItemSelectedEvent
interface ColourThemeSystemOptionSelected
