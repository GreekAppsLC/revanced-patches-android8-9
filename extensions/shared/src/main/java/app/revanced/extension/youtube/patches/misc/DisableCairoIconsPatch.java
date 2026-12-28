package app.revanced.extension.youtube.patches.misc;

import android.util.SparseIntArray;
import app.revanced.extension.shared.utils.ResourceUtils;
import app.revanced.extension.shared.utils.ResourceUtils.ResourceType;
import app.revanced.extension.youtube.settings.Settings;

@SuppressWarnings("unused")
public final class DisableCairoIconsPatch {

    private static final SparseIntArray ICON_TYPE_MAP = new SparseIntArray();
    private static SparseIntArray DRAWABLE_ID_MAP;
    private static final java.util.Map<String, String> DRAWABLE_NAME_MAP = new java.util.HashMap<>();

    static {
        ICON_TYPE_MAP.put(1150, 741);  // PREMIUM_STANDALONE_CAIRO -> PREMIUM_STANDALONE
        ICON_TYPE_MAP.put(1154, 406);  // TAB_HOME_CAIRO -> TAB_HOME
        ICON_TYPE_MAP.put(1155, 408);  // TAB_SUBSCRIPTIONS_CAIRO -> TAB_SUBSCRIPTIONS
        ICON_TYPE_MAP.put(1156, 355);  // TAB_ACTIVITY_CAIRO -> TAB_ACTIVITY
        ICON_TYPE_MAP.put(1157, 776);  // TAB_SHORTS_CAIRO -> TAB_SHORTS
        ICON_TYPE_MAP.put(1158, 239);  // ACCOUNT_CIRCLE_CAIRO -> ACCOUNT_CIRCLE
        ICON_TYPE_MAP.put(1159, 504);  // INCOGNITO_CAIRO -> INCOGNITO_CIRCLE
        ICON_TYPE_MAP.put(1160, 60);   // SEARCH_CAIRO -> SEARCH
        ICON_TYPE_MAP.put(1161, 734);  // CREATION_TAB_LARGE_CAIRO -> CREATION_TAB_LARGE
        ICON_TYPE_MAP.put(1162, 44);   // SETTINGS_CAIRO -> SETTINGS
        ICON_TYPE_MAP.put(1174, 100);  // SHARE_CAIRO -> SHARE_ARROW
        ICON_TYPE_MAP.put(1183, 2);    // WATCH_HISTORY_CAIRO -> WATCH_HISTORY
        ICON_TYPE_MAP.put(1184, 789);  // SHOPPING_BAG_CAIRO -> SHOPPING_BAG
        ICON_TYPE_MAP.put(1185, 264);  // NOTIFICATIONS_CAIRO -> NOTIFICATIONS
        ICON_TYPE_MAP.put(1186, 565);  // BOOKMARK_CAIRO -> BOOKMARK
        ICON_TYPE_MAP.put(1187, 19);   // EXPAND_CAIRO -> EXPAND
        ICON_TYPE_MAP.put(1188, 221);  // CHEVRON_RIGHT_CAIRO -> CHEVRON_RIGHT
        ICON_TYPE_MAP.put(1189, 20);   // COLLAPSE_CAIRO -> COLLAPSE
        ICON_TYPE_MAP.put(1190, 1021); // CLAPPERBOARD_CAIRO -> CLAPPERBOARD
        ICON_TYPE_MAP.put(1191, 3);    // WATCH_LATER_CAIRO -> WATCH_LATER
        ICON_TYPE_MAP.put(1192, 147);  // OFFLINE_DOWNLOAD_CAIRO -> OFFLINE_DOWNLOAD
        ICON_TYPE_MAP.put(1193, 657);  // FASHION_LOGO_CAIRO -> FASHION_LOGO
        ICON_TYPE_MAP.put(1194, 201);  // TRENDING_CAIRO -> TRENDING
        ICON_TYPE_MAP.put(1195, 52);   // FLAG_CAIRO -> FLAG
        ICON_TYPE_MAP.put(1196, 553);  // GAMING_LOGO_CAIRO -> GAMING_LOGO
        ICON_TYPE_MAP.put(1197, 7);    // PLAYLISTS_CAIRO -> PLAYLISTS
        ICON_TYPE_MAP.put(1198, 185);  // VIEW_LIST_CAIRO -> VIEW_LIST
        ICON_TYPE_MAP.put(1199, 98);   // FEEDBACK_CAIRO -> FEEDBACK
        ICON_TYPE_MAP.put(1200, 658);  // MY_VIDEOS_CAIRO -> MY_VIDEOS
        ICON_TYPE_MAP.put(1201, 109);  // NEWS_CAIRO -> NEWS
        ICON_TYPE_MAP.put(1202, 964);  // BROADCAST_CAIRO -> BROADCAST
        ICON_TYPE_MAP.put(1203, 80);   // HELP_CAIRO -> HELP
        ICON_TYPE_MAP.put(1204, 102);  // LIVE_CAIRO -> LIVE
        ICON_TYPE_MAP.put(1205, 576);  // CONTENT_CUT_CAIRO -> CONTENT_CUT
        ICON_TYPE_MAP.put(1206, 16);   // LIKES_PLAYLIST_CAIRO -> LIKES_PLAYLIST
        ICON_TYPE_MAP.put(1207, 1055); // PLAYABLES_LOGO_CAIRO -> PLAYABLES_LOGO
        ICON_TYPE_MAP.put(1208, 653);  // TROPHY_CAIRO -> TROPHY
        ICON_TYPE_MAP.put(1209, 704);  // YOUTUBE_MUSIC_MONOCHROME_CAIRO -> YOUTUBE_MUSIC_MONOCHROME
        ICON_TYPE_MAP.put(1210, 587);  // COURSE_CAIRO -> COURSE
        ICON_TYPE_MAP.put(1211, 21);   // MUSIC_CAIRO -> MUSIC
        ICON_TYPE_MAP.put(1214, 258);  // ACCOUNT_BOX_CAIRO -> ACCOUNT_BOX
        ICON_TYPE_MAP.put(1221, 147);  // OFFLINE_DOWNLOAD_COMPLETE_FILL -> OFFLINE_DOWNLOAD
        ICON_TYPE_MAP.put(1222, 58);   // SHORTS_SAVE_OFF -> SAVE_PLAYLIST
        ICON_TYPE_MAP.put(1223, 58);   // SHORTS_SAVE_ON -> SAVE_PLAYLIST
        ICON_TYPE_MAP.put(1233, 1232); // LEARNING_CAIRO -> LEARNING
        ICON_TYPE_MAP.put(1266, 565);  // TAB_BOOKMARK -> BOOKMARK
    }

    private static SparseIntArray getDrawableMap() {
        if (DRAWABLE_ID_MAP == null) {
            SparseIntArray map = new SparseIntArray();
            putDrawable(map, "youtube_shorts_like_outline_32dp", "ic_right_like_off_shadowed");
            putDrawable(map, "youtube_shorts_like_fill_32dp", "ic_right_like_on_shadowed");
            putDrawable(map, "youtube_shorts_thumbs_up_outline_28dp", "ic_right_like_off_shadowed");
            putDrawable(map, "youtube_shorts_thumbs_up_fill_28dp", "ic_right_like_on_shadowed");
            putDrawable(map, "youtube_shorts_dislike_outline_32dp", "ic_right_dislike_off_shadowed");
            putDrawable(map, "youtube_shorts_dislike_fill_32dp", "ic_right_dislike_on_shadowed");
            putDrawable(map, "youtube_shorts_thumbs_down_outline_28dp", "ic_right_dislike_off_shadowed");
            putDrawable(map, "youtube_shorts_thumbs_down_fill_28dp", "ic_right_dislike_on_shadowed");
            putDrawable(map, "youtube_shorts_comment_outline_32dp", "yt_fill_message_bubble_right_black_24");
            putDrawable(map, "youtube_shorts_comment_outline_28dp", "yt_fill_message_bubble_right_black_24");
            putDrawable(map, "youtube_shorts_share_outline_32dp", "ic_right_share_shadowed");
            putDrawable(map, "youtube_shorts_share_outline_28dp", "ic_right_share_shadowed");
            putDrawable(map, "youtube_shorts_remix_outline_32dp", "ic_remix_filled_white_shadowed");
            putDrawable(map, "youtube_shorts_remix_outline_28dp", "ic_remix_filled_white_shadowed");
                        // Navigation bar & top bar Cairo icons
            putDrawable(map, "yt_fill_home_cairo_black_24", "yt_fill_home_black_24");
            putDrawable(map, "yt_outline_home_cairo_black_24", "yt_outline_home_black_24");
            putDrawable(map, "yt_fill_subscriptions_cairo_black_24", "yt_fill_subscriptions_black_24");
            putDrawable(map, "yt_outline_subscriptions_cairo_black_24", "yt_outline_subscriptions_black_24");
            putDrawable(map, "yt_fill_youtube_shorts_cairo_black_24", "yt_fill_youtube_shorts_black_24");
            putDrawable(map, "yt_outline_youtube_shorts_cairo_black_24", "yt_outline_youtube_shorts_black_24");
            putDrawable(map, "yt_fill_bell_cairo_black_24", "yt_fill_bell_black_24");
            putDrawable(map, "yt_outline_bell_cairo_black_24", "yt_outline_bell_black_24");
            putDrawable(map, "yt_outline_search_cairo_black_24", "reel_search_bold_24dp");
            putDrawable(map, "yt_outline_overflow_vertical_cairo_black_24", "reel_more_vertical_bold_24dp");
            putDrawable(map, "yt_fill_chromecast_cairo_black_24", "yt_fill_chromecast_black_24");
            putDrawable(map, "yt_outline_chromecast_cairo_black_24", "yt_outline_chromecast_black_24");
            putDrawable(map, "yt_fill_compass_cairo_black_24", "yt_fill_compass_black_24");
            putDrawable(map, "yt_outline_compass_cairo_black_24", "yt_outline_compass_black_24");
            putDrawable(map, "yt_outline_gear_cairo_black_24", "yt_outline_gear_black_24");
            putDrawable(map, "yt_outline_share_cairo_black_24", "yt_outline_share_black_24");
            putDrawable(map, "yt_outline_arrow_left_cairo_black_24", "yt_outline_arrow_left_white_24");
            putDrawable(map, "ic_youtube_shorts_24_cairo", "ic_youtube_shorts_24");
            DRAWABLE_ID_MAP = map;
        }
        return DRAWABLE_ID_MAP;
    }

    private static void putDrawable(SparseIntArray map, String cairoName, String classicName) {
        DRAWABLE_NAME_MAP.put(cairoName, classicName);
        int cairoId = ResourceUtils.getIdentifier(cairoName, ResourceType.DRAWABLE);
        int classicId = ResourceUtils.getIdentifier(classicName, ResourceType.DRAWABLE);
        if (cairoId != 0 && classicId != 0) {
            map.put(cairoId, classicId);
        }
    }

    public static int remapIconType(int iconType) {
        if (!Settings.DISABLE_CAIRO_ICONS.get()) {
            return iconType;
        }
        return ICON_TYPE_MAP.get(iconType, iconType);
    }

    public static int remapDrawableId(int drawableId) {
        if (!Settings.DISABLE_CAIRO_ICONS.get()) {
            return drawableId;
        }
        return getDrawableMap().get(drawableId, drawableId);
    }
    public static String remapDrawableName(String name) {
        if (!Settings.DISABLE_CAIRO_ICONS.get() || name == null) {
            return name;
        }
        getDrawableMap();
        String mapped = DRAWABLE_NAME_MAP.get(name);
        if (mapped != null) {
            return mapped;
        }
        if (name.contains("_cairo")) {
            String fallback = name.replace("_cairo", "");
            if (ResourceUtils.getIdentifier(fallback, ResourceType.DRAWABLE) != 0) {
                return fallback;
            }
        }
        return name;
    }
}