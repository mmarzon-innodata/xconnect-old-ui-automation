package org.innodata.pageobjects.admin;

import org.innodata.pageobjects.BasePage;
import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class UserManagementPage extends BasePage {
    // Nav locators
    private final By adminAndReportsMainNav = By.xpath("//li//a[contains(text(), 'Admin & Reports')]");
    private final By userManagementSubNav = By.xpath("//li//a[contains(text(), 'User Management')]");

    // Inputs and Buttons and navigation
    private final By searchBarInput = By.xpath("//input[@placeholder='Search for User']");
    private final By accessRightsTab = By.xpath("//li[@class='nav-item'][a[text()='Access Rights']]");
    private final By userStatusSelect = By.cssSelector("select#Status");
    private final By saveButton = By.xpath("(//button[@class='btn btn-primary'])[2]");
    private final By projectsTabLi = By.xpath("//a[@id='custom-content-above-home-tab']");

    // modals and messages locators
    private final By updateUserModalDiv = By.xpath("//div[@id='modal-User']//div[@class='modal-content']");
    private final By successOnSaveNotification = By.cssSelector(".toast-success");
    private final By projectsCheckboxLoadingDiv = By.xpath("//div[@id='projectCheckboxes' and normalize-space()='Loading projects...']");

    // projects access locators
    private final By selectAllProjectsInput = By.id("selectAllProjects");

    // access rights locators
    private final By jobManagementAccessRightsInput = By.xpath("//input[@value='JobManagement']");

    private By updateButton(String email) {
        String updateBtnXpath = String.format("//button[contains(@onclick, '%s') and contains(text(), 'Update')]", email);
        return By.xpath(updateBtnXpath);
    }

    private By setAsInactiveButton(String email) {
        String userId = getTheUserId(email);
        String setAsInactiveBtn = String.format("//button[@onclick='showStatusModal(\"%s\")']", userId);
        return By.xpath(setAsInactiveBtn);
    }

    private By accessRightsCheckBox(String accessName) {
        String accessRightCheckBox = String.format("//input[@type='checkbox' and contains(normalize-space(@value), '%s')]", accessName);
        return By.xpath(accessRightCheckBox);
    }

    private String getTheUserId(String email) {
        WebElement updateBtn = waitForElementVisibility(updateButton(email));
        String onclickValue = updateBtn.getAttribute("onclick");

        return onclickValue.replaceAll(".*?,\\s*['\"]?(\\d+)['\"]?\\s*\\)$", "$1");
    }

    private void setAccessRights(List<String> accessNames, boolean check) {
        selectDropdownByVisibleText(userStatusSelect, "Active");
        checkSelectAllProjects();
        click(accessRightsTab);

        for (String accessName : accessNames) {
            WebElement element = waitForElementVisibility(accessRightsCheckBox(accessName));
            boolean isChecked = element.isSelected();

            if (check && !isChecked) {
                element.click();
            } else if (!check && isChecked) {
                element.click();
            }
        }

        click(saveButton);
    }

    private void setAccessRight(String accessName) {
        selectDropdownByVisibleText(userStatusSelect, "Active");
        checkSelectAllProjects();
        click(accessRightsTab);

        WebElement element = waitForElementVisibility(accessRightsCheckBox(accessName));
        boolean isChecked = element.isSelected();

        // If checked: click twice to force toggle (unchecked -> checked again)
        // If not checked: click once to check it
        int clickCount = isChecked ? 2 : 1;

        for (int i = 0; i < clickCount; i++) {
            element.click();
        }
        click(saveButton);
    }

    private void checkSelectAllProjects() {
        click(projectsTabLi);
        waitForElementInvisibility(projectsCheckboxLoadingDiv);

        WebElement element = waitForElementVisibility(selectAllProjectsInput);
        boolean isChecked = element.isSelected();

        int clickCount = isChecked ? 2 : 1;

        for (int i = 0; i < clickCount; i++) {
            element.click();
        }
    }


    public void navigateToTheUserManagement() {
        navigateTo(TestConfigManager.getUrl() + "/UserManagement");
    }

    public void clickUpdateButton(String email) {
        By updateButtonElement = updateButton(email);
        hoverOverElement(updateButtonElement);
        click(updateButtonElement);
    }

    public void setSearchBarInput(String email) {
        enterTextJSThenPressEnter(searchBarInput, email);
    }

    public void checkAccessRights(List<String> accessNames) {
        setAccessRights(accessNames, true);
    }

    public void uncheckAccessRights(List<String> accessNames) {
        setAccessRights(accessNames, false);
    }

    public void checkAccessRight(String accessName) {
        setAccessRight(accessName);
    }

    public void waitForSuccessMessageInvisible() { waitForElementInvisibility(successOnSaveNotification); }

    public boolean successOnSaveIsVisible() { return isElementVisible(successOnSaveNotification); }

}
