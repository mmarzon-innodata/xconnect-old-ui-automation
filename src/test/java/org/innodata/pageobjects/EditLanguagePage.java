package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class EditLanguagePage extends BasePage{

    private final By languageList = By.id("sLanguage");
    private final By proficiencySelect = By.id("Proficiency");
    private final By saveButton = By.xpath("//button[@onclick='AddNewLanguage()']");
    private final By languageKnownTab = By.id("Language-Tab");
    private final By editIcon = By.xpath("//i[contains(@onclick, 'showLanguageModal') and contains(@class, 'bi-pencil-square')]");


    public EditLanguagePage(WebDriver driver) { super(driver);}

    public void navigateToLanguageKnownTab(){
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");

        // Wait for the tab element to be visible/clickable
        wait.until(ExpectedConditions.elementToBeClickable(languageKnownTab)).click();

    }
    public void clickEditButton() {
        wait.until(ExpectedConditions.elementToBeClickable(editIcon)).click();
    }

    public void editLanguageKnown(String language, String proficiency) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(languageList)).clear();
        driver.findElement(languageList).sendKeys(language);

        Select proficiencyDropdown = new Select(driver.findElement(By.id("Proficiency")));
        proficiencyDropdown.selectByVisibleText(proficiency);
    }

    public void clickSaveButton(){
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }



    public boolean isLanguageUpdated(String language, String proficiencyLabel) {
        String languageText = "Language: " + language;
        String proficiencyText = "Proficiency:  " + mapProficiencyLabel(proficiencyLabel);  // mapped here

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
    }