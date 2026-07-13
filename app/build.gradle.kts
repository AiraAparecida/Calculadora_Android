import org.gradle.internal.classpath.Instrumented.systemProperty

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("io.github.takahirom.roborazzi")
}

android {
    namespace = "com.example.calculadora"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.calculadora"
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

    testOptions {
        unitTests {
            isIncludeAndroidResources = true
            all {
                systemProperty("java.awt.headless", "true")
            }
        }
    }

}

roborazzi {
    outputDir.set(file("src/test/screenshots"))
}

dependencies {
        implementation(libs.androidx.core.ktx)
        implementation(libs.androidx.lifecycle.runtime.ktx)
        implementation(libs.androidx.activity.compose)

        implementation(platform(libs.androidx.compose.bom))
        implementation(libs.androidx.ui)
        implementation(libs.androidx.ui.graphics)
        implementation(libs.androidx.ui.tooling.preview)
        implementation(libs.androidx.material3)
        implementation(libs.androidx.ui.test.junit4.android)

        implementation(libs.androidx.compose.foundation.layout)
        implementation(libs.androidx.constraintlayout)

        testImplementation(libs.junit)
        testImplementation(kotlin("test"))
        testImplementation("org.robolectric:robolectric:4.13")

        testImplementation(libs.roborazzi)
        testImplementation(libs.roborazzi.compose)
        testImplementation(libs.roborazzi.rule)

        androidTestImplementation(platform(libs.androidx.compose.bom))
        androidTestImplementation("androidx.compose.ui:ui-test-junit4")

        debugImplementation(libs.androidx.ui.tooling)
        debugImplementation(libs.androidx.ui.test.manifest)
}