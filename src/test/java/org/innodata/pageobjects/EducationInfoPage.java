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

    public EducationInfoPage(WebDriver driver) {
        super(driver);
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
            Thread.sleep(1000);
            WebElement toast = waitForElementVisibility(successNotification);
            System.out.println("Toast Message: " + toast.getText());
            Assert.assertTrue(toast.isDisplayed(), "Success notification was not displayed");
        } catch (Exception e) {
            Assert.fail("Success message did not appear. Exception: " + e.getMessage());
        }
    }

    public void iClickEditEducationButton() {
        int maxRetries = 3;
        boolean clicked = false;

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                boolean isEditButtonPresent = waitForElementVisibility(editEducationButton).isDisplayed();

                if (isEditButtonPresent) {
                    click(editEducationButton);
                    clicked = true;
                    break;
                } else {
                    click(educationTab);
                }
            } catch (Exception e) {
                click(educationTab);
            }
        }

        if (!clicked) {
            Assert.fail("Failed to click the Edit Education button after 3 attempts.");
        }
    }

    public void updateEducationHistory(String course, String highestLevel) {
        enterText(courseInput, course);
        selectDropdownByVisibleText(selectHighestLevel, highestLevel);
    }

    public void isEducationHistoryUpdated(String expectedCourse, String expectedHighestLevel) {
        try {
            String actualHighestLevel = waitForElementVisibility(highestLevelLocator).getText().trim();
            String actualCourse = waitForElementVisibility(courseLocator).getText().trim();

            Assert.assertEquals(actualHighestLevel, expectedHighestLevel, "Highest level did not update correctly.");
            Assert.assertEquals(actualCourse, expectedCourse, "Course did not update correctly.");
        } catch (Exception e) {
            Assert.fail("Updated education history details were not found on the page. Exception: " + e.getMessage());
        }

    }

    public void clickDeleteEducIcon(String course) {
        int maxRetries = 3;
        boolean clicked = false;

        By deleteIconLocator = By.xpath(
                "//*[@id='dvEducation']/div/div[2]/div/h3[contains(text(), '" + course + "')]/i[2]");

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                WebElement element = waitForElementVisibility(deleteIconLocator);
                element.click();
                clicked = true;
                break;
            } catch (Exception e) {
                System.out.println("Attempt " + attempt + ": Failed to click delete icon for course '" + course + "'. Retrying...");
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
        By courseLocator = By.xpath("//*[@id='dvEducation']//h3[contains(normalize-space(), '" + course + "')]");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(courseLocator));
            // If wait passes, course is deleted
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

