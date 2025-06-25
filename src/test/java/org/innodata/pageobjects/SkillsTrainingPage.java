package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class SkillsTrainingPage extends BasePage {

    private final By skillsTab = By.id("Skills-Tab");
    private final By addNewSkillButton = By.xpath("//button[contains(text(),'Add New Skills')]");
    private final By skillInput = By.id("txtSkills");
    private final By proficiencyDropdown = By.id("txtProficiency");
    private final By saveButton = By.xpath("//button[@onclick='AddNewSkills()']");
    private final By editIcon = By.xpath("//i[contains(@onclick,'showSkillModal') and contains(@class,'bi-pencil-square')]");
    private final By deleteIcon = By.xpath("//i[contains(@onclick,'showSkillsDeleteModal') and contains(@class,'bi-archive')]");
    private final By deleteConfirmButton = By.xpath("//button[@onclick='DeleteSkills()' and contains(@class,'btn-danger')]");
    private final By successToast = By.cssSelector(".toast-success");

    public SkillsTrainingPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToSkillsTab() {
        driver.get(TestConfigManager.getUrl() + "/UserProfile");
        click(skillsTab);
    }

    public void clickAddNewSkill() {
        click(skillsTab);
        click(addNewSkillButton);
    }

    public void enterSkillDetails(String skill, String proficiency) {
        enterText(skillInput, skill);
        wait.until(ExpectedConditions.elementToBeClickable(proficiencyDropdown));
        WebElement dropdownElement = driver.findElement(proficiencyDropdown);

        Select select = new Select(dropdownElement);
        select.selectByVisibleText(proficiency);

    }

    public void clickSave() {
        click(saveButton);
    }

    public boolean isSkillDisplayed(String skill, String proficiency) {
        String skillXpath = String.format("//a[text()='%s']", skill);
        String profXpath = String.format("//i[@onclick[contains(.,'%s')]]", proficiency);
        try {
            waitForElementVisibility(By.xpath(skillXpath));
            waitForElementVisibility(By.xpath(profXpath));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickEditIcon() {
        click(editIcon);
    }

    public void clickDeleteIcon() {
        click(deleteIcon);
    }

    public void confirmDelete() {
        click(deleteConfirmButton);
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            waitForElementVisibility(successToast);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSkillAbsent(String skill) {
        By skillLocator = By.xpath("//a[text()='" + skill + "']");
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(skillLocator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
