# Cómo ejecutar proyectos con JUnit

Este documento explica el paso a paso para ejecutar pruebas con JUnit en tres entornos diferentes:

---

## ✅ 1. Proyecto Java SIN Maven (manual)

### Requisitos:
- JDK instalado (versión 11 o superior)
- Descargar el archivo `junit-platform-console-standalone-1.10.0.jar` desde:
  https://search.maven.org/artifact/org.junit.platform/junit-platform-console-standalone

### Pasos:
1. Colocá el `.jar` en la carpeta `lib/`.
2. Compilá el proyecto:
   ```bash
   javac -cp "lib/junit-platform-console-standalone-1.10.0.jar" -d bin src/Calculadora.java test/CalculadoraTest.java

Ejecutá las pruebas:

java -jar lib/junit-platform-console-standalone-1.10.0.jar --classpath bin --scan-classpath
