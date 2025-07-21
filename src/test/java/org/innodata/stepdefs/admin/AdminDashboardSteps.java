package org.innodata.stepdefs.admin;
import io.cucumber.java.en.Then;
import org.innodata.pageobjects.admin.AdminDashboardPage;
import org.testng.Assert;

public class AdminDashboardSteps {
    private final AdminDashboardPage dashboard = new AdminDashboardPage();
    /* ---------- step: verify dashboard display---------- */
    @Then("the admin dashboard should be displayed")

    public void adminDashboardShouldBeDisplayed() {
        dashboard.waitUntilWidgetsReady();
        Assert.assertTrue(dashboard.isLoaded(),
                "Admin dashboard not fully loaded: heat‑map or language chart missing."
        );
    }
}
