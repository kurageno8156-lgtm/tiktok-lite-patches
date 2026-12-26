package app.kurageno8156lgtm.patches.tiktoklite.shared

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod

internal const val RETURN_VOID = "return-void"

internal val RETURN_FALSE = """
    const/4 v0, 0x0
    return v0
""".trimIndent()

internal val RETURN_TRUE = """
    const/4 v0, 0x1
    return v0
""".trimIndent()

/**
 * Safely replaces the entry of a boolean-returning method so it returns [value],
 * ensuring the method has a bytecode implementation and a compatible return type
 * to satisfy ART dex2oat verification.
 */
internal fun MutableMethod.returnBooleanIfCompatible(value: Boolean): Boolean {
    if (returnType != "Z" || implementation == null) return false
    addInstructions(0, if (value) RETURN_TRUE else RETURN_FALSE)
    return true
}

/**
 * Safely short-circuits a void method with `return-void`.
 */
internal fun MutableMethod.returnVoidIfCompatible(): Boolean {
    if (returnType != "V" || implementation == null) return false
    addInstructions(0, RETURN_VOID)
    return true
}
