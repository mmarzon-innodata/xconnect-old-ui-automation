package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class EditLanguagePage extends BasePage{

    private final By languageList = By.id("sLanguage");
    private final By proficiencySelect = By.id("Proficiency");
    private final By saveButton = By.xpath("//button[@onclick='AddNewLanguage()']");
    private final By languageKnownTab = By.id("Language-Tab");
    private final By editIcon = By.xpath("//i[contains(@onclick, 'showLanguageModal') and contains(@class, 'bi-pencil-square')]");
    private final By deleteIcon = By.cssSelector("i.bi.bi-archive");
    private final By deleteBtn = By.xpath("//button[@onclick='DeleteLanguage()' and contains(@class, 'btn-danger')]");



    public EditLanguagePage(WebDriver driver) { super(driver);}

    public void navigateToLanguageKnownTab(){
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");

        click(languageKnownTab);

    }
    public void clickEditButton() {
        click(editIcon);
    }

    public void editLanguageKnown(String language, String proficiency) {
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
            By proficiencyLocator = By.xpath(String.format("//span[contains(@class, 'description') and contains(text(), '%s')]", proficiencyText));

            wait.until(ExpectedConditions.visibilityOfElementLocated(languageLocator));
            wait.until(ExpectedConditions.visibilityOfElementLocated(proficiencyLocator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private String mapProficiencyLabel(String label) {
        switch (label) {
            case "Advanced":
                return "CEFR-level C1 (advanced)";
            case "Upper-intermediate":
                return "CEFR-level B2 (upper-intermediate)";
            case "Intermediate":
                return "CEFR-level B1 (intermediate)";
            case "Pre-intermediate":
                return "CEFR-level A2 (pre-intermediate)";
            case "Beginners":
                return "CEFR-level A1 (beginners)";
            default:
                return label;
        }


    }
    public void clickFirstDeleteIcon() {
        click(deleteIcon);
    }

    public void confirmDelete() {
        click(deleteBtn);
    }

    public boolean isLanguagePresent(String language) {
        By languageAnchor = By.xpath("//a[text()='Language: " + language + "']");
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(languageAnchor));
            return false;
        } catch (TimeoutException e) {
            return true;
        }
    }

    public boolean isSuccessNotificationDisplayed() {
        By successToast = By.cssSelector(".toast-success");
        try {
            waitForElementVisibility(successToast);
            return true;
        } catch (Exception e) {
            return false;
        }
    }








}