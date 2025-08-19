package org.innodata.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {
//                "src/test/resources/features/1_profile_preview.feature",
//                "src/test/resources/features/02_box_profile.feature",
//                "src/test/resources/features/03_personal_info.feature",
//                "src/test/resources/features/04_add_and_verify_language.feature",
//                "src/test/resources/features/05_language.feature",
//                "src/test/resources/features/06_work_preference.feature",
//                "src/test/resources/features/07_workExperience.feature",
//                "src/test/resources/features/08_skills_trainings.feature",
//                "src/test/resources/features/09_education_info.feature",
//                "src/test/resources/features/10_bankAccount_info.feature",
//                "src/test/resources/features/11_documents.feature",
        },
        glue = "org.innodata.stepdefs",
        plugin = {
                "pretty",
                "html: reports/cucumber-html-report.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        // Tag expression examples:
        // Use "and" to run scenarios that have both tags: "@admin and @jobm"
        // Use "or" to run scenarios that have either tag: "@admin or @jobm"
        // Use "not" to exclude a tag: "not @wip"
        // Combine as needed: "@admin and not @wip"
        tags = "@freelancer and (@apply_job or @save_job)"

)

public class TestRunFreelancerSide extends AbstractTestNGCucumberTests {

}