// Núcleo de streaming Moonlight/Artemis (GPL-3.0). A biblioteca nativa libmoonlight-core.so vem pronta do APK v0.5.
plugins {
    id("com.android.library")
}

android {
    namespace = "com.limelight"
    compileSdk = 35

    defaultConfig { minSdk = 26 }
    buildFeatures { buildConfig = true }
    compileOptions {
        encoding = "UTF-8"
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    packaging { resources { pickFirsts.add("META-INF/versions/9/OSGI-INF/MANIFEST.MF") } }
}

dependencies {
    implementation("org.bouncycastle:bcprov-jdk18on:1.81")
    implementation("org.bouncycastle:bcpkix-jdk18on:1.81")
    implementation("org.jcodec:jcodec:0.2.5")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.google.code.gson:gson:2.13.1")
    implementation("androidx.annotation:annotation:1.9.1")
    implementation("com.google.ai.edge.litert:litert:1.4.0")
    implementation("com.google.ai.edge.litert:litert-gpu:1.4.0")
    implementation("org.opencv:opencv:4.12.0")
    implementation("androidx.preference:preference:1.2.1")
}

tasks.register("printClasspath") {
    doLast {
        configurations.getByName("debugCompileClasspath").incoming.artifactView {
            attributes { attribute(Attribute.of("artifactType", String::class.java), "android-classes-jar") }
        }.files.forEach { println("CP " + it) }
    }
}
