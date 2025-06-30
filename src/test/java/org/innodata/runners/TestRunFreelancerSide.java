package org.innodata.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {
//                "src/test/resources/features/freelancer/box_profile.feature",
//                "src/test/resources/features/freelancer/personal_info.feature",
//                "src/test/resources/features/freelancer/add_and_verify_language.feature",
//                "src/test/resources/features/freelancer/language.feature",
//                "src/test/resources/features/freelancer/work_preference.feature",
//                "src/test/resources/features/freelancer/workExperience.feature",
//                "src/test/resources/features/freelancer/skills_trainings.feature",
//                "src/test/resources/features/freelancer/education_info.feature",
//                "src/test/resources/features/freelancer/bankAccount_info.feature",
//                "src/test/resources/features/freelancer/documents.feature",
                "src/test/resources/features/freelancer/profile_preview.feature",
        },
        glue = "org.innodata.stepdefs",
        plugin = {
                "pretty",
                "html: reports/cucumber-html-report.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        }
)

public class TestRunFreelancerSide extends AbstractTestNGCucumberTests {
}