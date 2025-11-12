plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.mahindra.flavor_poc"
    compileSdk = 36


    defaultConfig {
        applicationId = "com.mahindra.flavor_poc"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    flavorDimensions += listOf("version", "environment")

    productFlavors {
        // version flavors
        create("M11") {
            dimension = "version"
            applicationIdSuffix = ".m11"
            versionNameSuffix = "-m11"

        }
        create("M110") {
            dimension = "version"
            applicationIdSuffix = ".m110"
            versionNameSuffix = "-m110"

        }
        // environment flavors
        create("High") {
            dimension = "environment"
            applicationIdSuffix = ".high"
            versionNameSuffix = "-high"

        }

        create("Mid") {
            dimension = "environment"
            applicationIdSuffix = ".mid"
            versionNameSuffix = "-mid"


        }

        create("Low") {
            dimension = "environment"
            applicationIdSuffix = ".low"
            versionNameSuffix = "-low"


        }

    }


    buildTypes {
        release {
            isDebuggable = false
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
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
    implementation("androidx.car.app:app:1.7.0")
}