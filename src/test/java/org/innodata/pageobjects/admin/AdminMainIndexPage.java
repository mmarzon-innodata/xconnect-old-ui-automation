package org.innodata.pageobjects.admin;

import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.By;
import org.testng.Assert;

import static java.lang.System.currentTimeMillis;

public class AdminMainIndexPage extends BasePage {

    private final By activeJobsTab = By.xpath("//a[normalize-space(text())='Active Jobs']");

    private final By projectManagementNavMenu = By.xpath("//a[contains(text(), 'Project Management')]");
    private final By jobManagementNavSubMenu = By.xpath("//a[contains(text(), 'Job Management')]");

    public void progressFromJobManagementToApplicantsList(String jobTitle) {
        click(projectManagementNavMenu);
        click(jobManagementNavSubMenu);
        click(activeJobsTab);

        String applicantsXpath = String.format("//div[@id='ActiveJobs']//div[@class='post clearfix']" +
                "[.//h4[contains(text(), '%s')]]//a[contains(@onclick, 'Apply')]", jobTitle);

        try {
            if (isElementVisible(By.xpath(applicantsXpath))) {
                click(By.xpath(applicantsXpath));
            } else {
                Assert.fail(String.format("Error on clicking the Applicants List of the Job name '%S'", jobTitle));
            }
        } catch (Exception e) {
            Assert.fail("Error progressing from Job Management to Applicants List");
        }
    }

    public void hireAnApplicant(String applicantName) {
        String hireButtonXpath = String.format(
                "//div[@class='post'][.//a[contains(text(), '%s')]]//button[contains(text(), 'Hire')]",
                applicantName);

        long startTime = currentTimeMillis();
        long timeout = 100_000; // 100 seconds
        boolean hireButtonVisible = false;
        Exception lastException = null;

        while ((currentTimeMillis() - startTime) < timeout && !hireButtonVisible) {
            try {
                click(By.xpath(hireButtonXpath));
                // Check if button in modal appeared
                hireButtonVisible = isElementVisible(By.xpath(hireButtonXpath));
            } catch (Exception e) {
                lastException = e;
                waitForElementVisibility(By.xpath(hireButtonXpath));
            }
        }

        if (!hireButtonVisible) {
            throw new RuntimeException("Failed to open applicants modal after clicking Hire.", lastException);
        }
    }





}
