package org.innodata.pageobjects.freelancer;

import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.By;
import org.testng.Assert;

public class DeliverWorkPage extends BasePage {

    private enum TaskButton {
        PENDING,
        COMPLETE,
        HOLD,
        CLOSE
    }

    private final By activeTaskTab = By.id("custom-content-above-home-tab");
    private final By completedTaskTab = By.id("custom-content-above-profile-tab");
    private final By approvedTaskTab = By.id("custom-content-above-approve-tab");
    private final By invoicedTaskTab = By.id("custom-content-above-invoice-tab");
    private final By holdAndCancelledTaskTab = By.id("custom-content-above-messages-tab");

    private final By taskModal = By.xpath("(//div[@class='modal-content'])[1]");
    private final By taskDescriptionLabel = By.id("TaskDescription");
    private final By taskStatusLabel = By.id("TaskStatus");
    private final By taskRemarksTextArea = By.id("TaskRemarks");

    private By activeTaskRowRecord(String taskDescription) {
        String rowXpath = String.format("//div[@id='dvActiveTask']//div[@class='user-block'][.//small[contains(normalize-space(), 'Task Description: %s')]]", taskDescription);
        return By.xpath(rowXpath);
    }

    private By holdCancelledTaskRowRecord(String taskDescription) {
        String rowXpath = String.format("//div[@id='dvHoldTask']//div[@class='user-block'][.//small[contains(normalize-space(), 'Task Description: %s')]]", taskDescription);
        return By.xpath(rowXpath);
    }

    private By holdCancelledTaskRemarksLabel(String taskDescription) {
        String textAreaXpath = String.format("//div[@id='dvHoldTask']//div[@class='user-block']    [.//small[contains(., 'Task Description: %s')]]//small[contains(., 'Remarks')]", taskDescription);
        return By.xpath(textAreaXpath);
    }

    private By completedTaskRowRecord(String taskDescription) {
        String rowXpath = String.format("//div[@id='dvCompletedTask']//div[@class='user-block'][.//small[contains(normalize-space(), 'Task Description: %s')]]", taskDescription);
        return By.xpath(rowXpath);
    }

    private By activeTaskActiveButton(String taskDescription) {
        String buttonXpath = String.format("//div[@id='dvActiveTask']//div[@class='user-block'][.//small[contains(normalize-space(), 'Task Description: %s')]]//button[contains(@style, 'display: inline')]", taskDescription);
        return By.xpath(buttonXpath);
    }

    private By activeTaskStatusLabel(String taskDescription) {
        String labelXpath = String.format("//div[@id='dvActiveTask']//div[@class='user-block'][.//small[contains(normalize-space(), 'Task Description: %s')]]//small[contains(text(), 'Status')]", taskDescription);
        return By.xpath(labelXpath);
    }

    public void navigateToActiveTaskTab() { click(activeTaskTab); }

    public void navigateToCompletedTaskTab() { click(completedTaskTab); }

    public void navigateToApprovedTaskTab() { click(approvedTaskTab); }

    public void navigateToInvoicedTaskTab() { click(invoicedTaskTab); }

    public void navigateToHoldAndCancelledTaskTab() { click(holdAndCancelledTaskTab); }

    public void assertTaskVisible(String taskDescription, boolean isExpectedVisible) {
        if (isExpectedVisible) {
            hoverOverElement(activeTaskRowRecord(taskDescription));
            Assert.assertTrue(isElementVisible(activeTaskRowRecord(taskDescription)), "The active task row record is not present");
        } else {
            Assert.assertFalse(isElementVisible(activeTaskRowRecord(taskDescription)), "The active task row record is present");
        }
    }

    public void clickActiveTabStartButton(String taskDescription) { click(activeTaskActiveButton(taskDescription)); }

    public void assertTaskDescriptionVisible(String taskDescription) {
        hoverOverElement(taskModal);
        hoverOverElement(taskDescriptionLabel);
        Assert.assertEquals(waitForElementVisibility(taskDescriptionLabel).getText(), taskDescription, "The task description did not matched");
    }

    public void assertTaskStatus(String taskStatus) {
        hoverOverElement(taskModal);
        hoverOverElement(taskStatusLabel);
        Assert.assertEquals(waitForElementVisibility(taskStatusLabel).getText().trim(), taskStatus, "The task status did not matched");
    }

    public void assertActiveTaskStatus(String taskDescription, String expectedStatus) {
        String actualStatus = activeTaskStatus(taskDescription);
        Assert.assertTrue(actualStatus.contains(expectedStatus),
                "The active task status did not contain " + expectedStatus + ". Actual status: " + actualStatus);
    }

    public void clickTaskModalButton(String buttonName) {
        switch (TaskButton.valueOf(buttonName.toUpperCase())) {
            case PENDING:
                click(By.id("btnPending"));
                break;
            case COMPLETE:
                click(By.id("btnComplete"));
                click(By.id("confirmCompleteBtn"));
                Assert.assertTrue(successNotification(), "The success notification is not displayed after completing the task");
                break;
            case HOLD:
                click(By.id("btnHold"));
                Assert.assertTrue(successNotification(), "The success notification is not displayed after holding the task");
                break;
            case CLOSE:
                click(By.xpath("//div[@id='modal-StartJob']//button[@data-dismiss='modal' and normalize-space()='Close']"));
                break;
            default:
                throw new IllegalArgumentException("Invalid task button name: " + buttonName);
        }
    }

    public String activeTaskStatus(String taskDescription) {
        hoverOverElement(activeTaskTab);
        click(activeTaskTab);
        return waitForElementVisibility(activeTaskStatusLabel(taskDescription)).getText().trim();
    }

    public void setTaskRemarksTextArea(String remarks) {
        enterText(taskRemarksTextArea, remarks);
    }

    public void assertTaskInTheHoldTab(String taskDescription) {
        hoverOverElement(holdAndCancelledTaskTab);
        click(holdAndCancelledTaskTab);
        Assert.assertTrue(isElementVisible(holdCancelledTaskRowRecord(taskDescription)),
                "The task is not found in the hold/cancelled tab");
    }

    public void assertTaskRemarkInTheHoldCancelledTab(String taskDescription, String expectedRemark) {
        hoverOverElement(holdAndCancelledTaskTab);
        click(holdAndCancelledTaskTab);
        hoverOverElement(holdCancelledTaskRowRecord(taskDescription));
        String remarks = waitForElementVisibility(holdCancelledTaskRemarksLabel(taskDescription)).getText().trim();
        Assert.assertTrue(remarks.contains(expectedRemark),
                "The hold task remark did not contains" + expectedRemark + ". Expected: " + expectedRemark + ", Actual: " + remarks);
    }

    public void assertTaskInTheCompletedTab(String taskDescription) {
        hoverOverElement(completedTaskTab);
        click(completedTaskTab);
        Assert.assertTrue(isElementVisible(completedTaskRowRecord(taskDescription)),
                "The task is not found in the completed tab");
    }

    public void assertTaskRemarkTextArea() {
        Assert.assertTrue(isElementVisible(taskRemarksTextArea), "The text are for remark is not present");
    }
}
