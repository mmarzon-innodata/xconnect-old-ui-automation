package org.innodata.pageobjects;

import org.openqa.selenium.By;
import org.testng.Assert;

public class LandingPage extends BasePage {
    private final By freelancerHeaderNav = By.cssSelector("nav.app-header.navbar.navbar-expand.bg-body");
    private final By adminDashboardGridDiv = By.cssSelector("div.dashboard-grid");

    public void isFreelancerLoginSuccessful() {
        Assert.assertTrue(isElementVisible(freelancerHeaderNav),
                "Cannot verify logging in with freelancer. The header navigation menu is not visible");
    }

    public void isAdminLoginSuccessful() {
        Assert.assertTrue(isElementVisible(adminDashboardGridDiv),
                "Cannot verify logging in with admin. The dashboard grid is not present");
    }
}
