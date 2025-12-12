/*
Importa la enum JvmTarget para poder escribir JvmTarget.JVM_17 al
 configurar el compilador de Kotlin.
 */
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

/*
Activa el plugin de Kotlin para JVM (usa Kotlin 2.2.0) y el plugin application, que permite
ejecutar el proyecto como una app con main (añade la tarea run)
 */
plugins {
    kotlin("jvm") version "2.2.0"
    application
}

//Identificador lógico del grupo del proyecto
group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    /*
    Añade un repositorio extra alojado en JetBrains Space,
    donde están algunas librerías como las de Compose y Doodle.
     */
    maven {
        url = uri("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    }
}

/*
Configura el compilador de Kotlin para generar bytecode compatible con Java 17. Así Kotlin y Java
(si hubiera) usan la misma versión de JVM y se evita el error de incompatibilidad de targets.
 */
kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

// ---- AQUÍ van las dependencias del proyecto ----
val doodleVersion = "0.11.5"

dependencies {
    testImplementation(kotlin("test"))

    /*
    Según el sistema operativo y arquitectura (Windows, Linux, macOS, x64/arm64)
    elige la dependencia de Doodle apropiada para tu plataforma.
    Así solo se descarga el artefacto correcto y no todos
     */
    when (osTarget()) {
        "macos-x64"     -> implementation("io.nacular.doodle:desktop-jvm-macos-x64:$doodleVersion")
        "macos-arm64"   -> implementation("io.nacular.doodle:desktop-jvm-macos-arm64:$doodleVersion")
        "linux-x64"     -> implementation("io.nacular.doodle:desktop-jvm-linux-x64:$doodleVersion")
        "linux-arm64"   -> implementation("io.nacular.doodle:desktop-jvm-linux-arm64:$doodleVersion")
        "windows-x64"   -> implementation("io.nacular.doodle:desktop-jvm-windows-x64:$doodleVersion")
        "windows-arm64" -> implementation("io.nacular.doodle:desktop-jvm-windows-arm64:$doodleVersion")
    }

    // Opcionales:
    implementation("io.nacular.doodle:controls:$doodleVersion")
    implementation("io.nacular.doodle:animation:$doodleVersion")
    implementation("io.nacular.doodle:themes:$doodleVersion")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.0")
}

// ---- Función auxiliar y test ----
fun osTarget(): String {
    val osName = System.getProperty("os.name")
    val targetOs = when {
        osName == "Mac OS X"       -> "macos"
        osName.startsWith("Win")   -> "windows"
        osName.startsWith("Linux") -> "linux"
        else                       -> error("Unsupported OS: $osName")
    }

    val targetArch = when (val osArch = System.getProperty("os.arch")) {
        "x86_64", "amd64" -> "x64"
        "aarch64"         -> "arm64"
        else              -> error("Unsupported arch: $osArch")
    }

    return "$targetOs-$targetArch"
}

tasks.test {
    useJUnitPlatform()
}

application {
    mainClass.set("MainKt")
}
