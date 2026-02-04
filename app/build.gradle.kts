plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.services)
}

android {
    namespace = "com.jdev.litrocustomer_v2"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.jdev.litrocustomer_v2"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "2.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        viewBinding = true
        dataBinding = true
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
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.annotation)
    implementation(libs.lifecycle.livedata.ktx)
    implementation(libs.lifecycle.viewmodel.ktx)
    implementation(libs.activity)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // ========== ANDROID CORE ==========
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.core:core-splashscreen:1.0.1")

    // ========== ARCHITECTURE COMPONENTS (MVVM for Java) ==========
    // ViewModel
    implementation("androidx.lifecycle:lifecycle-viewmodel:2.7.0")
    // LiveData
    implementation("androidx.lifecycle:lifecycle-livedata:2.7.0")
    // Lifecycle
    implementation("androidx.lifecycle:lifecycle-runtime:2.7.0")
    // Lifecycle Compiler (for Java annotation processing)
    annotationProcessor("androidx.lifecycle:lifecycle-compiler:2.7.0")

    // ========== GOOGLE SIGN-IN ==========
    implementation("com.google.android.gms:play-services-auth:20.7.0")


    // ========== FIREBASE ==========
    implementation(platform("com.google.firebase:firebase-bom:34.8.0"))
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-firestore")
    implementation("com.google.firebase:firebase-messaging")

    // ========== LOCAL STORAGE (Room Database) ==========
    implementation("androidx.room:room-runtime:2.6.1")
    annotationProcessor("androidx.room:room-compiler:2.6.1")

    // ========== NETWORKING ==========
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
    implementation("com.google.code.gson:gson:2.10.1")
}