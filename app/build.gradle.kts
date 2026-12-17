plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.ktlint)
}

ktlint {
    filter {
        exclude { it.file.invariantSeparatorsPath.contains("/build/") }
    }
}

val appVersion = providers.gradleProperty("appVersion").orElse("1.0.2")
val generatedAppVersionDir = layout.buildDirectory.dir("generated/appVersion/kotlin")

val generateAppVersion by tasks.registering {
    val version = appVersion
    val outputDir = generatedAppVersionDir
    inputs.property("appVersion", version)
    outputs.dir(outputDir)
    doLast {
        val value = version.get()
        val file = outputDir.get().file("com/czh/rediscompose/app/AppVersion.kt").asFile
        file.parentFile.mkdirs()
        file.writeText(
            """
            package com.czh.rediscompose.app

            internal object AppVersion {
                const val VERSION = "$value"
                const val SHORT_VERSION = "v$value"
            }
            """.trimIndent() + "\n",
        )
    }
}

kotlin {
    jvmToolchain(21)
    jvm()

    sourceSets {
        commonMain {
            kotlin.srcDir(generateAppVersion)
        }
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.materialIconsExtended)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.kotlinx.serialization.json)
        }
        jvmMain.dependencies {
            implementation(libs.jedis)
            implementation(libs.jsch)
            implementation(libs.kotlinx.coroutinesSwing)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

compose.resources {
    publicResClass = true
    packageOfResClass = "com.czh.rediscompose.resources"
}
