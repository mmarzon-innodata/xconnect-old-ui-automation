package org.innodata.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {
                "src/test/resources/features/01_dashboard_display.feature",
                "src/test/resources/features/12_user_management.feature",
                "src/test/resources/features/13_project_creation.feature",
                "src/test/resources/features/14_job_management.feature",
                "src/test/resources/features/15_find_work.feature",
                "src/test/resources/features/16_resource_pool.feature",
                "src/test/resources/features/17_contract_management.feature",
                "src/test/resources/features/18_contract_management.feature",
                "src/test/resources/features/19_task_management.feature",
                "src/test/resources/features/20_deliver_work.feature"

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
        tags = "@smoke"
)
public class TestRunSmokeTests extends AbstractTestNGCucumberTests {
}
