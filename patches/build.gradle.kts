group = "app.revanced"

patches {
    about {
        name = "GreeceTube for Android 8-9"
        description = "Greek Patches for YouTube 20.26.46"
        source = "https://github.com/GreekAppsLC/revanced-patches-android8-9"
        author = "Borsec22"
        contact = "https://github.com/Borsec22"
        website = "https://github.com/Borsec22"
        license = "GNU General Public License v3.0"
    }
}

dependencies {
    // Used by JsonGenerator.
    implementation(libs.gson)
}

tasks {
    jar {
        // A classes.dex from CoreLibraryDesugaring
        from("../extensions/shared/build/intermediates/desugar_lib_dex/release/classes1000.dex") {
            into("extensions")
            rename { "desugarlib.rve" }
        }
        exclude("app/revanced/generator", "music")
    }
    register<JavaExec>("generatePatchesFiles") {
        description = "Generate patches files"

        dependsOn(build)

        classpath = sourceSets["main"].runtimeClasspath
        mainClass.set("app.revanced.generator.MainKt")
    }
    // Used by gradle-semantic-release-plugin.
    publish {
        dependsOn("generatePatchesFiles")
    }
}

kotlin {
    compilerOptions {
        freeCompilerArgs = listOf("-Xcontext-receivers")
    }
}

tasks.withType<Sign>().configureEach {
    enabled = false
}