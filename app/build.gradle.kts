plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("com.google.devtools.ksp")
    id("kotlin-parcelize")
}

android {
    namespace = "com.example.recipecomposeapp"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.recipecomposeapp"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    // Extended Material Icons
    implementation(libs.androidx.compose.material.icons.extended)
    // Splash Screen (Android 12+)
    implementation(libs.androidx.core.splashscreen)
    // Downloadable Fonts (Google Fonts)
    implementation(libs.androidx.compose.ui.text.google.fonts)
    // Coil for Compose (image loading)
    implementation(libs.coil.compose)
    // Retrofit & Moshi
    implementation(libs.retrofit)
    implementation(libs.moshi)
    implementation(libs.androidx.compose.foundation.layout)
    implementation(libs.androidx.material3)
    ksp(libs.moshi.kotlin.codegen)
    implementation(libs.converter.moshi)
    // Shared Preferences
    implementation(libs.androidx.preference.ktx)
    // Room (Database)
    implementation(libs.androidx.room.ktx)
    implementation(libs.room.runtime)
    ksp(libs.room.compiler)
    // navigation
    implementation(libs.androidx.navigation.compose)
    // Security & Encryption
    implementation(libs.androidx.security.crypto)
    // Preferences DataStore (key-value)
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.androidx.datastore.core)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}