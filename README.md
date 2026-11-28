# ParaBank Cucumber BDD Test Automation Framework

A Behavior-Driven Development (BDD) end-to-end UI and REST API test automation framework built with **Java, Cucumber, Selenium WebDriver, TestNG, and Maven** using the **Page Object Model (POM)** design pattern. The suite automates 10 end-to-end banking workflows on [ParaBank](https://parabank.parasoft.com/parabank/index.htm) written in Gherkin syntax, featuring dual reporting (ExtentReports with embedded Base64 screenshots + Cucumber native HTML report) and Log4j2 execution logs.

---

## Tech Stack
* **Language:** Java (JDK 21 / 25 compatible)
* **BDD Framework:** Cucumber (`7.20.1` — `cucumber-java` & `cucumber-testng`)
* **UI Automation:** Selenium WebDriver (`4.35.0`)
* **Test Runner:** TestNG (`7.7.1`)
* **Build & Dependency Management:** Maven
* **Design Pattern:** Page Object Model (POM) with PageFactory
* **Driver Management:** WebDriverManager (`6.1.0`)
* **Reporting:** ExtentReports (`5.1.1`) & Cucumber HTML/JSON Reports
* **Logging:** Log4j2 (`2.20.0`)
* **API Validation:** Java `HttpClient` (`java.net.http`)

---

## Project Structure
```text
ParaBankCucumberBDD/
├── src/
│   ├── main/java/com/
│   │   ├── config/
│   │   │   └── PropertyReader.java          # Loads config & test data properties
│   │   ├── pages/
│   │   │   ├── ParaBankHomePage.java        # Login, logout & left-panel navigation
│   │   │   ├── RegisterPage.java            # Customer registration
│   │   │   ├── OpenAccountPage.java         # Open new Savings/Checking account
│   │   │   ├── AccountsOverviewPage.java    # Account balances & transaction ledger
│   │   │   ├── TransferFundsPage.java       # Inter-account fund transfers
│   │   │   ├── BillPayPage.java             # External bill payments
│   │   │   ├── FindTransactionsPage.java    # Filter transactions by amount/date
│   │   │   ├── RequestLoanPage.java         # Loan request (Approved/Denied)
│   │   │   └── UpdateProfilePage.java       # Contact info update & verification
│   │   └── utils/
│   │       ├── ExtentManager.java           # ExtentSparkReporter setup
│   │       ├── LoggerUtils.java             # Log4j2 logging wrapper
│   │       └── SeleniumUtils.java           # Explicit waits, selects & screenshots
│   └── test/
│       ├── java/com/
│       │   ├── hooks/
│       │   │   └── Hooks.java                 # Cucumber @BeforeAll/@AfterAll & scenario screenshots
│       │   ├── runners/
│       │   │   └── TestRunner.java            # Cucumber-TestNG runner (@CucumberOptions)
│       │   └── stepdefinitions/
│       │       └── ParaBankStepDefinitions.java # Gherkin step implementations
│       └── resources/
│           ├── features/
│           │   └── ParaBankE2E.feature        # 10 Gherkin BDD scenarios (@E2E)
│           ├── TestData/
│           │   ├── config.properties
│           │   └── ParaBankTestData.properties
│           └── log4j2.xml
├── testng.xml                                 # TestNG suite executing TestRunner
└── pom.xml                                    # Maven dependencies & compiler plugins