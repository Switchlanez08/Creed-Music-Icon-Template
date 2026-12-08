plugins {
    id("com.android.application")
}

android {
    namespace = "com.creedmusic.iconpack.modern"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.creedmusic.iconpack.modern"
        minSdk = 33
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
