package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UploadProfilePicPage extends BasePage {

    public UploadProfilePicPage(WebDriver driver) {
        super(driver);
    }

    private final By profilePic = By.id("FreelancerPhoto");
    private final By photoInput = By.id("photo");
    private final By uploadButton = By.xpath("//form[@id='uploadForm']//button[@type='submit']");

    public void navigateToProfilePage(){
        driver.get(TestConfigManager.getUrl() + "/UserProfile");
    }
    public void openUploadPhotoModal() {
        click(profilePic);
    }

    public void uploadPhoto(String imagePath) {
        typeFile(photoInput, imagePath);
    }

    public void clickUpload() {
        click(uploadButton);
    }

    public boolean isProfilePicDisplayed() {
        return isElementPresent(profilePic) && getAttribute(profilePic, "src").contains(".png");
    }

    public String getProfilePicSrc() {
        return getAttribute(profilePic, "src");
    }
}
