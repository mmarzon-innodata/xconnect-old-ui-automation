package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;

public class SeePublicViewPage extends BasePage {

    public SeePublicViewPage(WebDriver driver) {
        super(driver);
    }

    private final By seePublicViewBtn = By.xpath("//a[contains(text(),'See public view')]");

    private final By profileName = By.xpath("//h3[@class='profile-username text-center']");
    private final By positionLocation = By.xpath("//p[@class='text-muted text-center']/span[@id='dpPositionTitle']");

    private final By scheduleLabel = By.xpath("//strong[contains(., 'Schedule')]");
    private final By locationLabel = By.xpath("//strong[contains(., 'Location')]");
    private final By languageKnownLabel = By.xpath("//strong[contains(., 'Language Known')]");
    private final By projectAssignmentLabel = By.xpath("//strong[contains(., 'Project Assignment')]");
    private final By loggedInInfoLabel = By.xpath("//strong[contains(., 'Logged-in Information')]");

    private final By skillsSection = By.xpath("//h3[text()='Skills']");
    private final By educationSection = By.xpath("//h3[text()='Education']");
    private final By employmentHistorySection = By.xpath("//h3[text()='Employment History']");
    private final By assessmentSection = By.xpath("//h3[text()='Assessment']");

    public void navigateToProfilePage() {
        driver.get(TestConfigManager.getUrl() + "/UserProfile");
    }

    public void clickSeePublicView() {
        click(seePublicViewBtn);
    }

    public void switchToPublicViewTab() {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        if (tabs.size() > 1) {
            driver.switchTo().window(tabs.get(1));
        }
    }

    public boolean isPublicProfileVisible() {
        return isElementPresent(profileName) && isElementPresent(positionLocation);
    }

    public boolean areAllExpectedSectionsVisible() {
        return isElementPresent(scheduleLabel)
                && isElementPresent(locationLabel)
                && isElementPresent(languageKnownLabel)
                && isElementPresent(projectAssignmentLabel)
                && isElementPresent(loggedInInfoLabel)
                && isElementPresent(skillsSection)
                && isElementPresent(educationSection)
                && isElementPresent(employmentHistorySection)
                && isElementPresent(assessmentSection);
    }
}
