package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.regex.Pattern;

public class UploadCVPage extends BasePage {

    public UploadCVPage(WebDriver driver) {
        super(driver);
    }

    private final By uploadCvLink = By.xpath("//a[contains(text(),'Upload your CV to fill-in the information')]");
    private final By cvInput = By.id("PDFFile");
    private final By uploadButton = By.xpath("//form[@id='muploadForm']//button[@type='button' and text()='Upload']");
    private final By highlightedFields = By.cssSelector(".form-control.highlight");
    private final By successToast = By.cssSelector(".toast-success");

    public void navigateToProfilePage() {
        driver.get(TestConfigManager.getUrl() + "/UserProfile");
    }

    public void openUploadCVModal() {
        click(uploadCvLink);
    }

    public void uploadCV(String filePath) {
        typeFile(cvInput, filePath);
    }

    public void clickUploadButton() {
        click(uploadButton);
    }
    public boolean isUploadSuccessDisplayed() {
        try {
            // Wait for the upload to complete (Uploaded ... of ... text)
            wait.withTimeout(Duration.ofSeconds(50))
                    .until(ExpectedConditions.textMatches(By.id("loaded_n_total"), Pattern.compile("Uploaded \\d+ bytes of \\d+")));

            waitForElementVisibility(successToast);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAnyFieldPopulated() {
        return isElementPresent(By.id("FirstName")) || isElementPresent(By.id("LastName"));
    }

    public boolean areFieldsHighlighted() {
        return driver.findElements(highlightedFields).size() > 0;
    }
}
