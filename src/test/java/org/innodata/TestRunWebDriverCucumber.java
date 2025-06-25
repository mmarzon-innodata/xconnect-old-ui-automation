package org.innodata;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

@CucumberOptions(
        features = {
                "src/test/resources/features/personal_info.feature",
                "src/test/resources/features/add_and_verify_language.feature",
                "src/test/resources/features/language.feature",
                "src/test/resources/features/work_preference.feature",
                "src/test/resources/features/workExperience.feature",
                "src/test/resources/features/skills_trainings.feature",
                "src/test/resources/features/education_info.feature",
                "src/test/resources/features/bankAccount_info.feature",
                "src/test/resources/features/documents.feature",
        },
        glue = "org.innodata.stepdefs",
        plugin = {
                "pretty",
                "html: reports/cucumber-html-report.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        }
)

public class TestRunWebDriverCucumber extends AbstractTestNGCucumberTests {
}