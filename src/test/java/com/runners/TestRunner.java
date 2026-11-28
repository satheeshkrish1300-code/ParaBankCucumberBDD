package com.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.stepdefinitions", "com.hooks"},
        tags = "@E2E",
        plugin = {
                "pretty",
                "html:reports/cucumber-native-report.html",
                "json:reports/cucumber.json"
        },
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}