package app.revanced.patches.youtube.misc.cairo

import app.revanced.patcher.extensions.InstructionExtensions.addInstructions
import app.revanced.patcher.patch.bytecodePatch
import app.revanced.patcher.patch.resourcePatch
import app.revanced.patches.youtube.utils.compatibility.Constants.YOUTUBE_PACKAGE_NAME
import app.revanced.patches.youtube.utils.extension.Constants.MISC_PATH
import app.revanced.patches.youtube.utils.missingresources.iconTypeForNumberFingerprint
import app.revanced.patches.youtube.utils.patch.PatchList.DISABLE_CAIRO_ICONS
import app.revanced.patches.youtube.utils.settings.ResourceUtils.addPreference
import app.revanced.patches.youtube.utils.settings.settingsPatch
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
        val shortsDrawableAliases = mapOf(
            "youtube_shorts_like_outline_32dp" to "@drawable/ic_right_like_off_shadowed",
            "youtube_shorts_like_fill_32dp" to "@drawable/ic_right_like_on_shadowed",
            "youtube_shorts_thumbs_up_outline_28dp" to "@drawable/ic_right_like_off_shadowed",
            "youtube_shorts_thumbs_up_fill_28dp" to "@drawable/ic_right_like_on_shadowed",
            "youtube_shorts_dislike_outline_32dp" to "@drawable/ic_right_dislike_off_shadowed",
            "youtube_shorts_dislike_fill_32dp" to "@drawable/ic_right_dislike_on_shadowed",
            "youtube_shorts_thumbs_down_outline_28dp" to "@drawable/ic_right_dislike_off_shadowed",
            "youtube_shorts_thumbs_down_fill_28dp" to "@drawable/ic_right_dislike_on_shadowed",
            "youtube_shorts_comment_outline_28dp" to "@drawable/ic_right_comment_shadowed",
            "youtube_shorts_comment_outline_32dp" to "@drawable/ic_right_comment_shadowed",
            "youtube_shorts_share_outline_28dp" to "@drawable/ic_right_share_shadowed",
            "youtube_shorts_share_outline_32dp" to "@drawable/ic_right_share_shadowed",
            "youtube_shorts_remix_outline_28dp" to "@drawable/ic_remix_filled_white_shadowed",
            "youtube_shorts_remix_outline_32dp" to "@drawable/ic_remix_filled_white_shadowed",
        )

        document("res/values/drawables.xml").use { document ->
            val resourcesNode = document.getElementsByTagName("resources").item(0)
            shortsDrawableAliases.forEach { (name, target) ->
                val targetName = target.removePrefix("@drawable/")
                if (get("res/drawable/$targetName.xml", false).exists() ||
                    get("res/drawable-xxhdpi/$targetName.png", false).exists()
                ) {
                    val item = document.createElement("item").apply {
                        setAttribute("type", "drawable")
                        setAttribute("name", name)
                        textContent = target
                    }
                    resourcesNode.appendChild(item)
                }
            }
        }
    }
}