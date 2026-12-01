plugins {
    id("com.android.application")
}

android {
    namespace = "ma.mesbah.energie"
    compileSdk = 35

    defaultConfig {
        applicationId = "ma.mesbah.energie"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
