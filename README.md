## Note on Contributions
Due to switching GitHub accounts during development, some commits appear under `aminabrkovic` and others under `brkii`. Both represent the same contributor.

## Another Note**
All project functionalities are working correctly. However, on some versions of Android Studio, JDK 17 is required. To ensure compatibility, simply update the JDK version to 17 in the Gradle build scripts.
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.example.challengeme"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.example.challengeme"
        minSdk = 24
        targetSdk = 35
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
    // Change Java compatibility to 17
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        // Change JVM target to 17
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = libs.versions.compose.compiler.get()
    }
}
// Change toolchain to JDK 17
kotlin {
    jvmToolchain(17)
    sourceSets.all {
        kotlin.srcDir("build/generated/ksp/$name/kotlin")
    }
}
