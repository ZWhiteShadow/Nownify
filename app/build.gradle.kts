java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)

    id("com.google.gms.google-services")
}

android {
    namespace = "com.wadehelquist.nownify"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.wadehelquist.nownify"
        minSdk = 23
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlin {
        jvmToolchain(17)
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "META-INF/DEPENDENCIES"
            excludes += "META-INF/LICENSE"
            excludes += "META-INF/LICENSE.txt"
            excludes += "META-INF/NOTICE"
            excludes += "META-INF/NOTICE.txt"
            excludes += "META-INF/INDEX.LIST"
            pickFirsts += "META-INF/DEPENDENCIES"
            pickFirsts += "mozilla/public-suffix-list.txt"
        }
    }
}

configurations.all {
    exclude(group = "com.google.protobuf", module = "protobuf-javalite")
    exclude(group = "com.google.protobuf", module = "proto-google-common-protos")
}

dependencies {

    // OpenAI dependencies
    implementation("com.openai:openai-java:3.1.2")

    // Firebase BOM dependencies
    implementation(platform(libs.firebaseBom))
    
    // Use the version catalog BOM for consistent versioning.
    implementation(platform(libs.androidxComposeBom))

    // Core Android libraries
    implementation(libs.androidxCoreKtx)
    implementation(libs.androidxLifecycleRuntimeKtx)

    // Compose UI dependencies
    implementation(libs.activityCompose)
    implementation(libs.material3)
    implementation(libs.ui)
    implementation(libs.uiGraphics)
    implementation(libs.uiTooling)
    implementation(libs.uiToolingPreview)
    implementation(libs.androidxFoundation)

    // Google Cloud API dependencies (using newer versions)
    implementation(libs.googleCloudVision) {
        exclude(group = "com.google.protobuf", module = "protobuf-java")
        exclude(group = "com.google.api.grpc", module = "proto-google-common-protos")
    }
    implementation(libs.googleCloudTranslate) {
        exclude(group = "com.google.protobuf", module = "protobuf-java")
        exclude(group = "com.google.api.grpc", module = "proto-google-common-protos")
    }
    implementation(libs.googleCloudTexttospeech) {
        exclude(group = "com.google.protobuf", module = "protobuf-java")
        exclude(group = "com.google.api.grpc", module = "proto-google-common-protos")
    }
    
    // Firebase dependencies (versions managed by BOM - no version conflicts!)
    implementation(libs.firebaseAnalytics)
    implementation(libs.firebaseAuth)
    implementation(libs.firebaseFirestore)
    implementation(libs.firebaseStorage)
    implementation(libs.firebaseFunctions)

    // Testing dependencies
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidxJunit)
    androidTestImplementation(libs.androidxEspressoCore)
    debugImplementation(libs.uiTooling)
    debugImplementation(libs.androidxUiTestManifest)

    // Kotlin Serialization and Coroutines
    implementation(libs.kotlinxSerialization)
    implementation(libs.kotlinxCoroutines)
}
