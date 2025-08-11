package com.flightbooking.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * TestNG Cucumber Test Runner
 */
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {
        "com.flightbooking.stepDefinitions",
        "com.flightbooking.hooks"
    },
    plugin = {
        "pretty",
        "html:test-output/cucumber-reports/html-report",
        "json:test-output/cucumber-reports/cucumber.json",
        "junit:test-output/cucumber-reports/cucumber.xml",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    },
    monochrome = true,
    dryRun = false,
    tags = "@Smoke or @Regression"
)
public class TestRunner extends AbstractTestNGCucumberTests {
    
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}