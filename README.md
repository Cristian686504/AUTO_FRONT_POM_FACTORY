# AUTO_FRONT_POM_FACTORY

Automatización Frontend con patrón **POM (Page Object Model) + Page Factory** usando **Serenity BDD** con Selenium WebDriver.

Repositorios a los que se le aplica el test: https://github.com/orgs/equipo-6-uruguay/repositories?q=repo%3A+infra+OR+repo%3A+frontend+OR+repo%3A+backend-users-service+OR+repo%3A+backend-notification-service+OR+repo%3A+backend-assignment-service+OR+repo%3A+backend-ticket-service

## Tecnologías

| Herramienta              | Versión  |
|--------------------------|----------|
| Java                     | 17+      |
| Gradle                   | 8.10.2   |
| Serenity BDD             | 5.3.2    |
| Serenity Cucumber        | 5.3.2    |
| Cucumber JUnit Platform  | 7.34.2   |
| JUnit Platform Suite     | 6.0.3    |
| JUnit Jupiter Engine     | 6.0.3    |
| AssertJ Core             | 3.23.1   |

> Serenity BDD gestiona automáticamente Selenium WebDriver, WebDriverManager, Cucumber y la generación de reportes enriquecidos.

## Estructura del Proyecto

```
src/test/
├── java/com/ticketsystem/
│   ├── hooks/                → WebDriverHooks (logging Before/After)
│   ├── pages/                → Page Objects extendiendo Serenity PageObject
│   │   ├── LoginPage.java
│   │   ├── CreateTicketPage.java
│   │   └── TicketListPage.java
│   ├── runners/              → TestRunner (CucumberWithSerenity + JUnit)
│   ├── stepdefinitions/      → Step Definitions (Gherkin → Java)
│   └── util/                 → ConfigReader (config.properties)
└── resources/
    ├── features/             → Archivos .feature (Gherkin en español)
    │   └── crear_ticket.feature
    ├── serenity.conf          → Configuración Serenity (driver, URL, screenshots)
    └── config.properties     → Configuración adicional
```

## Características de Serenity BDD

- **Gestión automática del WebDriver**: Serenity crea y cierra el navegador automáticamente según `serenity.conf`.
- **Screenshots automáticos**: Captura de pantalla en cada acción y en fallos, sin código adicional.
- **Reportes enriquecidos**: Reportes HTML detallados con evidencia visual en `target/site/serenity/`.
- **PageObject base**: Las pages extienden `PageObject` de Serenity y usan `WebElementFacade` con waits integrados.
- **Base URL centralizada**: Configurada en `serenity.conf`, las pages usan `@DefaultUrl` y `open()`.

## Flujo E2E Cubierto

1. El usuario navega a la página de login
2. Inicia sesión con email y contraseña
3. Es redirigido a la lista de tickets
4. Navega al formulario de creación de ticket
5. Completa título y descripción
6. Envía el formulario
7. El sistema guarda el ticket y redirige a la lista
8. El ticket aparece visible en la lista

## Ejecución

```bash
# Compilar
./gradlew.bat compileTestJava

# Ejecutar todos los tests y generar reportes Serenity
./gradlew.bat clean test

# Ejecutar solo el happy path
./gradlew.bat clean test -Dcucumber.filter.tags="@happy_path"

# Ejecutar todos los escenarios E2E
./gradlew.bat clean test -Dcucumber.filter.tags="@e2e"

# Generar reportes Serenity manualmente (se ejecuta automáticamente tras test)
./gradlew.bat aggregate
```

Los reportes Serenity se generan en `target/site/serenity/index.html`.

> Los reportes incluyen screenshots automáticos por cada acción y evidencia visual de fallos.

## Configuración

Editar `src/test/resources/serenity.conf`:

```hocon
serenity {
    project.name = "Ticket System - POM Factory Tests"
    take.screenshots = FOR_EACH_ACTION
}

webdriver {
    driver = firefox
    autodownload = true
    timeouts {
        implicitlywait = 10000
        fluentwait = 15000
    }
}

headless.mode = true

environments {
    default {
        webdriver.base.url = "http://localhost:3000"
    }
}
```

> Para ejecutar en modo con interfaz gráfica, establecer `headless.mode = false`.