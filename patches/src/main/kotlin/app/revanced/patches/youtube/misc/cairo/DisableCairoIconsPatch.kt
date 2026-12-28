package app.revanced.patches.youtube.misc.cairo

import app.revanced.patcher.extensions.InstructionExtensions.addInstructions
import app.revanced.patcher.patch.bytecodePatch
import app.revanced.patcher.patch.resourcePatch
import app.revanced.patches.youtube.utils.compatibility.Constants.YOUTUBE_PACKAGE_NAME
import app.revanced.patches.youtube.utils.extension.Constants.MISC_PATH
import app.revanced.patches.youtube.utils.missingresources.iconTypeForNumberFingerprint
import app.revanced.patches.youtube.utils.missingresources.lithoDrawableResolverFingerprint
import app.revanced.patches.youtube.utils.patch.PatchList.DISABLE_CAIRO_ICONS
import app.revanced.patches.youtube.utils.settings.ResourceUtils.addPreference
import app.revanced.patches.youtube.utils.settings.settingsPatch
import app.revanced.util.fingerprint.matchOrNull
import app.revanced.util.fingerprint.methodOrThrow

private const val EXTENSION_CLASS_DESCRIPTOR =
    "$MISC_PATH/DisableCairoIconsPatch;"

private val disableCairoIconsBytecodePatch = bytecodePatch {
    execute {
        iconTypeForNumberFingerprint.methodOrThrow().addInstructions(
            0,
            """
                invoke-static {p0}, $EXTENSION_CLASS_DESCRIPTOR->remapIconType(I)I
                move-result p0
            """
        )

        lithoDrawableResolverFingerprint.matchOrNull()?.let {
            val drawableStrIndex = it.stringMatches!!.first().index
            it.method.addInstructions(
                drawableStrIndex,
                """
                    invoke-static {p1}, $EXTENSION_CLASS_DESCRIPTOR->remapDrawableName(Ljava/lang/String;)Ljava/lang/String;
                    move-result-object p1
                """
            )
        }
    }
}

@Suppress("unused")
val disableCairoIconsPatch = resourcePatch(
    name = DISABLE_CAIRO_ICONS.title,
    description = DISABLE_CAIRO_ICONS.summary,
) {
    compatibleWith(YOUTUBE_PACKAGE_NAME("20.26.46"))

    dependsOn(
        disableCairoIconsBytecodePatch,
        settingsPatch,
    )

    execute {
        addPreference(
            arrayOf(
                "PREFERENCE_SCREEN: SPOOFING",
                "SETTINGS: DISABLE_CAIRO_ICONS"
            ),
            DISABLE_CAIRO_ICONS
        )
    }
}