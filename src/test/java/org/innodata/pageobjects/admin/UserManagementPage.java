package org.innodata.pageobjects.admin;

import org.openqa.selenium.By;

public class UserManagementPage {
    /* ---------- Navigate to user management page locators ---------- */
    private final By adminAndReportsDropdown = By.xpath("//a[@id='contractDropdown' and normalize-space(text())='Admin & Reports']");
    private final By selectUserManagement = By.xpath("//ul[@aria-labelledby='contractDropdown']//a[normalize-space(text())='User Management']");

    /* ---------- ADD NEW USER locators ---------- */
    private final By addUserButton = By.xpath("//button[@type='button' and contains(@onclick, 'showAddNewUser') and text()='Add User']");
    private final By firstNameTextBox = By.xpath("//label[@for='FirstName']/following-sibling::input");
    private final By lastNameTextBox = By.xpath("//label[@for='LastName']/following-sibling::input");
    private final By positionTitleTextBox = By.xpath("//p[contains(., 'Position Title')]/input[@name='PositionTitle']");
    private final By usernameTextBox = By.xpath("//p[contains(., 'User Name')]/input[@name='UserName']");
    private final By passwordTextBox = By.xpath("//p[contains(., 'Password')]/input[@name='Password']");
    private final By confirmPasswordTextBox = By.xpath("//p[contains(., 'Confirm Password')]/input[@name='ConfirmPassword']");
    private final By selectUserType = By.xpath("//p[contains(., 'User Type')]/select[@name='UserType']");
    private final By chooseFileButton = By.id("userphoto1");

    /* ---------- Project Tab locators ---------- */
    private final By projectTab = By.xpath("//a[normalize-space(text())='Projects' and @role='tab']");
    private final By searchProject = By.id("projectSearch");
    private final By selectAllProject = By.id("selectAllProjects");
    private final By saveUserButton = By.xpath("//div[@class='modal-footer']//button[@type='submit' and text()='Save']");




}
