# Selenium TestNG Automation Framework

A robust Page Object Model (POM) test automation framework built with **Java**, **Selenium WebDriver**, **TestNG**, and **Extent Reports**, targeting the [OrangeHRM Demo](https://opensource-demo.orangehrmlive.com) application.

---

## Features

- **Page Object Model** — clean separation between test logic and UI interactions
- **TestNG** — test organization, grouping, parallel execution support, and `@DataProvider` for multi-input runs
- **Extent Reports** — rich HTML reports with pass/fail status, screenshots on failure, and test duration logs
- **WebDriverManager** — zero-config browser driver management
- **Externalized config** — all environment settings in `config.properties`
- **Maven** — standard build lifecycle; reports exported as build artifacts

---

## Tech Stack

| Tool | Version |
|---|---|
| Java | 11+ |
| Selenium WebDriver | 4.18.1 |
| TestNG | 7.9.0 |
| Extent Reports | 5.1.1 |
| WebDriverManager | 5.7.0 |
| Maven | 3.8+ |

---

## Project Structure

```
selenium-testng-framework/
├── src/test/java/com/automation/
│   ├── base/
│   │   └── BaseTest.java           # WebDriver init/teardown (ThreadLocal)
│   ├── pages/                      # Page Object Model classes
│   │   ├── BasePage.java           # Common wait/action helpers
│   │   ├── LoginPage.java
│   │   ├── DashboardPage.java
│   │   ├── PimPage.java
│   │   ├── AdminPage.java
│   │   ├── LeavePage.java
│   │   └── RecruitmentPage.java
│   ├── tests/                      # TestNG test classes
│   │   ├── LoginTest.java          # 12 tests — login flows & validation
│   │   ├── FormValidationTest.java # 10 tests — form inputs & PIM
│   │   └── NavigationTest.java     # 12 tests — sidebar/module navigation
│   ├── listeners/
│   │   └── TestListener.java       # ITestListener → Extent Reports integration
│   └── utils/
│       ├── ConfigReader.java       # Reads config.properties
│       ├── ExtentReportManager.java# Singleton report manager
│       └── ScreenshotUtil.java     # Screenshot capture on failure
├── src/test/resources/
│   └── config.properties           # Externalized test config
├── reports/                        # Generated HTML reports (git-ignored)
├── screenshots/                    # Failure screenshots (git-ignored)
├── testng.xml                      # TestNG suite definition
└── pom.xml
```

---

## Test Coverage (30+ test cases)

### LoginTest (12 tests)
- Valid admin login navigates to dashboard
- Login page title and URL validation
- Browser page title assertion
- Invalid credentials with `@DataProvider` (6 combinations: wrong password, wrong user, case sensitivity, leading spaces)
- Empty field validation with `@DataProvider` (3 combinations)
- Logged-in username displayed in header
- Successful login redirects away from login URL

### FormValidationTest (10 tests)
- PIM page loads correctly
- Add Employee empty form submit shows validation errors
- Add Employee accepts valid name inputs (`@DataProvider` — 4 name combinations)
- Employee list table is not empty
- PIM page header text validation
- Add Employee button navigates to correct URL

### NavigationTest (12 tests)
- Dashboard widgets visible after login
- Main sidebar menu visible
- Sidebar menu item count (≥ 8)
- All 8 sidebar items navigate to correct URL (`@DataProvider`)
- Admin module loads with header
- Leave module loads with tabs
- Recruitment module loads
- Logout redirects to login page
- Back navigation after logout requires re-login

---

## Setup & Run

### Prerequisites
- Java 11+
- Maven 3.8+
- Chrome browser installed

### Clone & Run

```bash
git clone https://github.com/YOUR_USERNAME/selenium-testng-framework.git
cd selenium-testng-framework
mvn test
```

### Run a specific test class

```bash
mvn test -Dtest=LoginTest
mvn test -Dtest=NavigationTest
```

### Headless mode

Edit `src/test/resources/config.properties`:
```properties
headless=true
```

---

## Reports

After each run, an HTML report is generated in the `reports/` directory:

```
reports/ExtentReport_yyyyMMdd_HHmmss.html
```

Open in any browser. Features:
- Pass / Fail / Skip status per test
- Test duration logs
- Screenshots attached automatically on failure
- System info (OS, browser, base URL, Java version)

---

## Configuration

All settings are externalized in `src/test/resources/config.properties`:

```properties
base.url=https://opensource-demo.orangehrmlive.com
admin.username=Admin
admin.password=admin123

browser=chrome
headless=false
implicit.wait=10
explicit.wait=15
page.load.timeout=30
```
