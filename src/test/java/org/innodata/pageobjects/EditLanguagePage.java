package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class EditLanguagePage extends BasePage{

    private final By languageList = By.id("sLanguage");
    private final By proficiencySelect = By.id("Proficiency");
    private final By saveButton = By.xpath("//button[@onclick='AddNewLanguage()']");
    private final By languageKnownTab = By.id("Language-Tab");
    private final By editIcon = By.xpath("//i[contains(@onclick, 'showLanguageModal') and contains(@class, 'bi-pencil-square')]");
    private final By deleteIcon = By.cssSelector("i.bi.bi-archive");
    private final By deleteBtn = By.xpath("//button[@onclick='DeleteLanguage()' and contains(@class, 'btn-danger')]");



    public EditLanguagePage() { super();}

    public void navigateToLanguageKnownTab(){
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");
        click(languageKnownTab);
    }

    public void clickEditButton() {
        click(editIcon);
    }

    public void editLanguageKnown(String language, String proficiency) {
        editLanguage(language);
        enterText(languageList, language);
        selectDropdownByVisibleText(proficiencySelect, proficiency);
    }

    public void clickSaveButton(){
        click(saveButton);
    }

    public boolean isLanguageUpdated(String language, String proficiency) {
        String languageText = "Language: " + language;
        String proficiencyText = "Proficiency:  " + mapProficiencyLabel(proficiency);

        try {
            By languageLocator = By.xpath(String.format("//a[contains(text(), '%s')]", languageText));
            By proficiencyLocator = By.xpath(String.format("//span[contains(@class, " +
                    "'description') and contains(text(), '%s')]", proficiencyText));

            return isElementVisible(languageLocator) && isElementVisible(proficiencyLocator);
        } catch (Exception e) {
            Assert.fail(String.format("Error on verifying language update given " +
                    "the language'%s' and proficiency '%s'", language, proficiency));
        }
        return false;
    }

//    private String mapProficiencyLabel(String label) {
//        return switch (label) {
//            case "Advanced" -> "CEFR-level C1 (advanced)";
//            case "Upper-intermediate" -> "CEFR-level B2 (upper-intermediate)";
//            case "Intermediate" -> "CEFR-level B1 (intermediate)";
//            case "Pre-intermediate" -> "CEFR-level A2 (pre-intermediate)";
//            case "Beginners" -> "CEFR-level A1 (beginners)";
//            default -> label;
//        };
//    }
    public void clickFirstDeleteIcon() {
        click(deleteIcon);
    }

    public void deleteLanguage(String languageName) {
        int maxRetries = 3;
        boolean clicked = false;

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                By locator = By.xpath(String.format("//a[text()='Language: %s']/parent::span" +
                        "//i[contains(@class, 'bi-archive')]", languageName));
                if (isElementVisible(locator)) {
                    click(locator);
                    clicked = true;
                    break;
                } else {
                    click(languageKnownTab);
                }
            } catch (Exception e) {
                click(languageKnownTab);
            }
        }

        if (!clicked) {
            Assert.fail("Failed to click the Delete Language button after 3 attempts.");
        }
        click(deleteBtn);
    }

    public void editLanguage(String languageName) {
        int maxRetries = 3;
        boolean clicked = false;

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                By locator = By.xpath(String.format("//a[text()='Language: %s']/parent::span" +
                        "//i[contains(@class, 'bi-pencil-square')]", languageName));
                if (isElementVisible(locator)) {
                    click(locator);
                    clicked = true;
                    break;
                } else {
                    click(languageKnownTab);
                }
            } catch (Exception e) {
                click(languageKnownTab);
            }
        }

        if (!clicked) {
            Assert.fail("Failed to click the Edit Language button after 3 attempts.");
        }
    }

    public boolean isLanguagePresent(String language) {
        By languageAnchor = By.xpath("//a[text()='Language: " + language + "']");
        waitUntilElementNotVisible(languageAnchor);
        return isElementVisible(languageAnchor);
    }

    public boolean isSuccessNotificationDisplayed() {
        By successToast = By.cssSelector(".toast-success");
        return isElementVisible(successToast);
    }

    private String mapProficiencyLabel(String label) {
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