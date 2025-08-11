package com.flightbooking.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Smoke Test Runner - for running only smoke tests
 */
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {
        "com.flightbooking.stepDefinitions",
        "com.flightbooking.hooks"
    },
    plugin = {
        "pretty",
        "html:test-output/cucumber-reports/smoke-report",
        "json:test-output/cucumber-reports/smoke-cucumber.json",
        "junit:test-output/cucumber-reports/smoke-cucumber.xml"
    },
    monochrome = true,
    tags = "@Smoke"
)
public class SmokeTestRunner extends AbstractTestNGCucumberTests {
    
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}