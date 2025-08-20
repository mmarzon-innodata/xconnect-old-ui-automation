package org.innodata.pageobjects.freelancer;

import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FindWorkPage extends BasePage {
    private final By preLoaderDiv = By.xpath("//div[@id='preloader' and contains(@style, 'display: block')]");

    private final By bestMatchResultsLinks = By.xpath("//div[@id='dvJobsMatch']//a[starts-with(@onclick, 'showJobView(')]");

    private final By searchBarInput = By.id("searchInput");
    private final By totalRecordsSpan = By.id("TotalRecords");
    private final By bestMatchTab = By.id("custom-content-above-home-tab");
    private final By mostRecentTab = By.id("custom-content-above-profile-tab");
    private final By saveJobsTab = By.id("custom-content-above-messages-tab");

    private final By applyButton = By.id("btnApply");
    private final By takeAssessmentButton = By.id("btnAssessment");
    private final By saveJobButton = By.id("btnSaveJobs");
    private final By confirmButton = By.id("");
    private final By closeButton = By.xpath("//button[@onclick='closeJobModal()' and text()='Close']");

    private final By jobViewDiv = By.xpath("//div[@id='mdl-JobView' and contains(@style, 'display: block')]");
    private final By successNotificationDiv = By.xpath("//div[contains(text(), 'The job application has been sent')]");
    private final By successSaveJobNotification = By.xpath("//div[contains(text(), 'The job application has been saved')]");

    private final By jobApplicationPanelDiv = By.xpath("(//div[@class='accordion-item'])[3]");
    private final By contractForConfirmationPanelDiv = By.id("dvContractConfirmation");
    private final By confirmContractDialogDiv = By.xpath("(//div[@class='modal-dialog modal-dialog-scrollable modal-xl' and contains(@style, 'width: 60vw')])[1]");
    private final By uploadSignatureSectionDiv = By.xpath("//div[@id='dvESignature' and contains(@style, 'display: block')]");
    private final By uploadSignatureInput = By.id("Sourcefile");
    private final By uploadButton = By.xpath("//button[@onclick='AddDocument()']");
    private final By uploadingLoadIndicator = By.xpath("//div[@id='pbar1' and contains(@style, 'display: block')]");
    private final By confirmSigningContractButton = By.xpath("//button[@onclick='ContractSign()']");
    private final By successContractSignMessage = By.xpath("//div[contains(text(), 'The contract has been signed successfully')]");
    private final By errorMessage = By.cssSelector(".toast-error, .alert-danger");

    private final By jobInvitesCollapseButton = By.xpath("//button[@class='accordion-button' and @data-bs-target='#collapseTwo']");

    private final By currentProjectPanel = By.xpath("//div[@id='dvCurrentProject' and contains(@class, 'accordion-body')]");
    private final By jobInvitesPanel = By.id("dvInvites");
    private final By saveJobsList = By.xpath("//div[@id='dvSaveJobs']//a");

    private By contractForConfirmationList(String jobTitle) {
        String contractXpath = String.format("//div[@id='dvContractConfirmation']//a[contains(text(), '%s')]", jobTitle);
        return By.xpath(contractXpath);
    }

    private By currentProjectName(String jobTitle) {
        String projectXpath = String.format("//div[@id='dvCurrentProject']//li[contains(text(), '%s')]", jobTitle);
        return By.xpath(projectXpath);
    }

    private final By currentProjectNames = By.xpath("//div[@id='dvCurrentProject']//li");
    private final By jobInvitesLists = By.xpath("//div[@id='dvInvites']//li");

    private By bestMatchJobTitle(String jobName) {
        String jobTitleXpath = String.format("//div[@id='dvJobsMatch']//a[contains(text(), '%s')]", jobName);
        return By.xpath(jobTitleXpath);
    }

    private By mostRecentJobTitle(String jobName) {
        String jobTitleXpath = String.format("//div[@id='dvMostRecent']//a[contains(text(), '%s')]", jobName);
        return By.xpath(jobTitleXpath);
    }

    private int getNumberOfMatchResults() {
        try {
            List<WebElement> matchedResults = waitForElementsVisibility(bestMatchResultsLinks);
            return matchedResults.size();

        } catch (Exception e) {
            // Optionally log the error
            System.out.println("No match results found or error occurred: " + e.getMessage());
            return 0;
        }
    }

    private int getNumberOfTotalRecordsResult() {
        return Integer.parseInt(waitForElementVisibility(totalRecordsSpan).getText());
    }

    public void enterSearchBar(String jobTitle) {
        enterTextJSThenPressEnter(searchBarInput, jobTitle);

        waitForElementInvisibility(preLoaderDiv);
        click(bestMatchTab);

        Assert.assertEquals(getNumberOfTotalRecordsResult(), getNumberOfMatchResults(),
                "The number of Results differs from the Total Records to Best Match Result. Result inconsistent");
    }

    public void verifySearchResultHasMatches() {
        Assert.assertTrue(getNumberOfMatchResults() > 0,
                "There is no job search result based on keyword matching");
    }

    public void verifySearchResultHasNoMatches() {
        Assert.assertFalse(getNumberOfMatchResults() > 0,
                "There is a job search result based on keyword matching. Expecting to have none");
    }

    public void verifyTotalRecordsHasResult() {
        Assert.assertTrue(getNumberOfTotalRecordsResult() > 0,
                "The Total Records result has none");
    }

    public void verifyTotalRecordsHasNoResult() {
        Assert.assertFalse(getNumberOfTotalRecordsResult() > 0,
                "The Total Records has results. Expecting to have none");
    }

    /*
    * Apply a Job section
    * */

    public void applyForAJob(String jobTitle) {
        click(mostRecentTab);
         try {
             if (isElementVisible(mostRecentJobTitle(jobTitle))) {
                 click(mostRecentJobTitle(jobTitle));
                 waitForElementVisibility(jobViewDiv);
                 click(applyButton);
             } else {
                 Assert.fail("The job title is not present in the most recent tab");
             }
             Assert.assertTrue(isElementVisible(successNotificationDiv), "The success notification is not present");
         } catch (Exception e) {
             Assert.fail("Error on Applying for a job. Error: "  + e.getMessage());
         }
    }

    public void navigateToJobApplicationPanel() {
        hoverOverElement(jobApplicationPanelDiv);
    }

    private boolean isJobPresentInApplicationPanel(String jobTitle) {
        Assert.assertNotNull(jobTitle, "Job title cannot be null");

        try {
            String appliedJobsXpath = String.format(
                    "//div[@id='dvjobApplication']//a[contains(normalize-space(text()), '%s')]",
                    jobTitle
            );

            List<WebElement> jobLinks = waitForElementsVisibility(By.xpath(appliedJobsXpath));
            return !jobLinks.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    private void assertSignContractSuccessful() {
        Assert.assertTrue(isElementVisible(successContractSignMessage), "The success message after confirm button is not present");
    }

    private void assertSignContractFailed() { Assert.assertTrue(errorNotification(), "The failure message is not present"); }

    public void verifyJobPresentInApplicationPanel(String jobTitle) {
        Assert.assertTrue(isJobPresentInApplicationPanel(jobTitle),
                "The job is not present in the Job Application panel");
    }

    public void verifyJobNotPresentInApplicationPanel(String jobTitle) {
        Assert.assertFalse(isJobPresentInApplicationPanel(jobTitle),
                "The job is present in the Job Application panel. Expecting to not be present");
    }

    public void verifyContractPresenceInContractForConfirmationPanel(String jobTitle, boolean isExpectedSuccessful) {
        hoverOverElement(contractForConfirmationPanelDiv);
        if (!isExpectedSuccessful) {
            Assert.assertFalse(isElementVisible(contractForConfirmationList(jobTitle)), "The contract is present");
        }
        Assert.assertTrue(isElementVisible(contractForConfirmationList(jobTitle)), "The contract is not present");
    }

    public void signContract(String jobTitle, String signature, boolean isExpectedSuccessful) {
        click(contractForConfirmationList(jobTitle));
        Assert.assertTrue(isElementVisible(confirmContractDialogDiv), "The contract confirmation dialog is not preset");

        if (isElementVisible(uploadSignatureSectionDiv)) {
            uploadFiles(uploadSignatureInput, Collections.singletonList(signature));
            click(uploadButton);
            waitForElementInvisibility(uploadingLoadIndicator);
        }
        click(confirmSigningContractButton);
        if (!isExpectedSuccessful) {
            assertSignContractFailed();
        }
        assertSignContractSuccessful();
    }

    public void navigateToTheCurrentProjectPanel() { hoverOverElement(currentProjectPanel); }

    public void assertProjectVisibility(String jobTitle, boolean isExpectedVisible) {
        if (!isExpectedVisible) {
            Assert.assertFalse(isElementVisible(currentProjectName(jobTitle)), "The project is expected to be not present");
        }
        Assert.assertTrue(isElementVisible(currentProjectName(jobTitle)), "The project is expected to be present");
    }

    public void assertAllProjectNames(List<String> expectedProjects) {
        List<WebElement> projectNamesList = waitForElementsVisibility(currentProjectNames);

        List<String> actualProjects = projectNamesList.stream()
                .map(el -> el.getText().trim().split("\\s*-\\s*", 2)[1]) // split into 2 parts, get second part
                .toList();

        Set<String> expectedSet = new HashSet<>(expectedProjects);
        Set<String> actualSet = new HashSet<>(actualProjects);

        Assert.assertEquals(actualSet, expectedSet,
                "Displayed project names do not match the expected set.\nExpected: " + expectedSet + "\nActual: " + actualSet);
    }

    public void assertNotProjectNames(List<String> notExpectedProjects) {
        List<WebElement> actualElements = findVisibleElements(currentProjectNames);
        Set<String> actualProjectsSet = actualElements.stream()
                .map(el -> el.getText().trim())
                .collect(Collectors.toSet()); // use Set for faster lookup

        for (String project : notExpectedProjects) {
            String trimmed = project.trim();
            Assert.assertFalse(actualProjectsSet.contains(trimmed),
                    "Project '" + trimmed + "' should not be visible in the panel, but it is.");
        }
    }

    public void navigateToTheJobInvitesPanel() {
        if (!isElementVisible(jobInvitesCollapseButton)) {
            click(jobInvitesCollapseButton);
        }

        hoverOverElement(jobInvitesPanel);
    }

    public void assertNoJobInvites() {
        try {
            List<WebElement> inviteItems = findVisibleElements(jobInvitesLists);
            Assert.assertTrue(inviteItems.isEmpty(), "Job Invites panel should be empty, but some items are present.");
        } catch (Exception e) {
            Assert.fail("Error on confirming no job invites. Error: " + e.getMessage());
        }
    }

    public void assertAllJobInvites(List<String> expectedInvites) {
        List<WebElement> jobInviteElements = waitForElementsVisibility(jobInvitesLists);

        List<String> actualInvites = jobInviteElements.stream()
                .map(el -> el.getText().trim().split(" - ")[0]) // Get only the job name
                .toList();

        for (String expected : expectedInvites) {
            Assert.assertTrue(actualInvites.contains(expected),
                    "Expected job invite '" + expected + "' was not found in the actual invites: " + actualInvites);
        }
    }

    public void clickBestMatchJobTitle(String jobName) {
        try {
            enterSearchBar(jobName);
            waitForElementInvisibility(preLoaderDiv);

            if (isElementVisible(bestMatchJobTitle(jobName))) {
                click(bestMatchJobTitle(jobName));
            } else {
                Assert.fail("Error on clicking the job title.");
            }

        } catch (Exception e) {
            Assert.fail("Error searching then clicking the job title. " + e.getMessage());
        }
    }

    public void assertSuccessApply() {
        Assert.assertTrue(isElementVisible(successNotificationDiv) || isElementVisible(successSaveJobNotification), "The success notification is not present");
        waitForElementInvisibility(successNotificationDiv);
    }

    public void clickApply() {
        try {
            Assert.assertTrue(isElementVisible(jobViewDiv), "The job view is not present");
            click(applyButton);
        } catch (Exception e) {
            Assert.fail("Error on clicking the apply button. " + e.getMessage());
        }
    }

    public void clickSaveJob() {
        try {
            Assert.assertTrue(isElementVisible(jobViewDiv), "The job view is not present");
            click(saveJobButton);
        } catch (Exception e) {
            Assert.fail("Error on clicking the save job button. " + e.getMessage());
        }
    }

    public void assertFoundOnSaveJobsTab(List<String> expectedJobNames) {
        try {
            click(saveJobsTab);

            List<WebElement> savedJobsElements = findVisibleElements(saveJobsList);

            List<String> actualSavedJobs = savedJobsElements.stream()
                    .map(el -> el.getText().trim())
                    .toList();

            for (String expected : expectedJobNames) {
                Assert.assertTrue(actualSavedJobs.contains(expected),
                        "Expected saved job '" + expected + "' was not found in the actual saved jobs: " + actualSavedJobs);
            }
        } catch (Exception e) {
            Assert.fail("An error occurred while asserting saved jobs: " + e.getMessage(), e);
        }
    }
}
