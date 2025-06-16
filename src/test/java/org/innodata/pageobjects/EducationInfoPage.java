package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class EducationInfoPage extends BasePage{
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



    public EducationInfoPage(WebDriver driver) { super(driver);}

    public void navigateToEducationTab(){
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");
        click(educationTab);
    }
    public void iClickOnAddNewEducationButton(){ click(addNewEducationButton); }

    public void iInputEducationFields(String school, String address, String course, String major, String field,
                                      String highestLevel,String gpa, String yearGraduated){
        enterText(schoolNameInput, school);
        enterText(schoolAddressInput, address);
        enterText(courseInput, course);
        enterText(majorInput, major);
        selectDropdownByVisibleText(selectFields, field);
        selectDropdownByVisibleText(selectHighestLevel, highestLevel);
        enterText(gpaInput, gpa);
        selectDropdownByVisibleText(selectYearGrad, yearGraduated);
    }
    public void iClickOnTheSaveEducationButton(){ click(saveEducButton); }

    public void verifySuccessNotif() {
        Assert.assertTrue(successNotification(), "Success notification was not displayed");
    }

    public void iClickEditEducationButton(){ click(editEducationButton); }

    public void updateEducationHistory(String course, String highestLevel){
        enterText(courseInput, course);
        selectDropdownByVisibleText(selectHighestLevel, highestLevel);
    }

    public void isEducationHistoryUpdated(String expectedCourse, String expectedHighestLevel){
        try{
            By highestLevelLocator = By.xpath("//*[@id=\"dvEducation\"]/div/div[1]/span");
            By courseLocator = By.xpath("//*[@id='dvEducation']/div/div[2]/div/h3");

            waitForElementVisibility(highestLevelLocator);
            waitForElementVisibility(courseLocator);

            String actualHighestLevel = driver.findElement(highestLevelLocator).getText().trim();
            String actualCourse = driver.findElement(courseLocator).getText().trim();

            System.out.println("Expected Highest Level: " + expectedHighestLevel + ", Found: " + actualHighestLevel);
            System.out.println("Expected Course: " + expectedCourse + ", Found: " + actualCourse);

            Assert.assertEquals(actualHighestLevel, expectedHighestLevel, "Highest level did not update correctly.");
            Assert.assertEquals(actualCourse, expectedCourse, "Course did not update correctly.");
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Updated education history details were not found on the page. Exception: " + e.getMessage());
        }

        }


    public void clickDeleteEducIcon(String course){
            By deleteIconLocator = By.xpath("//*[@id='dvEducation']/div/div[2]/div/h3[contains(text(), '" + course + "')]/i[2]");
            waitForElementVisibility(deleteIconLocator);
            click(deleteIconLocator);
        }

    public void confirmDeleteEducation() {
        By confirmDeleteButton = By.xpath("//*[@id='mdl-DeleteEducation']/div/div/div[3]/button[2]");
        waitForElementVisibility(confirmDeleteButton);
        click(confirmDeleteButton);
    }

    public boolean isEducationCoursePresent(String course) {
        By courseLocator = By.xpath("//*[@id='dvEducation']//h3[contains(normalize-space(), '" + course + "')]");
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(courseLocator));
            return false; // course is NOT present = deleted
        } catch (TimeoutException e) {
            return true; // still visible
        }
    }
    public void errorMessageNotification() {
        By errorToast = By.cssSelector(".toast-error");
        try {
            waitForElementVisibility(errorToast);
            Assert.assertTrue(true, "Error toast is visible.");
        } catch (Exception e) {
            Assert.fail("Expected error toast was not displayed.");
        }
    }

}

