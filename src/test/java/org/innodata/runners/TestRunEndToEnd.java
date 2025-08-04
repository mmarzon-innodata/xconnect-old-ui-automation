package org.innodata.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {
                "src/test/resources/features/admin/01_dashboard_display.feature",
                "src/test/resources/features/admin/02_project_creation.feature",
                "src/test/resources/features/admin/03_job_management.feature"
        },
        glue = "org.innodata.stepdefs",
        plugin = {
                "pretty",
                "html:reports/cucumber-html-report-admin.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        // Tag expression examples:
        // Use "and" to run scenarios that have both tags: "@admin and @jobm"
        // Use "or" to run scenarios that have either tag: "@admin or @jobm"
        // Use "not" to exclude a tag: "not @wip"
        // Combine as needed: "@admin and not @wip"
        tags = "@admin and freelancer"
)
public class TestRunEndToEnd extends AbstractTestNGCucumberTests {
}
