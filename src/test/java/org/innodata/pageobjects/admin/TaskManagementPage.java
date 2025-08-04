package org.innodata.pageobjects.admin;

import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.By;
import org.testng.Assert;

public class TaskManagementPage extends BasePage {

    private final By taskAndProjectMainNav = By.xpath("(//a[@id='contractDropdown'])[1]");
    private final By taskSubNav = By.xpath("//li[contains(@class, 'nav-item') and contains(@style, 'display:inline')]/a[contains(@href, 'TaskManagement')]");

    private final By createTaskButton = By.xpath("//buton[@onclick='showAddTask()']");
    private final By addNewTaskModal = By.xpath("//div[@class='modal fade show' and @id='modal-Task' and contains(@style, 'display: block;')]//div[@class='modal-content']");

    private final By forPaymentVerificationTab = By.id("custom-content-above-payment-tab");
    private final By viewInvoiceButton = By.xpath("//button[@class='btn btn-primary pull-right' and text()='View Invoice']");

    private final By completedTab = By.xpath("(//a[@id='custom-content-above-profile-tab'])[1]");
    private final By completedApproveButton = By.id("approveSelectedBtn");
    private final By forPaymentVerificationApproveButton = By.xpath("(//button[@class='btn btn-success pull-right' and text()='Approve'])[2]");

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
            hoverOverElement(forPaymentVerificationApproveButton);
            Assert.assertFalse(isElementVisible(forPaymentVerificationApproveButton),
                    "The approve button of for payment verification is present");
        }
    }

}
