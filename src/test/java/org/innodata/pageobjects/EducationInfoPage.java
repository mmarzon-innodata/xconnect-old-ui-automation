package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class EducationInfoPage extends BasePage {
    private final By schoolNameInput = By.id("School");
    private final By schoolAddressInput = By.id("SchoolAddress");
    private final By courseInput = By.id("Course");
    private final By majorInput = By.id("Major");
    private final By selectFields = By.id("Field");
    private final By selectHighestLevel = By.id("Level");
    private final By gpaInput = By.id("GPA");
    private final By selectYearGrad = By.id("YearGraduated");
    private final By saveEducButton = By.xpath("//*[@id=\"mdl-Education\"]/div/div/div[3]/button[2]");
    private final By educationTab = By.id("Education-Tab");
    private final By addNewEducationButton = By.xpath("//*[@id=\"Education\"]/button[1]");
    private final By editEducationButton = By.xpath("//*[@id=\"dvEducation\"]/div/div[2]/div/h3/i[1]");
    private final By errorToast = By.cssSelector(".toast-error");
    private final By successNotification = By.cssSelector("div.toast.toast-success > div.toast-message");
    private final By highestLevelLocator = By.xpath("//*[@id=\"dvEducation\"]/div/div[1]/span");
    private final By courseLocator = By.xpath("//*[@id='dvEducation']/div/div[2]/div/h3");
    private final By confirmDeleteButton = By.xpath("//*[@id='mdl-DeleteEducation']/div/div/div[3]/button[2]");

    private final By closeButton = By.xpath("(//button[text()='Close'])[10]");
    private final By nextButton = By.xpath("//button[@onclick='MovetoBankInfo()']");

    public EducationInfoPage() {
        super();
    }

    public void navigateToEducationTab() {
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");
        click(educationTab);
    }

    public void iClickOnAddNewEducationButton() {
        click(addNewEducationButton);
    }

    public void iInputEducationFields(String school, String address, String course, String major, String field,
                                      String highestLevel, String gpa, String yearGraduated) {
        enterText(schoolNameInput, school);
        enterText(schoolAddressInput, address);
        enterText(courseInput, course);
        enterText(majorInput, major);
        selectDropdownByVisibleText(selectFields, field);
        selectDropdownByVisibleText(selectHighestLevel, highestLevel);
        enterText(gpaInput, gpa);
        customSelect(selectYearGrad, yearGraduated);
    }

    public void iClickOnTheSaveEducationButton() { click(saveEducButton); }
    public void iClickOnTheCloseEducationButton() { click(closeButton); }

    public void verifySuccessNotif() {
        try {
            Assert.assertTrue(isElementVisible(successNotification),
                    "Success notification was not displayed");
        } catch (Exception e) {
            Assert.fail("Success message did not appear. Exception: " + e.getMessage());
        }
    }

    public void editEducation(String courseName) {
        int maxRetries = 3;
        boolean clicked = false;

        String editIconXpath = String.format("//h3[contains(@class,'timeline-header') " +
                "and contains(., '%s')]/i[contains(@class,'bi-pencil-square')]", courseName);

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                WebElement element = waitForElementVisibility(By.xpath(editIconXpath));
                element.click();
                clicked = true;
                break;
            } catch (Exception e) {
                System.out.println("Attempt " + attempt + ": Failed to click edit icon for course '" + courseName + "'. Retrying...");
                // Optional: Navigate back to education tab or refresh DOM if needed
                click(educationTab);
            }
        }

        if (!clicked) {
            Assert.fail("Failed to click the edit icon for course '" + courseName + "' after 3 attempts.");
        }
    }

    public void updateEducationHistory(String course, String highestLevel) {
        editEducation(course);
        enterText(courseInput, course);
        selectDropdownByVisibleText(selectHighestLevel, highestLevel);
    }

    public void isEducationHistoryUpdated(String expectedCourse, String expectedHighestLevel) {
        String highestLevelXpath = String.format("//h3[contains(@class,'timeline-header') " +
                "and contains(normalize-space(),'%s')]/ancestor::div[contains(@class,'timeline')]" +
                "//div[@class='time-label']/span[@class='bg-info']", expectedCourse);

        String courseNameXpath = String.format("//h3[contains(@class,'timeline-header') " +
                "and contains(normalize-space(), '%s')]", expectedCourse);

        try {
            String actualHighestLevel = waitForElementVisibility(By.xpath(highestLevelXpath)).getText().trim();

            Assert.assertEquals(actualHighestLevel, expectedHighestLevel, "Highest level did not update correctly.");
            Assert.assertTrue(isElementVisible(By.xpath(courseNameXpath)), "Course did not update correctly.");
        } catch (Exception e) {
            Assert.fail("Updated education history details were not found on the page. Exception: " + e.getMessage());
        }

    }

    public void clickDeleteEducIcon(String course) {
        int maxRetries = 3;
        boolean clicked = false;

        String deleteIconXpath = String.format("//h3[contains(@class,'timeline-header') " +
                "and contains(., '%s')]/i[contains(@class,'bi-archive')]", course);

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                WebElement element = waitForElementVisibility(By.xpath(deleteIconXpath));
                element.click();
                clicked = true;
                break;
            } catch (Exception e) {
                System.out.println("Attempt " + attempt + ": Failed to click delete icon for course '"
                        + course + "'. Retrying...");
                // Optional: Navigate back to education tab or refresh DOM if needed
                click(educationTab);
            }
        }

        if (!clicked) {
            Assert.fail("Failed to click the delete icon for course '" + course + "' after 3 attempts.");
        }
    }

    public void confirmDeleteEducation() {
        waitForElementVisibility(confirmDeleteButton);
        click(confirmDeleteButton);
    }

    public void isEducationCourseDeleted(String course) {
        String courseXpath = String.format("//h3[contains(@class, 'timeline-header') " +
                "and contains(., '%s')]", course);
        try {
            waitUntilElementNotVisible(By.xpath(courseXpath));
        } catch (TimeoutException e) {
            Assert.fail("The course '" + course + "' is still visible after deletion attempt.");
        } catch (Exception e) {
            Assert.fail("Unexpected error while verifying course deletion: " + e.getMessage());
        }
    }

    public void errorMessageNotification() {
        try {
            waitForElementVisibility(errorToast);
            Assert.assertTrue(true, "Error toast is visible.");
        } catch (Exception e) {
            Assert.fail("Expected error toast was not displayed.");
        }
    }

    private void customSelect(By dropdownLocator, String visibleText) {
        Assert.assertNotNull(dropdownLocator, "The dropdown locator cannot be null");
        Assert.assertNotNull(visibleText, "The visible text to select cannot be null");

        try {
            click(dropdownLocator);
            String optionXpath = String.format("(//option[text()='%s'])[3]", visibleText);
            click(By.xpath(optionXpath));

        } catch (Exception e) {
            Assert.fail("Failed to select '" + visibleText + "' from dropdown: " + dropdownLocator, e);
        }
    }

    public void clickNextButton() { click(nextButton); }

}

