package app.revanced.patches.youtube.utils.missingresources

import app.revanced.patcher.extensions.InstructionExtensions.addInstructionsWithLabels
import app.revanced.patcher.extensions.InstructionExtensions.getInstruction
import app.revanced.patcher.patch.bytecodePatch
import app.revanced.patcher.patch.BytecodePatch
import app.revanced.patcher.patch.resourcePatch
import app.revanced.patcher.patch.ResourcePatch
import app.revanced.patcher.util.smali.ExternalLabel
import app.revanced.patches.youtube.utils.compatibility.Constants.COMPATIBLE_PACKAGE
import app.revanced.patches.youtube.utils.patch.PatchList.ADD_MISSING_RESOURCES
import app.revanced.patches.youtube.utils.settings.ResourceUtils.addPreference
import app.revanced.patches.youtube.utils.settings.settingsPatch
import app.revanced.util.ResourceGroup
import app.revanced.patches.shared.mapping.ResourceType
import app.revanced.patches.shared.mapping.getResourceId
import app.revanced.util.copyResources
import app.revanced.util.fingerprint.methodOrThrow
import com.android.tools.smali.dexlib2.Opcode

private val addMissingResourcesBytecodePatch = bytecodePatch {
    execute {
        val iconTypeMethod = iconTypeForNumberFingerprint.methodOrThrow()

        // Hook navigation bar getDrawable to resolve button_color_transparent_background dynamically when p1 == 0
        val transparentBgId = getResourceId(ResourceType.DRAWABLE, "button_color_transparent_background")
        if (isVersion19) {
            navigationBarGetDrawableFingerprint.methodOrThrow().apply {
                addInstructionsWithLabels(
                    0,
                    """
                        if-nez p1, :original
                        const p1, $transparentBgId
                    """,
                    ExternalLabel("original", getInstruction(0))
                )
            }
        } else {
            iconType20Fingerprint.methodOrThrow().apply {
                addInstructionsWithLabels(
                    0,
                    """
                        if-nez p0, :skip_zero_warning
                        const/16 p0, 0x184
                    """,
                    ExternalLabel("skip_zero_warning", getInstruction(0))
                )
                val returnIndices = implementation!!.instructions
                    .mapIndexedNotNull { index, instruction ->
                        if (instruction.opcode == Opcode.RETURN_OBJECT) index else null
                    }
                    .reversed()
                for (returnIndex in returnIndices) {
                    addInstructionsWithLabels(
                        returnIndex,
                        """
                            if-nez p0, :skip_null_warning_$returnIndex
                            const/16 p0, 0x184
                            invoke-static {p0}, Lavfc;->a(I)Lavfc;
                            move-result-object p0
                        """,
                        ExternalLabel("skip_null_warning_$returnIndex", getInstruction(returnIndex))
                    )
                }
            }
        }
 
        // Remap Cairo IconType enum IDs back to classic vector IconType IDs
        val iconTypeMethod = iconTypeForNumberFingerprint.methodOrThrow()
        if (isVersion19) {
            iconTypeMethod.apply {
                addInstructionsWithLabels(
                0,
                """
                    sparse-switch p0, :cairo_switch
                    goto :original

                    :cairo_switch
                    .sparse-switch
                        0x47e -> :premium_standalone    # 1150 PREMIUM_STANDALONE_CAIRO -> 741
                        0x482 -> :tab_home              # 1154 TAB_HOME_CAIRO -> 406 PIVOT_HOME
                        0x483 -> :tab_subscriptions     # 1155 TAB_SUBSCRIPTIONS_CAIRO -> 408 PIVOT_SUBSCRIPTIONS
                        0x484 -> :tab_activity          # 1156 TAB_ACTIVITY_CAIRO -> 355
                        0x485 -> :tab_shorts            # 1157 TAB_SHORTS_CAIRO -> 776
                        0x486 -> :account_circle        # 1158 ACCOUNT_CIRCLE_CAIRO -> 239
                        0x487 -> :incognito             # 1159 INCOGNITO_CAIRO -> 504
                        0x488 -> :search                # 1160 SEARCH_CAIRO -> 60
                        0x489 -> :creation_tab          # 1161 CREATION_TAB_LARGE_CAIRO -> 734
                        0x48a -> :settings              # 1162 SETTINGS_CAIRO -> 44
                        0x496 -> :share                 # 1174 SHARE_CAIRO -> 100
                        0x49f -> :watch_history         # 1183 WATCH_HISTORY_CAIRO -> 2
                        0x4a0 -> :shopping_bag          # 1184 SHOPPING_BAG_CAIRO -> 789
                        0x4a1 -> :notifications         # 1185 NOTIFICATIONS_CAIRO -> 264
                        0x4a2 -> :bookmark              # 1186 BOOKMARK_CAIRO -> 565
                        0x4a3 -> :expand                # 1187 EXPAND_CAIRO -> 19
                        0x4a4 -> :chevron_right         # 1188 CHEVRON_RIGHT_CAIRO -> 221
                        0x4a5 -> :collapse              # 1189 COLLAPSE_CAIRO -> 20
                        0x4a6 -> :clapperboard          # 1190 CLAPPERBOARD_CAIRO -> 1021
                        0x4a7 -> :watch_later           # 1191 WATCH_LATER_CAIRO -> 3
                        0x4a8 -> :offline_download      # 1192 OFFLINE_DOWNLOAD_CAIRO -> 147
                        0x4a9 -> :fashion_logo          # 1193 FASHION_LOGO_CAIRO -> 657
                        0x4aa -> :trending              # 1194 TRENDING_CAIRO -> 201
                        0x4ab -> :flag                  # 1195 FLAG_CAIRO -> 52
                        0x4ac -> :gaming_logo           # 1196 GAMING_LOGO_CAIRO -> 553
                        0x4ad -> :playlists             # 1197 PLAYLISTS_CAIRO -> 7
                        0x4ae -> :view_list             # 1198 VIEW_LIST_CAIRO -> 185
                        0x4af -> :feedback              # 1199 FEEDBACK_CAIRO -> 98
                        0x4b0 -> :my_videos             # 1200 MY_VIDEOS_CAIRO -> 658
                        0x4b1 -> :news                  # 1201 NEWS_CAIRO -> 109
                        0x4b2 -> :broadcast             # 1202 BROADCAST_CAIRO -> 964
                        0x4b3 -> :help                  # 1203 HELP_CAIRO -> 80
                        0x4b4 -> :live                  # 1204 LIVE_CAIRO -> 102
                        0x4b5 -> :content_cut           # 1205 CONTENT_CUT_CAIRO -> 576
                        0x4b6 -> :likes_playlist        # 1206 LIKES_PLAYLIST_CAIRO -> 16
                        0x4b7 -> :playables_logo        # 1207 PLAYABLES_LOGO_CAIRO -> 1055
                        0x4b8 -> :trophy                # 1208 TROPHY_CAIRO -> 653
                        0x4b9 -> :yt_music_mono         # 1209 YOUTUBE_MUSIC_MONOCHROME_CAIRO -> 704
                        0x4ba -> :course                # 1210 COURSE_CAIRO -> 587
                        0x4bb -> :music                 # 1211 MUSIC_CAIRO -> 21
                        0x4be -> :account_box           # 1214 ACCOUNT_BOX_CAIRO -> 258
                        0x4c5 -> :offline_download      # 1221 OFFLINE_DOWNLOAD_COMPLETE_FILL -> 147
                        0x4c6 -> :save_playlist         # 1222 SHORTS_SAVE_OFF -> 58
                        0x4c7 -> :save_playlist         # 1223 SHORTS_SAVE_ON -> 58
                        0x4d1 -> :learning              # 1233 LEARNING_CAIRO -> 1232
                        0x4f2 -> :bookmark              # 1266 TAB_BOOKMARK -> 565
                    .end sparse-switch

                    :premium_standalone
                    const/16 p0, 0x2e5
                    goto :original

                    :tab_home
                    const/16 p0, 0x196
                    goto :original

                    :tab_subscriptions
                    const/16 p0, 0x198
                    goto :original

                    :tab_activity
                    const/16 p0, 0x163
                    goto :original

                    :tab_shorts
                    const/16 p0, 0x308
                    goto :original

                    :account_circle
                    const/16 p0, 0xef
                    goto :original

                    :incognito
                    const/16 p0, 0x1f8
                    goto :original

                    :search
                    const/16 p0, 0x3c
                    goto :original

                    :creation_tab
                    const/16 p0, 0x2de
                    goto :original

                    :settings
                    const/16 p0, 0x2c
                    goto :original

                    :share
                    const/16 p0, 0x64
                    goto :original

                    :watch_history
                    const/16 p0, 0x2
                    goto :original

                    :shopping_bag
                    const/16 p0, 0x315
                    goto :original

                    :notifications
                    const/16 p0, 0x108
                    goto :original

                    :bookmark
                    const/16 p0, 0x235
                    goto :original

                    :expand
                    const/16 p0, 0x13
                    goto :original

                    :chevron_right
                    const/16 p0, 0xdd
                    goto :original

                    :collapse
                    const/16 p0, 0x14
                    goto :original

                    :clapperboard
                    const/16 p0, 0x3fd
                    goto :original

                    :watch_later
                    const/16 p0, 0x3
                    goto :original

                    :offline_download
                    const/16 p0, 0x93
                    goto :original

                    :fashion_logo
                    const/16 p0, 0x291
                    goto :original

                    :trending
                    const/16 p0, 0xc9
                    goto :original

                    :flag
                    const/16 p0, 0x34
                    goto :original

                    :gaming_logo
                    const/16 p0, 0x229
                    goto :original

                    :playlists
                    const/16 p0, 0x7
                    goto :original

                    :view_list
                    const/16 p0, 0xb9
                    goto :original

                    :feedback
                    const/16 p0, 0x62
                    goto :original

                    :my_videos
                    const/16 p0, 0x292
                    goto :original

                    :news
                    const/16 p0, 0x6d
                    goto :original

                    :broadcast
                    const/16 p0, 0x3c4
                    goto :original

                    :help
                    const/16 p0, 0x50
                    goto :original

                    :live
                    const/16 p0, 0x66
                    goto :original

                    :content_cut
                    const/16 p0, 0x240
                    goto :original

                    :likes_playlist
                    const/16 p0, 0x10
                    goto :original

                    :playables_logo
                    const/16 p0, 0x41f
                    goto :original

                    :trophy
                    const/16 p0, 0x28d
                    goto :original

                    :yt_music_mono
                    const/16 p0, 0x2c0
                    goto :original

                    :course
                    const/16 p0, 0x24b
                    goto :original

                    :music
                    const/16 p0, 0x15
                    goto :original

                    :account_box
                    const/16 p0, 0x102
                    goto :original

                    :save_playlist
                    const/16 p0, 0x3a
                    goto :original

                    :learning
                    const/16 p0, 0x4d0
                    goto :original
                """,
                ExternalLabel("original", getInstruction(0))
            )
        }
    }
}
}
@Suppress("unused")
val addMissingResourcesPatch = resourcePatch(
    ADD_MISSING_RESOURCES.title,
    ADD_MISSING_RESOURCES.summary,
) {
    compatibleWith(COMPATIBLE_PACKAGE)

    dependsOn(
        settingsPatch,
        addMissingResourcesBytecodePatch,
    )

    execute {

        // region set some aliases
        document("res/values/drawables.xml").use { document ->
            val rootNode = document.documentElement

            val baseAliases: Map<String, String> = mapOf(
                "ic_right_like_off_shadowed" to "@drawable/quantum_ic_thumb_up_white_24",
                "ic_right_like_on_shadowed" to "@drawable/quantum_ic_thumb_up_white_24",
                "ic_right_dislike_off_shadowed" to "@drawable/quantum_ic_thumb_down_white_24",
                "ic_right_dislike_on_shadowed" to "@drawable/quantum_ic_thumb_down_white_24",
                "ic_right_comment_shadowed" to "@drawable/yt_fill_message_bubble_right_black_24",
                "ic_right_share_shadowed" to "@drawable/button_color_transparent_background",
                "ic_remix_filled_white_shadowed" to "@drawable/ic_remix_filled_white_24",
                "yt_outline_thumb_up_black_18" to "@drawable/quantum_ic_thumb_up_white_16",
                "yt_outline_thumb_up_black_24" to "@drawable/quantum_ic_thumb_up_white_24",
                "yt_outline_thumb_down_black_18" to "@drawable/quantum_ic_thumb_down_white_16",
                "yt_outline_thumb_down_black_24" to "@drawable/quantum_ic_thumb_down_white_24",
                "yt_fill_spark_black_24" to "@drawable/yt_fill_sparkle_white_24",
            )

            // On 19.x, also alias 20.x Shorts Cairo 28dp/32dp drawables back to 19.x solid white icons
            val shortsCairoAliases: Map<String, String> = if (isVersion19) {
                mapOf(
                    "youtube_shorts_like_outline_32dp" to "@drawable/ic_right_like_off_shadowed",
                    "youtube_shorts_like_fill_32dp" to "@drawable/ic_right_like_on_shadowed",
                    "youtube_shorts_thumbs_up_outline_28dp" to "@drawable/ic_right_like_off_shadowed",
                    "youtube_shorts_thumbs_up_fill_28dp" to "@drawable/ic_right_like_on_shadowed",
                    "youtube_shorts_dislike_outline_32dp" to "@drawable/ic_right_dislike_off_shadowed",
                    "youtube_shorts_dislike_fill_32dp" to "@drawable/ic_right_dislike_on_shadowed",
                    "youtube_shorts_thumbs_down_outline_28dp" to "@drawable/ic_right_dislike_off_shadowed",
                    "youtube_shorts_thumbs_down_fill_28dp" to "@drawable/ic_right_dislike_on_shadowed",
                    "youtube_shorts_comment_outline_32dp" to "@drawable/ic_right_comment_shadowed",
                    "youtube_shorts_comment_outline_28dp" to "@drawable/ic_right_comment_shadowed",
                    "youtube_shorts_share_outline_32dp" to "@drawable/ic_right_share_shadowed",
                    "youtube_shorts_share_outline_28dp" to "@drawable/ic_right_share_shadowed",
                    "youtube_shorts_remix_outline_32dp" to "@drawable/ic_remix_filled_white_shadowed",
                    "youtube_shorts_remix_outline_28dp" to "@drawable/ic_remix_filled_white_shadowed",
                    "youtube_shorts_save_outline_32dp" to "@drawable/button_color_transparent_background",
                    "youtube_shorts_save_outline_28dp" to "@drawable/button_color_transparent_background",
                    "youtube_shorts_save_fill_32dp" to "@drawable/button_color_transparent_background",
                    "youtube_shorts_save_fill_28dp" to "@drawable/button_color_transparent_background",
                    "youtube_shorts_save_fill_selected_32dp" to "@drawable/button_color_transparent_background",
                    "youtube_shorts_save_fill_unselected_32dp" to "@drawable/button_color_transparent_background",
                )
            } else {
                emptyMap()
            }

            (baseAliases + shortsCairoAliases).forEach { (name, target) ->
                val item = document.createElement("item").apply {
                    setAttribute("name", name)
                    setAttribute("type", "drawable")
                    textContent = target
                }
                rootNode.appendChild(item)
            }
        }
/*
 * Inactive 16.40.36 Legacy PivotBar Mappings (saved for backporting to 16.40.36):
 *   0x45  -> :tab_library   # 69  TAB_ACCOUNT -> 68 TAB_LIBRARY (0x44)
 *   0xef  -> :tab_library   # 239 ACCOUNT_CIRCLE -> 68 TAB_LIBRARY (0x44)
 *   0x486 -> :tab_library   # 1158 ACCOUNT_CIRCLE_CAIRO -> 68 TAB_LIBRARY (0x44)
 *   0x308 -> :tab_explore   # 776 TAB_SHORTS -> 292 TAB_EXPLORE (0x124)
 *   0x485 -> :tab_explore   # 1157 TAB_SHORTS_CAIRO -> 292 TAB_EXPLORE (0x124)
 *
 *   :tab_library
 *   const/16 p0, 0x44
 *   goto :original
 *
 *   :tab_explore
 *   const/16 p0, 0x124
 *   goto :original
 */
        // endregion

        // region add resources

        copyResources(
            "addmissingresources",
            ResourceGroup("drawable", "ic_waveform_elements.xml")
        )

        // endregion

        addPreference(ADD_MISSING_RESOURCES)

    }
}