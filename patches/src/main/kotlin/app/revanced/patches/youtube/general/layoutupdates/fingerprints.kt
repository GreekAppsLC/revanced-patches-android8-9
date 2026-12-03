package app.revanced.patches.youtube.general.layoutupdates

import app.revanced.util.fingerprint.legacyFingerprint

internal val configFlushFingerprint = legacyFingerprint(
    name = "configFlushFingerprint",
    returnType = "V",
    parameters = emptyList(),
    strings = listOf(
        "com.google.android.libraries.youtube.innertube.hot_stored_timestamp",
        "com.google.android.libraries.youtube.innertube.cold_stored_timestamp",
    ),
    customFingerprint = { methodDef, classDef ->
        methodDef.name == "x" &&
            (
                classDef.type == "Laeel;" || // 20.26.46
                classDef.type == "Laafh;" || // 19.11.36
                classDef.type == "Laada;" || // 19.07.40
                classDef.type == "Lzze;"     // 19.05.36
            )
    }
)