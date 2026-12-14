
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.nexar.launcher"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.nexar.launcher"
        minSdk = 23
        targetSdk = 28
        versionCode = 1
        versionName = "2.0-core-alpha"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}

kotlin {
    jvmToolchain(17)
}
