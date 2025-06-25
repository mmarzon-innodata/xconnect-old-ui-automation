package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class ProfileOverviewPage extends BasePage{
    private final By editProfileOverviewBtn = By.xpath("/html/body/div/main/div[2]/div[1]/div/section/div/div/div[1]/div[2]/div[2]/strong[1]/i[2]");
    private final By descriptionTextbox = By.id("uProfileOverview");
    private final By updateBtn = By.xpath("//*[@id=\"modal-ProfileOverview\"]/div/div/div[3]/button[2]");
    private final By successNotif = By.cssSelector("div.toast.toast-success > div.toast-message");
    private final By descriptionDisplay = By.id("dpProfileOverview");


    public ProfileOverviewPage(WebDriver driver) { super(driver);}

    public void navigateToUserProfile(){
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");
    }

    public void iClickOnEditProfileOverviewBtn(){ click(editProfileOverviewBtn); }

    public void inputDescription(String description){
        enterText(descriptionTextbox, description);
    }

    public void iClickUpdateBtn(){ click(updateBtn); }

    public void verifySuccessNotifDisplay() {
        try {
            Thread.sleep(1000);
            WebElement toast = waitForElementVisibility(successNotif);
            System.out.println("Toast Message: " + toast.getText());
            Assert.assertTrue(toast.isDisplayed(), "Success notification was not displayed");
        } catch (Exception e) {
            Assert.fail("Success message did not appear. Exception: " + e.getMessage());
        }
    }

    public void verifyAddedProfileOverview(String expectedDescription){
        try {
            WebElement overview = waitForElementVisibility(descriptionDisplay);
            String actualDescription = overview.getText().trim();
            System.out.println("Displayed Profile Overview: " + actualDescription);
            Assert.assertEquals(actualDescription, expectedDescription, "Profile overview description did not match.");
        } catch (Exception e) {
            Assert.fail("Failed to verify added profile overview. Exception: " + e.getMessage());
        }
    }

    public void updateProfileOverview(String description){ enterText(descriptionTextbox, description);
    }

    public void isProfileOverviewUpdated(String expectedDescription) {
        try {
            waitForElementVisibility(descriptionDisplay);
            String actualDescription = driver.findElement(descriptionDisplay).getText().trim();
            System.out.println("Found profile overview description: '" + actualDescription + "'");

            if (!actualDescription.equals(expectedDescription)) {
                Thread.sleep(1000);
                actualDescription = driver.findElement(descriptionDisplay).getText().trim();
                System.out.println("Rechecked profile overview description: '" + actualDescription + "'");
            }

            Assert.assertEquals(actualDescription, expectedDescription, "Profile overview description did not update correctly.");
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Updated profile overview description was not found on the page. Exception: " + e.getMessage());
        }
    }


}


