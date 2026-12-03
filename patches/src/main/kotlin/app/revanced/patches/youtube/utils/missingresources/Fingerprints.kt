package app.revanced.patches.youtube.utils.missingresources

import app.revanced.util.fingerprint.legacyFingerprint
import app.revanced.util.or
import com.android.tools.smali.dexlib2.AccessFlags

internal val navigationBarGetDrawableFingerprint = legacyFingerprint(
    name = "getDrawableFingerprint",
    accessFlags = AccessFlags.PUBLIC or AccessFlags.STATIC,
    returnType = "Landroid/graphics/drawable/Drawable;",
    parameters = listOf("Landroid/content/Context;", "I"),
    customFingerprint = { methodDef, _ ->
        methodDef.name == "a"
    }
)

internal val iconTypeForNumberFingerprint = legacyFingerprint(
    name = "iconTypeForNumberFingerprint",
    accessFlags = AccessFlags.PUBLIC or AccessFlags.STATIC,
    parameters = listOf("I"),
    customFingerprint = { methodDef, classDef ->
        methodDef.name == "a" &&
            methodDef.returnType == classDef.type &&
            (
                classDef.type == "Lavfc;" || // 20.26.46
                classDef.type == "Lapuu;" || // 19.11.36
                classDef.type == "Lappi;" || // 19.07.40
                classDef.type == "Laplm;"    // 19.05.36
            )
    }
)