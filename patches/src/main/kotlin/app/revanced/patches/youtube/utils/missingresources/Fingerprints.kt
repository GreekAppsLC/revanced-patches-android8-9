package app.revanced.patches.youtube.utils.missingresources

import app.revanced.util.fingerprint.legacyFingerprint
import app.revanced.util.or
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction

internal val navigationBarGetDrawableFingerprint = legacyFingerprint(
    name = "getDrawableFingerprint",
    accessFlags = AccessFlags.PUBLIC or AccessFlags.STATIC,
    returnType = "Landroid/graphics/drawable/Drawable;",
    parameters = listOf("Landroid/content/Context;", "I"),
    customFingerprint = { methodDef, _ ->
        isVersion19 && methodDef.name == "a"
    }
)

internal val iconType20Fingerprint = legacyFingerprint(
    name = "iconType20Fingerprint",
    accessFlags = AccessFlags.PUBLIC or AccessFlags.STATIC,
    parameters = listOf("I"),
    customFingerprint = { methodDef, classDef ->
        classDef.type == "Lavfc;" &&
            methodDef.name == "a" &&
            methodDef.returnType == "Lavfc;"
    }
)

internal var isVersion19 = false

internal val iconTypeForNumberFingerprint = legacyFingerprint(
    name = "iconTypeForNumberFingerprint",
    accessFlags = AccessFlags.PUBLIC or AccessFlags.STATIC,
    parameters = listOf("I"),
    customFingerprint = { methodDef, classDef ->
        val is19 = classDef.type == "Lapuu;" || // 19.11.36
            classDef.type == "Lappi;" ||       // 19.07.40
            classDef.type == "Laplm;"          // 19.05.36
        if (methodDef.name == "a" && methodDef.returnType == classDef.type && (is19 || classDef.type == "Lavfc;")) {
            isVersion19 = is19
            true
        } else {
            false
        }
    }
)

internal val lithoDrawableResolverFingerprint = legacyFingerprint(
    name = "lithoDrawableResolverFingerprint",
    accessFlags = AccessFlags.PUBLIC or AccessFlags.STATIC,
    returnType = "I",
    parameters = listOf("Landroid/content/Context;", "L"),
    strings = listOf("drawable"),
    customFingerprint = { methodDef, _ ->
        methodDef.implementation?.instructions?.any {
            it.opcode == Opcode.INVOKE_VIRTUAL &&
                (it as? ReferenceInstruction)?.reference.toString() ==
                "Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I"
        } == true
    }
)