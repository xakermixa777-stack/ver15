plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "ru.krd.logistics"
    compileSdk = 34

    defaultConfig {
        applicationId = "ru.krd.logistics"
        minSdk = 24
        targetSdk = 34
        versionCode = 17
        versionName = "12.2"
    }

    // Подпись релиза: если в GitHub Secrets заданы KEYSTORE_* — используется ваш ключ,
    // иначе релиз подписывается стандартным debug-ключом (APK ставится на телефон сразу).
    val ksPath = System.getenv("KRD_KEYSTORE_PATH")
    signingConfigs {
        if (!ksPath.isNullOrBlank() && file(ksPath).exists()) {
            create("krdRelease") {
                storeFile = file(ksPath)
                storePassword = System.getenv("KRD_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("KRD_KEY_ALIAS")
                keyPassword = System.getenv("KRD_KEY_PASSWORD")
            }
        }
    }

    lint {
        abortOnError = false
        checkReleaseBuilds = false
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.findByName("krdRelease") ?: signingConfigs.getByName("debug")
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        debug {
            isDebuggable = true
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.activity:activity-ktx:1.9.2")
    implementation("androidx.webkit:webkit:1.11.0")
    implementation("com.google.android.material:material:1.12.0")
}
