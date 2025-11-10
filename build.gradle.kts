plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.jetbrains.kotlin.serialization)
}

android {
    namespace = "com.sparsh.one_piece"
    compileSdk = 36

    defaultConfig {
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

//noinspection UseTomlInstead
dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // region Chucker
    debugApi("com.github.chuckerteam.chucker:library:4.2.0")
    releaseApi("com.github.chuckerteam.chucker:library-no-op:4.2.0")
    // endregion

    // region compose collectAsStateWithLifecycle
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.9.4")
    // endregion

    // region Preference Datastore
    api("androidx.datastore:datastore-preferences:1.1.7")
    // endregion

    // region lottie
    api("com.airbnb.android:lottie-compose:6.7.1")
    // endregion

    // region Retrofit
    api("com.squareup.retrofit2:retrofit:3.0.0")
    api("com.squareup.retrofit2:converter-gson:3.0.0")
    api("com.squareup.okhttp3:logging-interceptor:5.3.0")
    api("com.squareup.okhttp3:okhttp-dnsoverhttps:5.3.0")
    // endregion


    // region coil
    api("io.coil-kt:coil-compose:2.7.0")
    // endregion
}