package org.innodata.pageobjects.admin;

import org.innodata.pageobjects.BasePage;
import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.Collections;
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
    private final By addUserButton = By.xpath("//button[@onclick='showAddNewUser()']");
    private final By updateButtons = By.xpath("//button[contains(@onclick, 'showUpdateModal(')]");
    private final By setAsInactiveButtons = By.xpath("//button[contains(@onclick, 'showStatusModal(')]");
    private final By firstNameInput = By.id("FirstName");
    private final By lastNameInput = By.id("LastName");
    private final By positionTitleInput = By.id("PositionTitle");
    private final By emailAddressInput = By.id("UserName");
    private final By passwordInput = By.id("Password");
    private final By confirmPasswordInput = By.id("ConfirmPassword");
    private final By userTypeSelect = By.id("UserType");
    private final By uploadPhoto = By.id("userphoto1");
    private final By addUserSaveButton = By.xpath("//button[@type='submit'  and text()='Save']");

    // modals and messages locators
    private final By updateUserModalDiv = By.xpath("//div[@id='modal-User']//div[@class='modal-content']");
    private final By successOnSaveNotification = By.cssSelector(".toast-success");
    private final By projectsCheckboxLoadingDiv = By.xpath("//div[@id='projectCheckboxes' and normalize-space()='Loading projects...']");
    private final By addUserModal = By.xpath("//div[@id='modal-User']//div[@class='modal-body']");

    // projects access locators
    private final By selectAllProjectsInput = By.id("selectAllProjects");

    // access rights locators
    private final By jobManagementAccessRightsInput = By.xpath("//input[@value='JobManagement']");

    private By updateButton(String email) {
        String updateBtnXpath = String.format("//tr[td[normalize-space()='%s']]//button[contains(text(), 'Update')]", email);
        return By.xpath(updateBtnXpath);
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

    public void clickUpdateButton(String email) {
        jsClick(updateButton(email));
    }

    public void setSearchBarInput(String email) { enterTextJSThenPressEnter(searchBarInput, email); }

    public void checkAccessRights(List<String> accessNames) { setAccessRights(accessNames, true); }

    public void uncheckAccessRights(List<String> accessNames) { setAccessRights(accessNames, false); }

    public void checkAccessRight(String accessName) { setAccessRight(accessName); }

    public void waitForSuccessMessageInvisible() { waitForElementInvisibility(successOnSaveNotification); }

    public boolean successOnSaveIsVisible() { return isElementVisible(successOnSaveNotification); }

    public void userManagementNavigationVisible(boolean isExpectedVisible) {
        hoverOverElement(adminAndReportsMainNav);
        click(adminAndReportsMainNav);

        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(userManagementSubNav), "The user management navigation menu is not present");
        } else {
            Assert.assertFalse(isElementVisible(userManagementSubNav), "The user management navigation menu is present");
        }
    }

    public void addUserButtonVisible(boolean isExpectedVisible) {
        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(addUserButton), "The user management add user button is not present");
            hoverOverElement(addUserButton);
        } else {
            Assert.assertFalse(isElementVisible(addUserButton), "The user management add user button is present");
        }
    }

    public void updateButtonVisible(boolean isExpectedVisible) {
        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(updateButtons), "The user management update buttons are not present");
        } else {
            Assert.assertFalse(isElementVisible(updateButtons), "The user management update buttons are present");
        }
    }

    public void setAsInactiveButtonVisible(boolean isExpectedVisible) {
        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(setAsInactiveButtons), "The user management set as inactive buttons are not present");
        } else {
            Assert.assertFalse(isElementVisible(setAsInactiveButtons), "The user management set as inactive buttons are present");
        }
    }

    public void clickAddUserButton() {
        click(addUserButton);
        Assert.assertTrue(isElementVisible(addUserModal), "The add user modal dialog is not present");
    }

    public void setAddUserInformation(String firstName,String lastName, String positionTitle,
                                      String emailAddress, String password, String userType, String photo) {
        enterText(firstNameInput, firstName);
        enterText(lastNameInput, lastName);
        enterText(positionTitleInput, positionTitle);
        enterText(emailAddressInput, emailAddress);
        enterText(passwordInput, password);
        enterText(confirmPasswordInput, password);
        selectDropdownByVisibleText(userTypeSelect, userType);
        uploadFiles(uploadPhoto, Collections.singletonList(photo));
        waitForElementInvisibility(projectsCheckboxLoadingDiv);

        click(addUserSaveButton);
    }
}
