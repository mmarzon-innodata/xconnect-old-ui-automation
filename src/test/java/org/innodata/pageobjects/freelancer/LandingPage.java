package org.innodata.pageobjects.freelancer;

import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.By;
import org.testng.Assert;

public class LandingPage extends BasePage {
    private final By navMenu = By.cssSelector("nav.app-header.navbar.navbar-expand.bg-body");

    public void isFreelancerLoginSuccessful() {
        Assert.assertTrue(isElementVisible(navMenu),
                "Logging in as Freelancer is not successful. The navigation menu is not visible");
    }
}
