plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {

    namespace = "com.example.homestayapp"

    compileSdk = 36

    defaultConfig {

        applicationId = "com.example.homestayapp"

        minSdk = 24
        targetSdk = 36

        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {

        release {

            isMinifyEnabled = false

            proguardFiles(
                getDefaultProguardFile(
                    "proguard-android-optimize.txt"
                ),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {

        sourceCompatibility =
            JavaVersion.VERSION_11

        targetCompatibility =
            JavaVersion.VERSION_11
    }

    kotlinOptions {

        jvmTarget = "11"
    }

    buildFeatures {

        compose = true
    }

    composeOptions {

        kotlinCompilerExtensionVersion = "1.5.14"
    }

    packaging {

        resources {

            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {

    // CORE

    implementation(libs.androidx.core.ktx)

    implementation(
        libs.androidx.lifecycle.runtime.ktx
    )

    implementation(
        libs.androidx.activity.compose
    )

    // COMPOSE BOM

    implementation(
        platform(libs.androidx.compose.bom)
    )

    androidTestImplementation(
        platform(libs.androidx.compose.bom)
    )

    // COMPOSE UI

    implementation(libs.androidx.compose.ui)

    implementation(
        libs.androidx.compose.ui.graphics
    )

    implementation(
        libs.androidx.compose.ui.tooling.preview
    )

    implementation(
        libs.androidx.compose.material3
    )

    // NAVIGATION

    implementation(
        "androidx.navigation:navigation-compose:2.7.7"
    )

    // MATERIAL ICONS

    implementation(
        "androidx.compose.material:material-icons-extended"
    )

    // COIL IMAGE LOADING

    implementation(
        "io.coil-kt:coil-compose:2.6.0"
    )

    // OPTIONAL ANIMATIONS

    implementation(
        "com.airbnb.android:lottie-compose:6.4.0"
    )

    // OPTIONAL SYSTEM UI

    implementation(
        "com.google.accompanist:accompanist-systemuicontroller:0.34.0"
    )

    // TESTING

    testImplementation(libs.junit)

    androidTestImplementation(
        libs.androidx.junit
    )

    androidTestImplementation(
        libs.androidx.espresso.core
    )

    androidTestImplementation(
        libs.androidx.compose.ui.test.junit4
    )

    // DEBUG

    debugImplementation(
        libs.androidx.compose.ui.tooling
    )

    debugImplementation(
        libs.androidx.compose.ui.test.manifest
    )
}