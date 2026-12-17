# TutorialsNinja Automation Framework (`LiveAutomationSeleniumProject`)

Maintainable Selenium WebDriver with Java automation framework built for **Your Store** (`https://tutorialsninja.com`) following the approved `TNQA-1` Requirement Analysis & Test Plan.

## Prerequisites
* **Java JDK:** Version 17 or higher
* **Apache Maven:** Version 3.8+ (or IDE bundled Maven)
* **Browsers:** Google Chrome (primary), Firefox, or Edge installed locally
* **Git:** Installed and configured with GitHub access

## Tech Stack & Dependencies (`pom.xml`)
* **Selenium Java (`4.27.0`):** Core browser automation library with built-in **Selenium Manager** (automatically resolves and manages browser drivers without hard-coded executable paths).
* **TestNG (`7.10.2`):** Test runner, lifecycle annotations (`@BeforeMethod`, `@AfterMethod`), and assertions.
* **Maven Surefire Plugin (`3.5.2`):** Discovers and executes TestNG test classes during `mvn test`.

## Project Structure
```text
LiveAutomationSeleniumProject/
├── .gitignore
├── pom.xml
├── README.md
└── src/
    ├── main/java/
    │   ├── base/          # BasePage (reusable UI actions)
    │   ├── config/        # ConfigReader (reads config.properties & CLI system overrides)
    │   ├── driver/        # DriverFactory (ThreadLocal browser initialization & cleanup)
    │   ├── pages/         # Page Object classes (HomePage)
    │   └── utils/         # WaitUtils (explicit WebDriverWait wrappers)
    └── test/
        ├── java/
        │   ├── base/      # BaseTest (setup/teardown lifecycle)
        │   └── tests/     # TestNG test classes (HomePageSmokeTest)
        └── resources/     # config.properties
```

## Setup & Running the Smoke Test
1. **Clone the repository:**
   ```bash
   git clone https://github.com/Akashgzp/LiveAutomationSeleniumProject.git
   cd LiveAutomationSeleniumProject
   ```
2. **Run the smoke test on default browser (Chrome):**
   ```bash
   mvn -U clean test
   ```
3. **Run with a custom browser or headless mode via CLI:**
   ```bash
   mvn clean test -Dbrowser=edge
   mvn clean test -Dbrowser=chrome -Dheadless=true
   ```
