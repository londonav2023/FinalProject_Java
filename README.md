# Full Stack Test Automation Framework (Java)

This is a test automation framework written in Java. One codebase tests web, mobile, API, desktop, Electron and database layers.
It uses a layered design (Page Objects → Extensions → Workflows → Tests). Settings are read from an external configuration file. Test results go to Allure reports, and UI tests are recorded on video.

---

## Technologies & Tools

| Area | Tool |
|------|------|
| Language | **Java** (JDK 11) |
| Build & dependency management | **Maven** – downloads and installs everything the automation needs |
| Test runner & assertions | **TestNG** (hard and soft asserts) |
| Web application testing | **Selenium WebDriver** (+ WebDriverManager) |
| Visual testing (e.g. Google Maps–style canvases) | **Sikuli** (image recognition) |
| Mobile application testing | **Appium Studio** (Appium Java client, Android) |
| API testing | **RestAssured** |
| Desktop application testing | **WinAppDriver** (Windows Calculator) |
| Electron application testing | Selenium + Electron ChromeDriver |
| Database testing (MySQL) | **JDBC** – Java Database Connector |
| Video recording | **Monte Screen Recorder** – UI tests are recorded; videos of failed tests are kept |
| Reporting | **Allure Reports** (screenshots attached on failure) |
| CI/CD | **Jenkins** |

---

## Project Structure

```
FinalProject_Java
├── Configuration/
│   └── DataConfig.xml          # External configuration (URLs, browser, timeouts, devices, DB, ...)
├── DDTFiles/
│   └── users.csv               # Data-Driven Testing input
├── Drivers/                    # Local drivers (chromedriver, electron driver)
├── ImageRepository/            # Images used by Sikuli for visual testing
├── src/main/java/
│   ├── extensions/             # Low-level wrappers: UIActions, MobileActions, ApiActions, DBActions, Verifications
│   ├── pageObjects/            # Page Object Model per application (grafana, sauceDemo, myFitnessPal, mortgage, ...)
│   ├── utilities/              # Base, CommonOps, Listeners, ManagePages, ManageDB, ManageDDT, MonteScreenRecorder
│   └── workflows/              # Business flows: WebFlows, MobileFlows, ApiFlows, DesktopFlows, ElectronFlows
├── src/test/java/sanity/       # Test classes
├── TestNGWeb.xml               # Web + DB suite
├── TestNGMobile.xml            # Mobile suite
├── TestNGAPI.xml               # API suite
├── TestNGDesktop.xml           # Desktop suite
├── TestNGElectron.xml          # Electron suite
└── pom.xml                     # Maven dependencies & profiles
```

### Applications under test

| Platform | Test class | Application |
|----------|-----------|-------------|
| Web | `MyFitnessPalWeb`, `GrafanaWeb` | MyFitnessPal, Grafana |
| Web + DB | `SauceDemoWebDB`, `GrafanaWebDB` | SauceDemo, Grafana (credentials pulled from MySQL) |
| Mobile | `MetricConversionsMobile`, `MortgageMobile` | Metric Conversions, UK Mortgage Calculator (Android) |
| API | `ReqresAPI`, `GrafanaAPI` | reqres.in, Grafana REST API |
| Desktop | `CalculatorDesktop` | Windows Calculator |
| Electron | `TodoListElectron` | Todolist desktop app |

---

## Prerequisites

Install these tools first. Each platform also has its own requirements, listed below.

1. **Java JDK 11+** – set `JAVA_HOME` and add `%JAVA_HOME%\bin` to `PATH`.
2. **Maven 3.6+** – add it to `PATH` and check with `mvn -v`.
3. **IDE** (optional): IntelliJ IDEA is recommended. Open the folder as a Maven project.
4. **Allure command line** – needed to view the reports (`allure --version`).
5. **Git** – to clone the repository.

### Per-platform requirements

| Platform | Requirement |
|----------|-------------|
| Web | Google Chrome, or another browser set in `BrowserName`. WebDriverManager downloads the matching driver automatically. |
| Visual (Sikuli) | Reference images in `ImageRepository/`. Update the `ImageRepo` path in `DataConfig.xml`. |
| Mobile | **Appium Studio** running in the background, an Android device connected over USB with USB debugging on, and the target app installed. Set `UDID`, `AppPackage` and `AppActivity`. |
| API | Network access to the API in `urlAPI` (default `https://reqres.in/`). Grafana API tests need Grafana on `localhost:3001`. |
| Desktop | Windows 10/11 with **Developer Mode** turned on and **WinAppDriver** installed and running (`WinAppDriver.exe`, default `http://127.0.0.1:4723`). |
| Electron | The Todolist Electron app installed. Set `ElectronAppPath` and `ElectronDriverPath`. |
| Database | A reachable **MySQL** server. Set `DBURL`, `DBUserName` and `DBPassword`. |

---

## Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/londonav2023/FinalProject_Java.git
   ```
   ```bash
   cd FinalProject_Java
   ```

2. **Install dependencies.** Maven downloads every library listed in `pom.xml`: TestNG, Selenium, Sikuli, Appium, RestAssured, MySQL connector, Allure, Monte Screen Recorder and others.
   ```bash
   mvn clean install -DskipTests
   ```

3. **Configure the environment.** Edit `Configuration/DataConfig.xml` to match your machine:
   - `Timeout`, `BrowserName`, `ImageRepo`
   - Mobile: `UDID`, `AppPackage`, `AppActivity`, `AppiumServer`
   - API: `urlAPI`
   - Electron: `ElectronDriverPath`, `ElectronAppPath`
   - Desktop: `CalculatorApp`, `AppiumServerDesktop`
   - Database: `DBURL`, `DBUserName`, `DBPassword`

4. **Start the external services** the platform needs: Appium Studio, WinAppDriver, MySQL, or a local Grafana.

---

## Running the Tests

Each platform has its own Maven profile, which runs the matching TestNG suite file:

| Platform | Command | Suite |
|----------|---------|-------|
| Web (+ DB) | `mvn clean test -Pweb` | `TestNGWeb.xml` |
| Mobile | `mvn clean test -Pmobile` | `TestNGMobile.xml` |
| API | `mvn clean test -Papi` | `TestNGAPI.xml` |
| Desktop | `mvn clean test -Pdesktop` | `TestNGDesktop.xml` |
| Electron | `mvn clean test -Pelectron` | `TestNGElectron.xml` |

For example:
```bash
mvn clean test -Pweb
```

You can also run a suite from the IDE: right-click the `TestNG*.xml` file and choose **Run**.

---

## Reports & Recordings

- **Allure Reports.** Results are written to `allure-results/`. Generate the report and open it with:
  ```bash
  allure serve allure-results
  ```
  When a test fails, a screenshot is attached to the report.
- **Screen recordings.** Every UI test (all platforms except API) is recorded with Monte Screen Recorder. The video of a passing test is deleted. The video of a failing test is kept at `test-recordings/<testName>.avi`.

---

## CI/CD – Jenkins

The tests can run from **Jenkins** with every build:

1. Install the **Maven Integration**, **Git** and **Allure Jenkins** plugins.
2. Under *Global Tool Configuration*, set up JDK, Maven and the Allure command line.
3. Create a job (Freestyle or Maven) that points to this repository.
4. Add a build step that runs the profile you need, for example `clean test -Pweb`.
5. Add the post-build action **Allure Report** with the results path `allure-results`.
6. Optionally, add a schedule (cron) or a SCM-polling / webhook trigger.

> UI, mobile and desktop suites need a Jenkins agent with a display and access to the devices and services above. For Desktop and Electron, that agent must be a Windows machine.

---

## Framework Highlights

- **Page Object Model.** Locators are kept separate from test logic.
- **Layered design.** Tests call Workflows, Workflows call Extensions, and Extensions call the drivers.
- **External configuration.** No hard-coded environment data; settings are read from `DataConfig.xml`.
- **Data-Driven Testing.** Test data is read from CSV through `ManageDDT`.
- **TestNG Listeners.** They log each test result, attach a screenshot to Allure when a test fails, and keep only the videos of failed tests.
- **Allure `@Step` / `@Description` annotations.** They make the reports easier to read.
- **Soft and hard assertions.** Both are available through `Verifications`.
