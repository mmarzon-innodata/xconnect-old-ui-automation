package org.innodata.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {
                "src/test/resources/features/15_find_work.feature",
                "src/test/resources/features/20_deliver_work.feature"
        },
        glue = "org.innodata.stepdefs",
        plugin = {
                "pretty",
                "html:reports/cucumber-html-report-mixed.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        tags = "@admin and @set_user_as_inactive"
)
public class TestRunMixedContext extends AbstractTestNGCucumberTests {
}