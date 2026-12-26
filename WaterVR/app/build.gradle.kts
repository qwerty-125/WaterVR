import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// Assinatura definitiva: fica fora do projeto. Sem ela, o APK de release sai sem assinatura.
val signingFile = rootProject.file("../assinatura-NAO-PUBLICAR/assinatura.properties")
val signing = Properties().apply { if (signingFile.exists()) signingFile.inputStream().use { load(it) } }

android {
    // O namespace continua o do código recuperado; só o applicationId é próprio, para instalar ao lado do StormVR.
    namespace = "com.stormvr.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.watervr.app"
        minSdk = 26
        targetSdk = 34
        versionCode = 40
        versionName = "1.0.0-beta4"
        ndk { abiFilters += listOf("arm64-v8a", "armeabi-v7a") }
        buildConfigField("String", "FLAVOR", "\"arcore\"")
        buildConfigField("boolean", "SABER_ONLY", "false")
    }
    signingConfigs {
        if (signingFile.exists()) create("release") {
            storeFile = signingFile.resolveSibling(signing.getProperty("arquivo"))
            storePassword = signing.getProperty("senha")
            keyAlias = signing.getProperty("apelido")
            keyPassword = signing.getProperty("senha")
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.findByName("release")
        }
    }
    compileOptions {
        encoding = "UTF-8"
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    buildFeatures { buildConfig = true }
    packaging {
        resources { pickFirsts.add("META-INF/versions/9/OSGI-INF/MANIFEST.MF") }
        jniLibs { pickFirsts.add("**/libc++_shared.so") }
    }
}

dependencies {
    // O S Pen Remote SDK é proprietário da Samsung e não entra no APK distribuído.
    // Uso pessoal: ponha os .jar em app/libs e compile com -Pwatervr.spen=true.
    if (providers.gradleProperty("watervr.spen").orNull == "true") {
        implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar"))))
    }
    implementation(project(":moonlightcore"))
    implementation("com.google.ar:core:1.44.0")
    implementation("com.google.mediapipe:tasks-vision:0.10.14")
    implementation("dev.rikka.shizuku:api:13.1.5")
    implementation("dev.rikka.shizuku:provider:13.1.5")
}

// Classpath real, usado pelos scripts de verificação.
tasks.register("printClasspath") {
    dependsOn(":moonlightcore:processDebugManifest")
    doLast {
        val c = configurations.getByName("debugCompileClasspath").incoming.artifactView {
            attributes { attribute(Attribute.of("artifactType", String::class.java), "android-classes-jar") }
            componentFilter { it !is ProjectComponentIdentifier }
        }
        c.files.forEach { println("CP " + it) }
    }
}
