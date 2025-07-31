package org.innodata.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.Keys;
import org.testng.Assert;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.io.File;
import java.util.List;

/**
 * Utility class for file operations and uploads
 */
public class FileUtils {
    private final WebDriver driver;
    private final WebElementUtils elementUtils;

    public FileUtils(WebDriver driver) {
        this.driver = driver;
        this.elementUtils = new WebElementUtils(driver);
    }

    public void uploadFiles(By locator, List<String> relativePathsInTarget) {
        Assert.assertNotNull(locator, "Locator cannot be null");
        verifyFilesExist(relativePathsInTarget);
        
        try {
            StringBuilder filePaths = new StringBuilder();
            for (String path : relativePathsInTarget) {
                File file = new File(TestConfigManager.getFilePath() + path);
                filePaths.append(file.getAbsolutePath()).append("\n");
            }
            
            WebElement uploadInput = elementUtils.waitForElementVisibility(locator);
            elementUtils.scrollAndFocus(uploadInput);
            uploadInput.sendKeys(filePaths.toString().trim());
        } catch (Exception e) {
            throw new RuntimeException("Failed to upload files: " + locator, e);
        }
    }

    public void verifyFilesExist(List<String> relativePathsInTarget) {
        Assert.assertNotNull(relativePathsInTarget, "File path list cannot be null");
        Assert.assertFalse(relativePathsInTarget.isEmpty(), "File path list cannot be empty");
        
        for (String path : relativePathsInTarget) {
            File file = new File(TestConfigManager.getFilePath() + path);
            Assert.assertTrue(file.exists(), "File not found: " + file.getAbsolutePath());
        }
    }

    public void enterTextByPasting(By locator, String textToPaste) {
        Assert.assertNotNull(locator, "Locator cannot be null");
        Assert.assertNotNull(textToPaste, "Text to paste cannot be null");

        try {
            // Copy text to clipboard
            StringSelection selection = new StringSelection(textToPaste);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

            // Focus and clear the element
            WebElement element = elementUtils.waitForElementVisibility(locator);
            element.clear();
            element.click();

            // Paste using Ctrl + V
            Actions actions = new Actions(driver);
            actions.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();

            System.out.println("📋 Cleared and pasted text into element: " + locator);
        } catch (Exception e) {
            throw new RuntimeException("Failed to paste text into element: " + locator, e);
        }
    }

    public boolean fileExists(String relativePath) {
        File file = new File(TestConfigManager.getFilePath() + relativePath);
        return file.exists();
    }

    public String getAbsolutePath(String relativePath) {
        File file = new File(TestConfigManager.getFilePath() + relativePath);
        return file.getAbsolutePath();
    }
}