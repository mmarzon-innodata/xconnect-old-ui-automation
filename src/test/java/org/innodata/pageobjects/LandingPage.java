package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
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

    public void navigateToMainIndex() { navigateTo(TestConfigManager.getUrl() + "/mainindex"); }

    public void navigateToResourcePool() { navigateTo(TestConfigManager.getUrl() + "/ResourcePool_V2"); }

    public void navigateToUserManagement() { navigateTo(TestConfigManager.getUrl() + "/UserManagement"); }

    public void navigateToProjectCreation() { navigateTo(TestConfigManager.getUrl() + "/ProjectCreation"); }

    public void navigateToContractApproval() { navigateTo(TestConfigManager.getUrl() + "/ContractApproval"); }

    public void navigateToContractManagement() { navigateTo(TestConfigManager.getUrl() + "/ContractManagement"); }

    public void navigateToTalentInvitation() { navigateTo(TestConfigManager.getUrl() + "/TalentInvitation"); }

    public void navigateToTaskManagement() { navigateTo(TestConfigManager.getUrl() + "/TaskManagement"); }
    public void navigateToDeliverWork() { navigateTo(TestConfigManager.getUrl() + "/DeliverWork"); }
}
