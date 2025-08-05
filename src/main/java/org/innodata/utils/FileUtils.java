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
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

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

    public String getLatestDownloadedFileName(String prefix, String extension) {
        String userHome = System.getProperty("user.home");
        File downloadDir = new File(userHome + File.separator + "Downloads");

        File[] matchingFiles = downloadDir.listFiles((dir, name) ->
                name.startsWith(prefix) && name.endsWith(extension)
        );

        Assert.assertNotNull(matchingFiles, "Download directory not found or unreadable");
        Assert.assertTrue(matchingFiles.length > 0,
                "No file starting with '" + prefix + "' and ending with '" + extension + "' found in: " + downloadDir.getAbsolutePath());

        File latestFile = Arrays.stream(matchingFiles)
                .max(Comparator.comparingLong(File::lastModified))
                .orElseThrow(() -> new AssertionError("Failed to identify the latest downloaded file."));

        return latestFile.getName();
    }

    public void assertDownloadedFileContainsTexts(String expectedPrefix, List<String> expectedTexts, String extension) {
        String userHome = System.getProperty("user.home");
        File downloadDir = new File(userHome + File.separator + "Downloads");

        File[] matchingFiles = downloadDir.listFiles((dir, name) ->
                name.startsWith(expectedPrefix) && name.endsWith(extension)
        );

        Assert.assertNotNull(matchingFiles, "Download directory not found or unreadable");
        Assert.assertTrue(matchingFiles.length > 0,
                "No matching file starting with '" + expectedPrefix + "' and ending with '" + extension + "' found in: " + downloadDir.getAbsolutePath());

        File latestFile = Arrays.stream(matchingFiles)
                .max(Comparator.comparingLong(File::lastModified))
                .orElseThrow(() -> new AssertionError("Failed to identify latest downloaded file."));

        try (Scanner scanner = new Scanner(latestFile)) {
            String content = scanner.useDelimiter("\\A").hasNext() ? scanner.next() : "";

            for (String expected : expectedTexts) {
                Assert.assertTrue(content.contains(expected),
                        "Expected text not found in file: \"" + expected + "\"");
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to read file: " + latestFile.getAbsolutePath(), e);
        }

        System.out.println("✅ Verified all expected texts exist in downloaded file.");
    }
}