plugins { id("com.android.application"); kotlin("android") }

val kp = rootProject.file("keystore.properties")
val hasKey = kp.exists()
val props = java.util.Properties().apply { if (hasKey) kp.inputStream().use { load(it) } }

android {
    namespace = "ai.venice.zeno"
    compileSdk = 35
    defaultConfig {
        applicationId = "ai.venice.zeno"
        minSdk = 29
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0-elea"
    }
    signingConfigs {
        if (hasKey) create("release") {
            storeFile = rootProject.file(props["storeFile"] as String)
            storePassword = props["storePassword"] as String
            keyAlias = props["keyAlias"] as String
            keyPassword = props["keyPassword"] as String
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            if (hasKey) signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-ktx:1.9.0")
    implementation("androidx.lifecycle:lifecycle-service:2.8.4")
    implementation("com.google.code.gson:gson:2.11.0")
}
