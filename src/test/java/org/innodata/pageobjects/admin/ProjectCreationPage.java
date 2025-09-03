package org.innodata.pageobjects.admin;

import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.By;
import org.testng.Assert;

public class ProjectCreationPage extends BasePage {
    /* ---------- locators ---------- */
    private final By selectProjectCreationtDropdown = By.xpath("//a[@id='contractDropdown' and contains(., 'Task & Projects')]");
    private final By clickProjectCreation = By.xpath("//a[contains(@href, 'ProjectCreation') and text()='Project Creation']");
    private final By newProjectButton = By.xpath("//button[@onclick='showAddNewProject()']");
    private final By updateButtons = By.xpath("//tbody[@id='ActiveProject']//button[text()='Update']");
    private final By deleteButtons = By.xpath("//tbody[@id='ActiveProject']//button[text()='Delete']");
    private final By projectCodeTextBox = By.id("ProjectCode");
    private final By projectNameTextBox = By.id("ProjectName");
    private final By descriptionTextBox = By.id("ProjectDescription");
    private final By projectManagerTextBox = By.id("ProjectManager");
    private final By clientNameTextBox = By.id("ClientName");
    private final By deliveryUnitTextBox = By.id("DeliveryUnit");
    private final By buHeadTextBox = By.id("BU_Head");
    private final By approverNameDropdown = By.id("txtApprover");
    private final By levelDisplay = By.xpath("//*[@id=\"txtApproverLevel\"]");
    private final By addButton = By.xpath("//*[@id=\"custom-content-Approver\"]/p[2]/button");
    private final By saveButton = By.xpath("//*[@id=\"modal-Project\"]/div/div/div[3]/button[2]");
    private final By searchBar = By.id("searchInput");
    private final By confirmDeleteBtn =
            By.xpath("//*[@id='mdl-DeleteProject']//button[contains(@class,'btn-danger') and normalize-space()='Delete']");
    private final By spinnerDiv = By.id("projectTable_processing");
    private final By successToast = By.cssSelector(".toast-success");


    public void navigateToProjectCreationPage(){
        click(selectProjectCreationtDropdown);
        click(clickProjectCreation);
    }

    /* ---------- Project Info ---------- */

    public void iclickOnNewProjectCreationBtn(){ click(newProjectButton); }

    public void fillProjectDetails(String projectCode, String projectName, String projectDescription,
                                   String projectManager, String clientName, String deliveryUnit,
                                   String bUHead){
        enterText(projectCodeTextBox, projectCode);
        enterText(projectNameTextBox, projectName);
        enterText(descriptionTextBox, projectDescription);
        enterText(projectManagerTextBox,projectManager);
        enterText(clientNameTextBox, clientName);
        enterText(deliveryUnitTextBox, deliveryUnit);
        enterText(buHeadTextBox, bUHead);

    }

    public void chooseApprover(String approverName) {
        selectDropdownByVisibleText(approverNameDropdown, approverName);
    }

    public void iClickOnAddButton(){ click(addButton); }

    //Returns true if level and approver name is displayed
    public boolean approverRowIsVisible(int level, String approverName) {
        String xpath = String.format(
                "//*[@id='dvApprover']/tr[td[1][normalize-space()='%d'] " +
                        "and td[2][normalize-space()='%s']]", level, approverName);
        return isElementVisible(By.xpath(xpath));
    }


    //reads the current level
    public int getCurrentApproverLevel() {
        String value = waitForElementVisibility(levelDisplay).getAttribute("value");
        return Integer.parseInt(value.trim());
    }

    public void addApproverAndValidate(String approverName) {

        int levelBefore = getCurrentApproverLevel();

        chooseApprover(approverName);
        iClickOnAddButton();

        Assert.assertTrue(approverRowIsVisible(levelBefore, approverName),
                "Approver row not visible: Level " + levelBefore + " / " + approverName);

        int levelAfter = getCurrentApproverLevel();            // should be +1
        Assert.assertEquals(levelAfter, levelBefore + 1,
                "Level did not increment after adding approver.");
    }


    public void clickSaveButton() { click(saveButton); }

    public boolean saveWasSuccessful() { return successNotification(); }

    public void waitSuccessNotificationNotPresent() { waitForElementInvisibility(successToast); }

    public boolean duplicateErrorMessage(){ return errorNotification(); }

    public void searchProject(String code) {
        enterTextJSThenPressEnter(searchBar, code);
        waitForElementInvisibility(spinnerDiv);
    }

    public void clickUpdateButton(String projectCode){
        waitForElementInvisibility(spinnerDiv);

        String updateButtonXpath = String.format("//tr[td[text()='%s']]//button[contains(@onclick, 'showUpdateModal')]", projectCode);

        try {
            if (isElementVisible(By.xpath(updateButtonXpath))) {
                click(By.xpath(updateButtonXpath));
            } else {
                Assert.fail("Searching the project and then update is unstable");
            }
        } catch (Exception e) {
            Assert.fail(String.format("Error on clicking the Update button given the project code '%s'", projectCode));
        }
    }

    public void updateProjectCodeDetails(String projectName, String projectDescription,
                                         String projectManager, String clientName, String deliveryUnit,
                                         String bUHead){
        enterText(projectNameTextBox, projectName);
        enterText(descriptionTextBox, projectDescription);
        enterText(projectManagerTextBox,projectManager);
        enterText(clientNameTextBox, clientName);
        enterText(deliveryUnitTextBox, deliveryUnit);
        enterText(buHeadTextBox, bUHead);
    }

    public boolean rowMatches(String code,
                              String projectName,
                              String projectDescription,
                              String clientName,
                              String deliveryUnit,
                              String bUHead,
                              String projectManager) {

        String xp = String.format(
                "//tbody[@id='ActiveProject']//tr"
                        + "[td[1][normalize-space()='%s']"
                        + " and td[2][normalize-space()=\"%s\"]"
                        + " and td[3][normalize-space()=\"%s\"]"
                        + " and td[4][normalize-space()=\"%s\"]"
                        + " and td[5][normalize-space()=\"%s\"]"
                        + " and td[6][normalize-space()=\"%s\"]"
                        + " and td[7][normalize-space()=\"%s\"]]",
                code, projectName, projectDescription,
                clientName, deliveryUnit, bUHead, projectManager);

        return isElementVisible(By.xpath(xp));
    }

    //Returns all visible text of the grid row
    public String getRowText(String code) {
        By rowLoc = By.xpath(
                "//tbody[@id='ActiveProject']//tr[td[1][normalize-space()='" + code + "']]");
        return waitForElementVisibility(rowLoc).getText();
    }

    public void waitUntilRowAppears(String projectCode) {
        By rowLocator = By.xpath(
                "//tbody[@id='ActiveProject']//tr[td[normalize-space()='" + projectCode + "']]");
        waitForElementVisibility(rowLocator);   // ← already in BasePage
    }

    public void deleteProjectByCode(String projectCode) {
        waitForElementInvisibility(spinnerDiv);
        try {
            click(By.xpath(String.format("//tr[td[text()='SQA01']]//button[contains(@onclick, 'showDeleteModal')]", projectCode))); // click "Delete" button in the row
            click(By.xpath("//button[@onclick='DeleteProject()' and text()='Delete']"));   // click "Delete" in modal
        } catch (Exception e) {
            Assert.fail(String.format("Error deleting the project name '%s'", projectCode));
        }
    }

    public boolean isProjectRowPresent(String code) {
        By row = By.xpath(String.format("//tbody[@id='ActiveProject']//tr[td[contains(normalize-space(),'%s')]]", code));
        return isElementVisible(row);
    }

    public boolean isProjectRowAbsent(String code) {
        By row = By.xpath(
                "//tbody[@id='ActiveProject']//tr[td[1][normalize-space()='" + code + "']]");
        try {
            waitForElementInvisibility(row);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void assertProjectCreationNavigationIsDisplayed(boolean isExpectedVisible) {
        hoverOverElement(selectProjectCreationtDropdown);
        click(selectProjectCreationtDropdown);
        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(clickProjectCreation), "Project Creation navigation link should be visible.");
        } else {
            Assert.assertFalse(isElementVisible(clickProjectCreation), "Project Creation navigation link should not be visible.");
        }
    }

    public void assertNewProjectButtonIsDisplayed(boolean isExpectedVisible) {
        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(newProjectButton), "New Project button should be visible.");
        } else {
            Assert.assertFalse(isElementVisible(newProjectButton), "New Project button should not be visible.");
        }
    }

    public void assertUpdateButtonsIsDisplayed(boolean isExpectedVisible) {
        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(updateButtons), "Update buttons should be visible.");
        } else {
            Assert.assertFalse(isElementVisible(updateButtons), "Update buttons should not be visible.");
        }
    }

    public void assertDeleteButtonsIsDisplayed(boolean isExpectedVisible) {
        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(deleteButtons), "Delete buttons should be visible.");
        } else {
            Assert.assertFalse(isElementVisible(deleteButtons), "Delete buttons should not be visible.");
        }
    }
}
