package app.kurageno8156lgtm.patches.tiktoklite.navigation

import app.morphe.patcher.Fingerprint

object CommunityTabVisibilityFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("community_tab"),
)

object CreateButtonVisibilityFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("PUBLISH", "create_tab"),
)

object InboxTabVisibilityFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("NOTIFICATION", "inbox_tab"),
)

object FriendsTabVisibilityFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("FRIENDS_TAB"),
)

object ShopTabVisibilityFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("SHOP_MALL", "shop_tab"),
)

object SearchBarVisibilityFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("search_bar", "feed_search"),
)
