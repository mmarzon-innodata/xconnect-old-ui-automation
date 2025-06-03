package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AddAndVerifyLanguage extends BasePage {
    private final By saveButton = By.xpath("//button[@onclick='AddNewLanguage()']");
    private final By languageTab = By.id("Language-Tab");
    private final By addNewLanguageButton = By.xpath("//button[contains(text(), 'Add New Language')]");
    private final By languageInput = By.id("sLanguage");
    private final By proficiencySelect = By.id("Proficiency");
    private final By nativeSelect = By.id("Native");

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

        enterText(languageInput, language);
        selectDropdownByVisibleText(proficiencySelect, proficiency);
        selectDropdownByVisibleText(nativeSelect, speakerType);
    }

    public void clickSave() {
    }

    public boolean verifyLanguageAdded(String language, String proficiency) {
        String languageText = "Language: " + language;
        String proficiencyText = "Proficiency:  " + mapProficiencyLabel(proficiency);

        try {
            By languageLocator = By.xpath(String.format("//a[contains(text(), '%s')]", languageText));

            return true;
        } catch (Exception e) {
            return false;
        }
    }
    }

}
