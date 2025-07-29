package org.innodata.pageobjects.admin;

import org.openqa.selenium.By;

public class TaskManagementPage {
    /* ---------- CREATE TASK locators ---------- */
    private final By createTaskButton = By.xpath("//button[text()='Create Task']");
    private final By selectProjectCode = By.id("projectSelect");
    private final By selectJob = By.id("jobSelect");
    private final By taskDescriptionTextBox = By.xpath("//textarea[@name='TaskDescription']");
    private final By assignedToCheckBox = By.id("freelancerCheckboxContainer");
    private final By saveTaskButton = By.xpath("//button[@type='submit' and text()='Save']");

    /* ---------- QUEUE TAB locators ---------- */
    private final By assignedToDisplay = By.xpath("//tbody[@id='ActiveTask']/tr/td[5]/text()[normalize-space()]");
    private final By searchTask = By.xpath("searchInput");

    /* ---------- COMPLETED TAB locators ---------- */
    private final By completedTab = By.xpath("//a[@role='tab' and contains(@href, '#custom-content-above-profile') and text()='Completed']");

    /* ---------- FOR PAYMENT TAB locators ---------- */
    private final By approveButton = By.xpath("//div[@id='custom-content-above-payment']//button[text()='Approve']");
    private final By viewInvoiceButton = By.xpath("//div[@id='custom-content-above-payment']//button[text()='View Invoice']");
    private final By viewTimesheetButton = By.xpath("//div[@id='custom-content-above-payment']//button[text()='View Timesheet']");

    /* ---------- FILTER JOB locators and Training Materials---------- */
    private final By filterByProjectDropdown= By.id("suffix");
    private final By uploadMaterialButton = By.xpath("//div[contains(@class,'accordion-body')]//button[contains(text(),'Upload Material')]");

}
