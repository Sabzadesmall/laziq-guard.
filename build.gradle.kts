plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.laziq.guard"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.laziq.guard"
        minSdk = 26
        targetSdk = 32
        versionCode = 1
        versionName = "1.0"
    }
}
