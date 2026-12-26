package app.kurageno8156lgtm.patches.tiktoklite.popups

import app.morphe.patcher.Fingerprint

object NotificationPermissionPromptFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("android.permission.POST_NOTIFICATIONS"),
)

object NotificationGuideDialogFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("push_permission", "notification_guide"),
)

object PopLayerPromptFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("poplayer", "should_show_popup"),
)

object UpdatePromptDialogFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("update_dialog", "show_update_popup"),
)
