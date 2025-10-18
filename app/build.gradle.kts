plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "kp.etasc.guessnumber"
    compileSdk = 36

    defaultConfig {
        applicationId = "kp.etasc.guessnumber"
        minSdk = 24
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    //NavComponent
    implementation(libs.navigation.fragment)
    implementation(libs.navigation.ui)

    //Glide
    implementation(libs.glide)


    //Lottie
    implementation(libs.lottie)
}