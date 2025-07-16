package org.innodata.pageobjects.freelancer;

import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class FindWorkPage extends BasePage {
    private final By preLoaderDiv = By.xpath("//div[@id='preloader' and contains(@style, 'display: block')]");

    private final By bestMatchResultsLinks = By.xpath("//div[@id='dvJobsMatch']//a[starts-with(@onclick, 'showJobView(')]");

    private final By searchBarInput = By.id("searchInput");
    private final By totalRecordsSpan = By.id("TotalRecords");
    private final By bestMatchTab = By.id("custom-content-above-home-tab");
    private final By mostRecentTab = By.id("custom-content-above-profile-tab");

    private final By applyButton = By.id("btnApply");
    private final By takeAssessmentButton = By.id("btnAssessment");
    private final By saveJobButton = By.id("btnSaveJobs");
    private final By confirmButton = By.id("");
    private final By closeButton = By.xpath("//button[@onclick='closeJobModal()' and text()='Close']");

    private final By jobViewDiv = By.xpath("//div[@id='mdl-JobView' and contains(@style, 'display: block')]");
    private final By successNotificationDiv = By.xpath("//div[contains(text(), 'The job application has been sent')]");

    private final By jobApplicationPanelDiv = By.xpath("(//div[@class='accordion-item'])[3]");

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
        enterTextSimple(searchBarInput, jobTitle);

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
             String jobTitleXpath = String.format("//div[@id='dvMostRecent']//a[contains(text(), '%s')]", jobTitle);
             if (isElementVisible(By.xpath(jobTitleXpath))) {
                 click(By.xpath(jobTitleXpath));
                 waitForElementVisibility(jobViewDiv);
                 click(applyButton);
             } else {
                 Assert.fail("The job title is not present in the most recent tab");
             }
         } catch (Exception e) {
             Assert.fail("Error on Applying for a job. Error: "  + e.getMessage());
         }

         Assert.assertTrue(isElementVisible(successNotificationDiv), "The success notification is not present");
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

    public void verifyJobPresentInApplicationPanel(String jobTitle) {
        Assert.assertTrue(isJobPresentInApplicationPanel(jobTitle),
                "The job is not present in the Job Application panel");
    }

    public void verifyJobNotPresentInApplicationPanel(String jobTitle) {
        Assert.assertFalse(isJobPresentInApplicationPanel(jobTitle),
                "The job is present in the Job Application panel. Expecting to not be present");
    }

}
