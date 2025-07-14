package org.innodata.pageobjects.admin;

import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.By;

public class AdminDashboardPage extends BasePage {
    /* ---------- locators ---------- */
    private final By dashboardHeader = By.id("locationHeatmap");
    private final By chartDisplay = By.id("languageChart");

    public AdminDashboardPage() {} // BasePage sets driver & utilities

    /** Returns true when the dashboard header and language-chart are visible. */
    public boolean isLoaded(){
        return isElementVisible(dashboardHeader) && isElementVisible(chartDisplay);
    }

    /** Waits until both widgets finish rendering. */
    public void waitUntilWidgetsReady() {
        waitForElementVisibility(dashboardHeader);
        waitForElementVisibility(chartDisplay);
    }











}
