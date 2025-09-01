package org.innodata.pageobjects.freelancer;

import org.innodata.pageobjects.BasePage;
import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class WorkPreferencePage extends BasePage {

    private final By hoursPerDaySelect = By.id("Availability");
    private final By scheduleInput = By.id("Schedule");
    private final By rateInput = By.id("Rate");
    private final By ratePrefSelect = By.id("RatePref");
    private final By workPreferencesTab = By.id("WorkPref-Tab");
    private final By nextButton = By.xpath("(//button[text()='Next'])[4]");
    private final By successMessage = By.xpath("//div[contains(text(), 'The record is successfully updated')]");

    public WorkPreferencePage() {
        super();
    }

    public void navigateToWorkPreferencesTab() {
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");
        click(workPreferencesTab);
    }

    public void enterAvailabilityDetails(String hoursPerDay, String schedule) {
        selectDropdownByVisibleText(hoursPerDaySelect, hoursPerDay);
        enterText(scheduleInput, schedule);
    }

    public void enterRateDetails(String rate, String ratePref) {
        enterText(rateInput, rate);
        selectDropdownByVisibleText(ratePrefSelect, ratePref);
    }

    public void selectJobInterests(String... interests) {
        for (String interest : interests) {
            System.out.println("Interest: "+ interest);
            By checkbox = By.xpath("//label[contains(.,'" + interest.trim() + "')]/input[@type='checkbox']");
            WebElement element = waitForElementVisibility(checkbox);
            if (!element.isSelected()) element.click();
        }
    }

    public void clickNextButtonAndVerify() {
        click(nextButton);
        Assert.assertTrue(isElementVisible(successMessage), "The success message is not present.");
    }

    public void verifyAvailabilityDetails(String expectedHours, String expectedSchedule) {
        Assert.assertEquals(getValue(hoursPerDaySelect), expectedHours, "Hours/Day mismatch");
        Assert.assertEquals(getValue(scheduleInput), expectedSchedule, "Schedule mismatch");
    }

    public void verifyRateDetails(String expectedRate, String expectedRatePref) {
        Assert.assertEquals(getValue(rateInput), expectedRate, "Rate mismatch");
        Assert.assertEquals(getValue(ratePrefSelect), expectedRatePref, "Rate Preference mismatch");
    }

    public void verifySelectedJobInterests(String[] expectedInterests) {
        for (String interest : expectedInterests) {
            By checkbox = By.xpath("//label[contains(.,'" + interest.trim() + "')]/input[@type='checkbox']");
            Assert.assertTrue(waitForElementVisibility(checkbox).isSelected(), interest + " should be selected");
        }
    }

    public void clickToSave() {
        clickNextButtonAndVerify();
        navigateToWorkPreferencesTab();
    }

    private String getValue(By locator) {
        return waitForElementVisibility(locator).getAttribute("value");
    }
}
