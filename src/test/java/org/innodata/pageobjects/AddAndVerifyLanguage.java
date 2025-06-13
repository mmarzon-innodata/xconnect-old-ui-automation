package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class AddAndVerifyLanguage extends BasePage {
    private final By saveButton = By.xpath("//button[@onclick='AddNewLanguage()']");
    private final By languageTab = By.id("Language-Tab");
    private final By addNewLanguageButton = By.xpath("//button[contains(text(), 'Add New Language')]");
    private final By languageInput = By.id("sLanguage");
    private final By proficiencySelect = By.id("Proficiency");
    private final By nativeSelect = By.id("Native");

    private String mapProficiencyLabel(String label) {
        switch (label) {
            case "Advanced": return "CEFR-level C1 (advanced)";
            case "Upper-intermediate": return "CEFR-level B2 (upper-intermediate)";
            case "Intermediate": return "CEFR-level B1 (intermediate)";
            case "Pre-intermediate": return "CEFR-level A2 (pre-intermediate)";
            case "Beginners": return "CEFR-level A1 (beginners)";
            default: return label;
        }
    }

    public AddAndVerifyLanguage(WebDriver driver) {
        super(driver);
    }

    public void navigateToLanguageTab() {
        driver.get(TestConfigManager.getUrl() + "/UserProfile");
    }

    public void clickAddNewLanguage() {
        click(languageTab);
        click(addNewLanguageButton);
    }

    public void enterLanguageDetails(String language, String proficiency, String speakerType) {
        enterText(languageInput, language);
        selectDropdownByVisibleText(proficiencySelect, proficiency);
        selectDropdownByVisibleText(nativeSelect, speakerType);
    }

    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public boolean verifyLanguageAdded(String language, String proficiency) {
        String languageText = "Language: " + language;
        String proficiencyText = "Proficiency:  " + mapProficiencyLabel(proficiency);

        try {
            By languageLocator = By.xpath(String.format("//a[contains(text(), '%s')]", languageText));
            By proficiencyLocator = By.xpath(String.format("//span[contains(@class, 'description') and contains(text(), '%s')]", proficiencyText));

            wait.until(ExpectedConditions.visibilityOfElementLocated(languageLocator));
            wait.until(ExpectedConditions.visibilityOfElementLocated(proficiencyLocator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    public void clickLanguageTab() {
        wait.until(ExpectedConditions.elementToBeClickable(languageTab)).click();
    }

}
