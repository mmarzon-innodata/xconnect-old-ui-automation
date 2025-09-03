package org.innodata.pageobjects.admin;

import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class TaskManagementPage extends BasePage {

    private final By taskAndProjectMainNav = By.xpath("(//a[@id='contractDropdown'])[1]");
    private final By taskSubNav = By.xpath("//li[contains(@class, 'nav-item') and contains(@style, 'display:inline')]/a[contains(@href, 'TaskManagement')]");

    private final By createTaskButton = By.xpath("//button[@onclick='showAddTask()']");
    private final By createTaskModal = By.xpath("(//div[@class='modal-content'])[2]");
    private final By addNewTaskModal = By.xpath("//div[@class='modal fade show' and @id='modal-Task' and contains(@style, 'display: block;')]//div[@class='modal-content']");

    private final By projectCodeSelect = By.xpath("//select[@id='projectSelect' and @name='ProjectId']");
    private final By jobCodeSelect = By.xpath("//select[@id='jobSelect' and @name='JobId']");
    private final By taskDescriptionTextArea = By.name("TaskDescription");
    private final By createTaskSaveButton = By.xpath("(//button[text()='Save'])[2]");
    private final By successfulTaskMessage = By.xpath("//div[contains(text(), 'task(s) added successfully')]");

    private final By forPaymentVerificationTab = By.id("custom-content-above-payment-tab");
    private final By viewInvoiceButton = By.xpath("//button[@class='btn btn-primary pull-right' and text()='View Invoice']");

    private final By completedTab = By.xpath("(//a[@id='custom-content-above-profile-tab'])[1]");
    private final By completedApproveButton = By.id("approveSelectedBtn");
    private final By forPaymentVerificationApproveButton = By.xpath("//div[@id='custom-content-above-payment']//button[text()='Approve' and @style='display:inline;']");

    private By selectFreelancer(String freelancerName) {
        String checkboxXpath = String.format("//div[@id='freelancerCheckboxContainer']//label[normalize-space()='%s']/preceding-sibling::input[@type='checkbox']", freelancerName);
        return By.xpath(checkboxXpath);
    }

    public void taskNavigationVisible(boolean isExpectedVisible) {
        hoverOverElement(taskAndProjectMainNav);
        click(taskAndProjectMainNav);

        if (isExpectedVisible) {
            hoverOverElement(taskSubNav);
            Assert.assertTrue(isElementVisible(taskSubNav), "The task navigation menu is not present");
        } else {
            Assert.assertFalse(isElementVisible(taskSubNav), "The task navigation menu is present");
        }
    }

    public void createTaskClickable(boolean isExpectedClickable) {
        if (isExpectedClickable) {
            hoverOverElement(createTaskButton);
            click(createTaskButton);
            Assert.assertTrue(isElementVisible(addNewTaskModal), "The add new task modal is not present");
        } else {
            Assert.assertFalse(isElementVisible(createTaskButton), "The create task button is visible");
        }
    }

    public void viewInvoiceButtonVisible(boolean isExpectedVisible) {
        hoverOverElement(forPaymentVerificationTab);
        click(forPaymentVerificationTab);

        if (isExpectedVisible) {
            hoverOverElement(viewInvoiceButton);
            Assert.assertTrue(isElementVisible(viewInvoiceButton), "The view invoice button is not present");
        } else {
            Assert.assertFalse(isElementVisible(viewInvoiceButton), "The view invoice button is present");
        }
    }

    public void completedApproveButtonVisible(boolean isExpectedVisible) {
        hoverOverElement(completedTab);
        click(completedTab);

        if (isExpectedVisible) {
            hoverOverElement(completedApproveButton);
            Assert.assertTrue(isElementVisible(completedApproveButton), "The approve button of completed tab is not present");
        } else {
            Assert.assertFalse(isElementVisible(completedApproveButton), "The approved button of completed tab is present");
        }
    }

    public void forPaymentVerificationApproveButtonVisible(boolean isExpectedVisible) {
        hoverOverElement(forPaymentVerificationTab);
        click(forPaymentVerificationTab);

        if (isExpectedVisible) {
            hoverOverElement(forPaymentVerificationApproveButton);
            Assert.assertTrue(isElementVisible(forPaymentVerificationApproveButton),
                    "The approve button of for payment verification tab is not present");
        } else {
            Assert.assertFalse(isElementVisible(forPaymentVerificationApproveButton),
                    "The approve button of for payment verification is present");
        }
    }

    public void setCreateTask(String projectCode, String jobName, String taskDescription, String freelancerName) throws InterruptedException {
        hoverOverElement(createTaskButton);
        click(createTaskButton);

        selectDropdownByTextWithinLocator(projectCodeSelect, projectCode);
        selectDropdownByTextWithinLocator(jobCodeSelect, jobName);
        enterText(taskDescriptionTextArea, taskDescription);

        selectNativeDropdownByVisibleText(projectCodeSelect, projectCode);
        selectDropdownByTextWithinLocator(jobCodeSelect, jobName);
        Thread.sleep(500);

        Assert.assertTrue(isElementVisible(By.xpath("//div[@id='freelancerCheckboxContainer']//div")),
                String.format("There is no active contract, given the Project Code: %s and Job Name: %s", projectCode, jobName));

        click(selectFreelancer(freelancerName));

        click(createTaskSaveButton);
        Assert.assertTrue(successNotification(), "The success message is not present");
    }

}
