package com.hooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.config.PropertyReader;
import com.utils.ExtentManager;
import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import io.cucumber.java.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class Hooks {
    private static WebDriver driver;
    private static ExtentReports extent;
    private static ExtentTest scenarioTest;

    @BeforeAll
    public static void globalSetup() {
        extent = ExtentManager.getExtentReports();
        String browser = PropertyReader.getProperty("browser").toLowerCase();
        int implicitWait = Integer.parseInt(PropertyReader.getProperty("implicitWait"));

        switch (browser) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        LoggerUtils.info(Hooks.class, "Cucumber BDD Suite started — Launched " + browser);
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        scenarioTest = extent.createTest(scenario.getName());
        LoggerUtils.info(Hooks.class, "Starting Scenario: " + scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {
        try {
            String base64Img = SeleniumUtils.captureBase64Screenshot(driver);
            if (scenario.isFailed()) {
                scenarioTest.fail("Scenario Failed: " + scenario.getName(),
                        MediaEntityBuilder.createScreenCaptureFromBase64String(base64Img).build());
                LoggerUtils.warn(Hooks.class, "Scenario FAILED: " + scenario.getName());
            } else {
                scenarioTest.pass("Scenario Passed: " + scenario.getName(),
                        MediaEntityBuilder.createScreenCaptureFromBase64String(base64Img).build());
                LoggerUtils.info(Hooks.class, "Scenario PASSED: " + scenario.getName());
            }
        } catch (Exception e) {
            LoggerUtils.error(Hooks.class, "Failed to attach screenshot for: " + scenario.getName(), e);
        }
    }

    @AfterAll
    public static void globalTeardown() {
        if (driver != null) {
            driver.quit();
            LoggerUtils.info(Hooks.class, "Closed browser and quit WebDriver");
        }
        if (extent != null) {
            extent.flush();
            LoggerUtils.info(Hooks.class, "Flushed Cucumber ExtentReports");
        }
    }

    public static WebDriver getDriver() {
        return driver;
    }
}