plugins {
    id("java")
}

group = "edu.calpoly.csc.users"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
//    flatDir dirs: "${rootDir}/lib"
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
//    compile name: 'forms_rt', version: '13.1.1'
}

tasks.test {
    useJUnitPlatform()
}