plugins {
    id("java")
}

group = "br.com.brasileirao"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")

    // ✅ Lombok (gera getters, setters, construtores, etc.)
    compileOnly("org.projectlombok:lombok:1.18.34")
    annotationProcessor("org.projectlombok:lombok:1.18.34")

    // ✅ Jackson (serialização e desserialização JSON)
    implementation("com.fasterxml.jackson.core:jackson-databind:2.18.1")
    implementation("com.fasterxml.jackson.core:jackson-annotations:2.18.1")
    implementation("com.fasterxml.jackson.core:jackson-core:2.18.1")

    // ✅ Suporte para Java 8+ tipos de data (OffsetDateTime, LocalDate, etc.)
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.18.1")

}

tasks.test {
    useJUnitPlatform()
}