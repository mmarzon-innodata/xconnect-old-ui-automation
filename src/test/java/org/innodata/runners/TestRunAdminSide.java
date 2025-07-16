package org.innodata.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {
                "src/test/resources/features/admin/"
        },
        glue = "org.innodata.stepdefs",
        plugin = {
                "pretty",
                "html:reports/cucumber-html-report-admin.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        tags = "@admin"
)
public class TestRunAdminSide extends AbstractTestNGCucumberTests {
}