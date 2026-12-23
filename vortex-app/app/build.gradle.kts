plugins {
    id("com.android.application")
}

android {
    namespace = "dev.vortex.studio"
    compileSdk = 36

    defaultConfig {
        applicationId = "dev.vortex.studio"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }
}
