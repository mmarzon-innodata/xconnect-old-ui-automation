package org.innodata.stepdefs.admin;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.util.Map;

public class AdminSetupSteps {

    public AdminSetupSteps() {

    }

    @Then("setting-up the project for the admin user '(.+)' through the project creation$")
    public void settingUpTheProjectForTheAdminUserThroughTheProjectCreation(String adminUser, DataTable dataTable) {
        Map<String, String> projectData = dataTable.asMaps().getFirst();

        String projectCode = projectData.get("projectCode");
        String projectName = projectData.get("projectName");
        String projectDescription = projectData.get("projectDescription");
        String projectManager = projectData.get("projectManager");
        String projectClientName = projectData.get("clientName");
        String projectDeliveryUnit = projectData.get("deliveryUnit");
        String projectBUHead = projectData.get("buHead");
        String projectContractApprover = projectData.get("contractApprover");
    }

    @And("setting-up the user access for the admin user '(.+)' through the user management$")
    public void settingUpTheUserAccessForTheAdminUserThroughTheUserManagement(String adminUser, DataTable dataTable) {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String userFirstName = userData.get("firstName");
        String userLastName = userData.get("lastName");
        String userEmail = userData.get("email");
        String userProjectCode = userData.get("projectCode");
        String userProjectName = userData.get("projectName");
    }

    @Then("setting-up the job post for the admin user '<adminUser>' through the job management")
    public void settingUpTheJobPostForTheAdminUserThroughTheJobManagement(String adminUser, DataTable dataTable) {
        Map<String, String> jobData = dataTable.asMaps().getFirst();

        String jobName = jobData.get("jobName");
        String jobProjectCode = jobData.get("projectCode");
        String jobType = jobData.get("jobType");
        String jobDescription = jobData.get("jobDescription");
        String jobOverview = jobData.get("jobOverview");
        String jobRequiredNoHeads = jobData.get("requiredNoHeads");
        String jobDueDate = jobData.get("dueData");
        String jobPaymentModel = jobData.get("paymentModel");
        String jobRateInUSD = jobData.get("rateInUSD");
        String jobWeeklyLimit = jobData.get("weeklyLimit");
        String jobProjectDuration = jobData.get("projectDuration");
        String jobExperienceLevel = jobData.get("experienceLevel");
        String jobWorkSchedule = jobData.get("workSchedule");
        String jobEducationAttainedLevel = jobData.get("educationAttainedLevel");
        String jobEducationCourseTaken = jobData.get("educationCourseTaken");
        String jobSkillProficiency = jobData.get("skillProficiency");
        String jobSkillName = jobData.get("skillName");
        String jobLocation = jobData.get("location");
        String jobLanguageName = jobData.get("languageName");
        String jobLanguageProficiency = jobData.get("languageProficiency");
        String jobAssessmentName = jobData.get("assessmentName");
        String jobToolAppName = jobData.get("toolAppName");
        String jobToolAppLink = jobData.get("toolAppLink");
        String jobInterviewerLevel = jobData.get("interviewerLevel");
        String jobInterviewerName = jobData.get("interviewerName");
        String jobContractLevel = jobData.get("contractLevel");
        String jobContractApproverName = jobData.get("contractApproverName");
    }

}
