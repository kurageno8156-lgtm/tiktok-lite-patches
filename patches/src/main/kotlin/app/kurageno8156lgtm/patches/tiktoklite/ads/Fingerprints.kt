package app.kurageno8156lgtm.patches.tiktoklite.ads

import app.morphe.patcher.Fingerprint

object FeedIsAdGateFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("is_ad", "isAd"),
)

object FeedCommerceAdFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("commercialize", "is_commerce_ad"),
)

object FeedAdAwemeFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("aweme_raw_ad"),
)

object SplashAdGateFingerprint : Fingerprint(
    definingClass = "Lcom/bytedance/ies/ugc/aweme/commercialize/splash/core/SplashAdServiceImpl;",
    returnType = "Z",
    parameters = emptyList(),
)
