package com.example.kmmapplication.domain.appModels



data class FeatureItem(
    val iconRes: Int,
    val textRes: Int,
    val premiumAvailable: Boolean,
    val basicAvailable: Boolean
)


sealed class SkuProductIds(val productIds: String) {
    object SkuSubWeekly : SkuProductIds("sku_skincare_sub_weekly")
    object SkuSubMonthly : SkuProductIds("sku_skincare_sub_monthly")
    object SkuSubYearly : SkuProductIds("sku_skincare_sub_yearly")
}


sealed class SubscriptionStatus {
    data class Purchased(val sku: String) : SubscriptionStatus()
    object EmptyList : SubscriptionStatus()
    object UserCancelled : SubscriptionStatus()
    data class Restored(val sku: String) : SubscriptionStatus()
    object Idle : SubscriptionStatus()
}