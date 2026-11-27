plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.ksp) // Switched to use your libs.versions.toml alias
}

// Plugin Firebase google-services hanya di-apply jika google-services.json sudah ditaruh di folder app/.
// Jadi build tetap jalan walau file konfigurasi Firebase belum ada.
if (file("google-services.json").exists()) {
    apply(plugin = "com.google.gms.google-services")
}

android {
    namespace = "com.example.proyek_mdp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.proyek_mdp"
        minSdk = 24
        targetSdk = 35 // Ubah ke 35
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        // Include x86_64 so Android XR Emulator uses native libraries.
        ndk {
            abiFilters += listOf("arm64-v8a", "armeabi-v7a", "x86_64")
        }
    }

    // UPDATE INI: Gunakan Java 17
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    // UPDATE INI: Gunakan Target 17
    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        viewBinding = true
    }

    packaging {
        resources.excludes += listOf(
            "META-INF/DEPENDENCIES",
            "META-INF/LICENSE",
            "META-INF/LICENSE.txt",
            "META-INF/license.txt",
            "META-INF/NOTICE",
            "META-INF/NOTICE.txt",
            "META-INF/notice.txt",
            "META-INF/ASL2.0",
            "META-INF/*.kotlin_module"
        )
    }
}

dependencies {
    // --- FROM VERSION CATALOG ---
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
    implementation(libs.androidx.tools.core)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    // --- HARDCODED DEPENDENCIES ---
    implementation("androidx.cardview:cardview:1.0.0")
    // recyclerview
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // cameraX
    implementation("androidx.camera:camera-core:1.4.1")
    implementation("androidx.camera:camera-camera2:1.4.1")
    implementation("androidx.camera:camera-lifecycle:1.4.1")
    implementation("androidx.camera:camera-view:1.4.1")

    // ML Kit OCR
    implementation("com.google.mlkit:text-recognition:16.0.1")
    implementation("com.google.mlkit:text-recognition-chinese:16.0.0")
    implementation("com.google.mlkit:text-recognition-japanese:16.0.0")

    // retrofit
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")

    // coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

    // glide
    implementation("com.github.bumptech.glide:glide:4.16.0")

    // ROOM
    implementation("androidx.room:room-runtime:2.7.0")
    implementation("androidx.room:room-ktx:2.7.0")
    ksp("androidx.room:room-compiler:2.7.0")

    // ARCore & SceneView
    implementation("com.google.ar:core:1.48.0")
    implementation("io.github.sceneview:arsceneview:2.3.0")
    // Jetpack XR foundation. XR session is created only on Android XR devices.
    implementation("androidx.xr.runtime:runtime:1.0.0-beta02")
    implementation("androidx.xr.scenecore:scenecore:1.0.0-beta02")
    implementation("androidx.xr.arcore:arcore:1.0.0-beta02")
    implementation("io.coil-kt:coil:2.7.0")

    // 1. TAMBAHKAN INI (Lifecycle KTX - Ini yang menyediakan lifecycleScope)
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.2")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.2")

    // 2. TAMBAHKAN INI (Coroutines Core - Untuk memperbaiki error Supertype)
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.1")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    implementation("com.google.guava:guava:33.3.1-android")

    // WorkManager (Untuk Sync Background)
    implementation("androidx.work:work-runtime-ktx:2.9.0")

    // ZXing for QR Code
    implementation("com.google.zxing:core:3.5.3")

    // --- FIREBASE ---
    // BOM mengatur versi semua modul Firebase
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.storage) // upload gambar ke Firebase Storage
    implementation(libs.firebase.auth)    // login/register via Firebase Auth
    implementation(libs.firebase.firestore) // Cloud Firestore
    implementation(libs.mediapipe.tasks.vision) // MediaPipe Tasks Vision for Pose Landmarker
    implementation(libs.kotlinx.coroutines.play.services) // .await() untuk Task Firebase
}
