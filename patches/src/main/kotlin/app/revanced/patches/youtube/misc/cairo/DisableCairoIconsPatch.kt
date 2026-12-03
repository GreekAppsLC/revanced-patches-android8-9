package app.revanced.patches.youtube.misc.cairo

import app.revanced.patcher.extensions.InstructionExtensions.addInstructions
import app.revanced.patcher.patch.bytecodePatch
import app.revanced.patches.youtube.utils.compatibility.Constants.YOUTUBE_PACKAGE_NAME
import app.revanced.patches.youtube.utils.extension.Constants.MISC_PATH
import app.revanced.patches.youtube.utils.missingresources.iconTypeForNumberFingerprint
import app.revanced.patches.youtube.utils.missingresources.navigationBarGetDrawableFingerprint
import app.revanced.patches.youtube.utils.patch.PatchList.DISABLE_CAIRO_ICONS
import app.revanced.patches.youtube.utils.settings.ResourceUtils.addPreference
import app.revanced.patches.youtube.utils.settings.settingsPatch
import app.revanced.util.fingerprint.methodOrThrow

private const val EXTENSION_CLASS_DESCRIPTOR =
    "$MISC_PATH/DisableCairoIconsPatch;"

@Suppress("unused")
val disableCairoIconsPatch = bytecodePatch(
    name = DISABLE_CAIRO_ICONS.title,
    description = DISABLE_CAIRO_ICONS.summary,
) {
    compatibleWith(YOUTUBE_PACKAGE_NAME("20.26.46"))

    dependsOn(settingsPatch)

    execute {
        iconTypeForNumberFingerprint.methodOrThrow().addInstructions(
            0,
            """
                invoke-static {p0}, $EXTENSION_CLASS_DESCRIPTOR->remapIconType(I)I
                move-result p0
            """
        )

        navigationBarGetDrawableFingerprint.methodOrThrow().addInstructions(
            0,
            """
                invoke-static {p1}, $EXTENSION_CLASS_DESCRIPTOR->remapDrawableId(I)I
                move-result p1
            """
        )

        addPreference(
            arrayOf(
                "PREFERENCE_SCREEN: SPOOFING",
                "SETTINGS: DISABLE_CAIRO_ICONS"
            ),
            DISABLE_CAIRO_ICONS
        )
    }
}