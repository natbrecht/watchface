plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.minimal.watchface"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.minimal.watchface"
        minSdk = 34
        targetSdk = 36
        versionCode = 2
        versionName = "2.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    // Watch Face Format is declarative XML and resource-only.
}
