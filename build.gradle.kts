val gdxVersion: String by project

plugins {
    java
    application
}

repositories {
    jcenter()
    mavenLocal()
    mavenCentral()
    maven(url = "https://oss.sonatype.org/content/repositories/snapshots/")
}

buildscript {
    dependencies {
        classpath("com.badlogicgames.gdx:gdx-tools:1.9.8")
    }
}

dependencies {
    testImplementation("junit:junit:4.12")
    compile("com.badlogicgames.gdx:gdx-freetype:$gdxVersion")
    compile("com.badlogicgames.gdx:gdx-freetype-platform:$gdxVersion:natives-desktop")
    compile("io.github.classgraph:classgraph:4.8.16")
    compile("org.jooq:jool-java-8:0.9.14")
    compile("com.badlogicgames.gdx:gdx:$gdxVersion")
    compile("com.badlogicgames.gdx:gdx-backend-lwjgl3:$gdxVersion")
    compile("com.badlogicgames.gdx:gdx-platform:$gdxVersion:natives-desktop")
}

application {
    mainClassName = "todo.App"
}

sourceSets {
    main {
        resources {
            srcDirs(rootProject.file("assets").absolutePath)
        }
    }
}

tasks.jar {
    archiveName = "todo.jar"
    from(configurations["compile"].map { zipTree(it) })
    manifest {
        attributes["Main-Class"] = application.mainClassName
    }
}
