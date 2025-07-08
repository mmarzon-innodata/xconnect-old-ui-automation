package org.innodata.pageobjects.freelancer;

import org.innodata.pageobjects.BasePage;
import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.testng.Assert;

public class SkillsAndTrainingsPage extends BasePage {
    private final By skillTrainingTab = By.xpath("//a[@href='#Skills']");

    // Skills and Trainings page locators
    private final By addNewSkillsButton = By.cssSelector("button[data-target='#mdl-Skills']");

    // New Skills form locator
    private final By newSKillFormH4 = By.xpath("//h4[contains(text(), 'New Skills')]");
    private final By skillNameTextbox = By.id("txtSkills");
    private final By proficiencySelect = By.id("txtProficiency");

    private final By saveButton = By.xpath("(//button[text()='Save'])[4]");
    private final By deleteButton = By.xpath("//button[@onclick='DeleteSkills()']");
    private final By closeButton = By.xpath("(//button[text()='Close'])[8]");
    private final By nextButton = By.xpath("//button[@onclick='MovetoEducation()']");

    // Message prompt locators
    private final By successfulAddedMessageText = By.xpath("//div[contains(text(), " +
            "'The skills has been saved successfully')]");
    private final By successfulDeletedMessageText = By.xpath("//div[contains(text(), " +
            "'The skill has been deleted successfully')]");
    private final By emptySkillNotification = By.xpath("//div[contains(text(), 'Please select a skill before saving')]");


    public SkillsAndTrainingsPage() { super(); }

    public void navigateToSkillTrainingTab() {
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");

        click(skillTrainingTab);
    }

    public void clickDeleteButton() {
        click(deleteButton);
    }

    public void clickCloseButton() {
        click(closeButton);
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
        customSelect(proficiencySelect, proficiency);
        click(saveButton);
    }

    public void verifyTheAddedNewSkill(String skill) {
        By addedSkillXpath = By.xpath(String.format("//span[@class='username']/a[text()='%s']", skill));

        Assert.assertTrue(isElementVisible(addedSkillXpath), "The added new skill cannot be verified");
    }

    public void verifyTheSuccessfulAddedMessage() {
        boolean isMessagePresent = isElementVisible(successfulAddedMessageText);
        Assert.assertTrue(isMessagePresent,
                "The success message is present. Cannot verify if added successful");
    }

    public void verifyTheSuccessfulDeletedMessage() {
        boolean isMessagePresent = isElementVisible(successfulDeletedMessageText);

        Assert.assertTrue(isMessagePresent,
                "The success message is present. Cannot verify if deletion successful");
    }

    public void verifyAddedNewSkillErrorMessage() {
        Assert.assertTrue(isElementVisible(emptySkillNotification),
                "The error message of empty skill input is not present");
    }

    private void customSelect(By dropdownLocator, String visibleText) {
        Assert.assertNotNull(dropdownLocator, "The dropdown locator cannot be null");
        Assert.assertNotNull(visibleText, "The visible text to select cannot be null");

        try {
            click(dropdownLocator);
            String optionXpath = String.format("(//option[text()='%s'])[2]", visibleText);
            click(By.xpath(optionXpath));

        } catch (Exception e) {
            Assert.fail("Failed to select '" + visibleText + "' from dropdown: " + dropdownLocator, e);
        }
    }

    public void clickNextButton() { click(nextButton); }

}
