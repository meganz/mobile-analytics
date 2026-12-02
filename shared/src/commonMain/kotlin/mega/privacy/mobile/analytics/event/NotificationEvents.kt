package mega.privacy.mobile.analytics.event

import mega.privacy.mobile.analytics.annotations.NotificationEvent

@NotificationEvent
interface GenericAppPushNotificationReceived

@NotificationEvent
interface GenericAppPushNotificationTapped

@NotificationEvent
interface FullStorageOverQuotaBannerDisplayed

@NotificationEvent
interface FullStorageAndTransferOverQuotaErrorBannerDisplaye

@NotificationEvent
interface TransferOverQuotaErrorBannerDisplayed

@NotificationEvent
interface AlmostFullStorageOverQuotaBannerDisplayed

@NotificationEvent
interface AlmostFullStorageAndTransferOverQuotaBannerDisplayed

@NotificationEvent
interface TransferOverQuotaWarningBannerDisplayed

@NotificationEvent
interface NotificationCentreItemTapped

@NotificationEvent
interface MonthlyPlanPurchaseSuccessful

@NotificationEvent
interface MonthlyPlanPurchaseFailed

@NotificationEvent
interface AnnualPlanPurchaseSuccessful

@NotificationEvent
interface AnnualPlanPurchaseFailed

@NotificationEvent
interface TwoYearPlanPurchaseSuccessful

@NotificationEvent
interface TwoYearPlanPurchaseFailed

@NotificationEvent
interface MonthlyPlanFreeTrialSuccessful

@NotificationEvent
interface MonthlyPlanFreeTrialFailed

@NotificationEvent
interface AnnualPlanFreeTrialSuccessful

@NotificationEvent
interface AnnualPlanFreeTrialFailed

@NotificationEvent
interface FreeTrialPurchaseCancelled

@NotificationEvent
interface HomeSubscriptionOfferBannerDisplayed

@NotificationEvent
interface MenuSubscriptionOfferBannerDisplayed

@NotificationEvent
interface SubscriptionOfferNotificationReceived

@NotificationEvent
interface SubscriptionOfferNotificationTapped

/**
 * The sync transfer over quota notification was posted. It is not sent when the notification
 * permission or the channel blocks the post.
 */
@NotificationEvent
interface SyncTransferOverQuotaNotificationDisplayed

/**
 * The user tapped the body of the sync transfer over quota notification and the Sync list opened.
 */
@NotificationEvent
interface SyncTransferOverQuotaNotificationTapped

/**
 * The Sync list showed the transfer over quota banner, once per episode for each visit to the list.
 */
@NotificationEvent
interface SyncListTransferOverQuotaBannerDisplayed

/**
 * The sync storage over quota notification was posted. It is not sent when the notification
 * permission or the channel blocks the post.
 */
@NotificationEvent
interface SyncStorageOverQuotaNotificationDisplayed

/**
 * The user tapped the body of the sync storage over quota notification and the Sync list opened.
 */
@NotificationEvent
interface SyncStorageOverQuotaNotificationTapped
