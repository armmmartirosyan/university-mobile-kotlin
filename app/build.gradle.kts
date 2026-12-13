plugins {
    alias(libs.plugins.android.application)
    // Since Kotlin 2.0 the Compose compiler is a Gradle plugin; compose = true
    // below does not build without it. Its version must match the Kotlin
    // version that AGP uses (see "kotlin" in libs.versions.toml).
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.shoppingpreferences"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.shoppingpreferences"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)

    // The Compose BOM keeps the versions of all Compose libraries in step,
    // so the Compose libraries below are listed without their own version.
    val composeBom = platform(libs.androidx.compose.bom)
    implementation(composeBom)
    // Core Compose UI.
    implementation(libs.androidx.compose.ui)
    // Material 3 Compose elements: Button, TextField, etc.
    implementation(libs.androidx.compose.material3)
    // setContent { } for using Compose UI inside an Activity.
    implementation(libs.androidx.activity.compose)
    // For @Preview.
    implementation(libs.androidx.compose.ui.tooling.preview)
    // Android Studio tools for inspecting and debugging Compose UI.
    debugImplementation(libs.androidx.compose.ui.tooling)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}