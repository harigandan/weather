// Add the import statement at the top of the file
import java.util.Properties
import java.io.FileInputStream // <-- Add this line

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    // Use the kapt plugin by id (works reliably with the Gradle Kotlin DSL)
    id("org.jetbrains.kotlin.kapt")
    id("org.jetbrains.kotlin.plugin.compose")

}

// read API key from root/local.properties (do NOT commit local.properties)
val openWeatherApiKey: String = run {
    val propsFile = rootProject.file("local.properties")
    if (propsFile.exists()) {
        // Correctly reference Properties after importing it
        val props = Properties()
        // Use an explicit FileInputStream with try/finally to avoid build-script extension resolution issues
        val fis = FileInputStream(propsFile)
        try {
            props.load(fis)
        } finally {
            fis.close()
        }
        props.getProperty("OPENWEATHER_API_KEY") ?: ""
    } else {
        ""
    }
}

android {
    namespace = "com.example.weather"
    // Correctly assign compileSdk as an integer
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.weather"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        // inject API key into BuildConfig (accessible as BuildConfig.OPENWEATHER_API_KEY)
        buildConfigField("String", "OPENWEATHER_API_KEY", "\"$openWeatherApiKey\"")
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
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }

// build.gradle.kts

// ... other code
    buildFeatures {
        buildConfig = true
    }

    kotlinOptions {jvmTarget = "11"
        // ADD THE FOLLOWING BLOCK
        freeCompilerArgs += listOf(
            "-P",
            "plugin:androidx.compose.compiler.plugins.kotlin:reportsDestination=" +
                    project.buildDir.absolutePath + "/compose_compiler"
        )
    }

// ... other code

}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    // Networking & JSON
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-moshi:2.9.0")
    implementation("com.squareup.moshi:moshi:1.15.0")
    kapt("com.squareup.moshi:moshi-kotlin-codegen:1.15.0")
    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    // Coil for Compose
    implementation("io.coil-kt:coil-compose:2.4.0")
    // ViewModel
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.6.2")
    // OkHttp logging (optional but useful)
    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")
}
