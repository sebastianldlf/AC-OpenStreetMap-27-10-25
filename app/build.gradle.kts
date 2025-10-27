plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.openstreetmap_27_10_25"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.openstreetmap_27_10_25"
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
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    
    // Fragment dependencies
    implementation("androidx.fragment:fragment:1.6.2")
    
    // OSMDroid dependencies
    implementation("org.osmdroid:osmdroid-android:6.1.18")
    
    // Geocoding dependencies
    implementation("com.google.android.gms:play-services-location:21.0.1")
    implementation("com.google.android.gms:play-services-maps:18.2.0")
    
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}