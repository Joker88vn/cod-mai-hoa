plugins { id("com.android.application") }
android {
    namespace = "vn.daopham.codmaihoa"
    compileSdk = 34
    defaultConfig { applicationId = "vn.daopham.codmaihoa"; minSdk = 24; targetSdk = 34; versionCode = 1; versionName = "1.0" }
    signingConfigs { create("cod") { storeFile = file("codmaihoa.jks"); storePassword = "codmaihoa123"; keyAlias = "codmaihoa"; keyPassword = "codmaihoa123" } }
    buildTypes {
        release { isMinifyEnabled = false; signingConfig = signingConfigs.getByName("cod") }
        debug { signingConfig = signingConfigs.getByName("cod") }
    }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    lint { abortOnError = false; checkReleaseBuilds = false }
}
