package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.Map;

public class AddAndVerifyLanguage extends BasePage {
    private final By saveButton = By.xpath("//button[@onclick='AddNewLanguage()']");
    private final By languageTab = By.id("Language-Tab");
    private final By addNewLanguageButton = By.xpath("//button[contains(text(), 'Add New Language')]");
    private final By languageInput = By.id("sLanguage");
    private final By proficiencySelect = By.id("Proficiency");
    private final By nativeSelect = By.id("Native");
    private final By closeButton = By.xpath("(//button[text()='Close'])[4]");
    private final By nextButton = By.xpath("//button[@onclick='MovetoWorkPref()']");
    private final By languageKnownTab = By.xpath("//a[@onclick='LoadLanguage()']");

    public AddAndVerifyLanguage() {
        super();
    }

    public void navigateToLanguageTab() {
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");
        click(languageKnownTab);
    }

    public void clickAddNewLanguage() {
        click(languageTab);
        click(addNewLanguageButton);
    }

    public void clickLanguageTab() {
        click(languageTab);
    }

    public void enterLanguageDetails(String language, String proficiency, String speakerType) {
        enterText(languageInput, language);
        selectDropdownByVisibleText(proficiencySelect, proficiency);
        selectDropdownByVisibleText(nativeSelect, speakerType);
    }

    public void fillLanguageForm(Map<String, String> data) {
        String language = data.get("language");
        String proficiency = data.get("proficiency");
        String speakerType = data.get("speakerType");

        enterLanguageDetails(language, proficiency, speakerType);
    }

    public void clickSave() { click(saveButton); }
    public void clickClose() { click(closeButton); }
    public void clickNextButton() { click(nextButton); }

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

    public String mapProficiencyLabel(String label) {
        return switch (label) {
            case "Advanced" -> "C1";
            case "Upper-intermediate" -> "B2";
            case "Intermediate" -> "B1";
            case "Pre-intermediate" -> "A2";
            case "Beginners" -> "A1";
            default -> label;
        };
    }
}
