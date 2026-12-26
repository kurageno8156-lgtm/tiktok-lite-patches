package app.kurageno8156lgtm.patches.tiktoklite.login

import app.morphe.patcher.Fingerprint

object MandatoryLoginGateFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("is_mandatory_login"),
)

object ForceLoginGateFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("force_login"),
)

object NeedLoginWallFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("need_login_wall"),
)

object LoginGuideDialogFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf("login_guide"),
)
