package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class SkillsAndTrainingsPage extends BasePage {
    private final By skillTrainingTab = By.xpath("//a[@href='#Skills']");

    // Skills and Trainings page locators
    private final By addNewSkillsButton = By.cssSelector("button[data-target='#mdl-Skills']");

    // New Skills form locator
    private final By newSKillFormH4 = By.xpath("//h4[contains(text(), 'New Skills')]");
    private final By skillNameTextbox = By.cssSelector("input#txtSkills");
    private final By proficiencySelect = By.cssSelector("select#txtProficiency");

    private final By saveButton = By.xpath("//button[text()='Save']");
    private final By deleteButton = By.xpath("//button[text()='Delete']");

    // Message prompt locators
    private final By successfulAddedMessageText = By.xpath("//div[contains(text(), " +
            "'The skills has been saved successfully')]");
    private final By getSuccessfulDeletedMessageText = By.xpath("//div[contains(text(), " +
            "'The skill has been deleted successfully')]");


    public SkillsAndTrainingsPage(WebDriver driver) { super(driver); }

    public void navigateToSkillTrainingTab() {
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");

        click(skillTrainingTab);
    }

    public void editSkillTraining(String skillTrainingName) {
        int maxRetries = 3;
        boolean clicked = false;

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                By locator = By.xpath(String.format("//a[text()='%s']/parent::span" +
                        "//i[contains(@class, 'bi-pencil-square')]", skillTrainingName));

                if (isElementVisible(locator)) {
                    click(locator);
                    clicked = true;
                    break;
                } else {
                    click(skillTrainingTab);
                }
            } catch (Exception e) {
                click(skillTrainingTab);
            }
        }

        if (!clicked) {
            Assert.fail("Failed to click the Edit Skill button after 3 attempts.");
        }
    }

    public void deleteSkillTraining(String skillTrainingName) {
        int maxRetries = 3;
        boolean clicked = false;

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                By locator = By.xpath(String.format("//a[text()='%s']/parent::span" +
                        "//i[contains(@class, 'bi-archive')]", skillTrainingName));
                if (isElementVisible(locator)) {
                    click(locator);
                    clicked = true;
                    break;
                } else {
                    click(skillTrainingTab);
                }
            } catch (Exception e) {
                click(skillTrainingTab);
            }
        }

        if (!clicked) {
            Assert.fail("Failed to click the Delete Skill button after 3 attempts.");
        }
        click(deleteButton);
    }

    public void clickAddNewButton() { click(addNewSkillsButton); }

    public void fillInTheNewSkillTrainingForm(String skillTrainingName, String proficiency) {
        boolean isHeaderPresent = isElementVisible(newSKillFormH4);

        Assert.assertTrue(isHeaderPresent, "The New Skill form is not present");

        enterText(skillNameTextbox, skillTrainingName);
        selectDropdownByVisibleText(proficiencySelect, proficiency);
        click(saveButton);
    }

    public void verifyTheSuccessfulAddedMessage() {
        boolean isMessagePresent = isElementVisible(successfulAddedMessageText);

        Assert.assertTrue(isMessagePresent,
                "The success message is present. Cannot verify if added successful");
    }

    public void verifyTheSuccessfulDeletedMessage() {
        boolean isMessagePresent = waitForElementVisibility(
                getSuccessfulDeletedMessageText).isDisplayed();

        Assert.assertTrue(isMessagePresent,
                "The success message is present. Cannot verify if deletion successful");
    }


}
