import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("multiplatform") version "2.5.0"
    `maven-publish`
}

group = "com.github.Mehraddev"
version = "0.1.0"

kotlin {
    jvm("desktop") {
        compilerOptions.jvmTarget.set(JvmTarget.JVM_17)
    }
    iosArm64()
    iosSimulatorArm64()
    iosX64()
    wasmJs {
        browser()
    }

    applyDefaultHierarchyTemplate {
        common {
            group("jvmShared") {
                withJvm()
            }
        }
    }

    sourceSets {
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}
