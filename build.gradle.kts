plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    // NECESARIO: Para que el modelo Personaje sea Parcelable [cite: 32]
    id("kotlin-parcelize")
}

android {
    namespace = "com.example.thesinso"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.thesinso"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    // NECESARIO: Activa ViewBinding para las vistas
    buildFeatures {
        viewBinding = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    // LIBRERÍAS DE RED E IMÁGENES [cite: 33, 34]
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.picasso:picasso:2.8")

    // LIBRERÍAS DE ARQUITECTURA (ViewModel y LiveData) [cite: 28]
    implementation("androidx.activity:activity-ktx:1.8.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.6.2")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.6.2")

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}