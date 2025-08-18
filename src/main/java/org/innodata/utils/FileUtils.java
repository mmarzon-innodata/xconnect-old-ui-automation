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
import java.io.FileNotFoundException;
import java.util.*;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.util.List;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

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

            System.out.println("Cleared and pasted text into element: " + locator);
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

    public void assertDownloadedExcelContainsTexts(String expectedPrefix, List<String> expectedTexts, String extension) {
        String userHome = System.getProperty("user.home");
        File downloadDir = new File(userHome + File.separator + "Downloads");

        // Find latest file with prefix + extension
        File latestFile = Arrays.stream(downloadDir.listFiles())
                .filter(file -> file.getName().startsWith(expectedPrefix) && file.getName().endsWith(extension))
                .max(Comparator.comparingLong(File::lastModified))
                .orElseThrow(() -> new RuntimeException("No downloaded file found with prefix: " + expectedPrefix + " and extension: " + extension));

        try (FileInputStream fis = new FileInputStream(latestFile);
             Workbook workbook = new XSSFWorkbook(fis)) {

            StringBuilder allText = new StringBuilder();
            DataFormatter formatter = new DataFormatter();

            // Loop through all sheets
            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                Sheet sheet = workbook.getSheetAt(i);

                for (Row row : sheet) {
                    for (Cell cell : row) {
                        allText.append(formatter.formatCellValue(cell)).append(" ");
                    }
                }
            }

            String content = allText.toString();
            System.out.println("✅ Extracted content from " + latestFile.getName() + ": " + content);

            // Validate expected texts exist in Excel
            for (String expected : expectedTexts) {
                Assert.assertTrue(
                        content.contains(expected),
                        "Expected text \"" + expected + "\" not found in Excel file: " + latestFile.getName()
                );
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to read Excel file: " + latestFile.getAbsolutePath(), e);
        }
    }

    public static void assertDownloadedFileContainsTexts(String expectedPrefix, List<String> expectedTexts, String extension) {
        String userHome = System.getProperty("user.home");
        File downloadDir = new File(userHome + File.separator + "Downloads");

        File latestFile = Arrays.stream(Objects.requireNonNull(downloadDir.listFiles()))
                .filter(file -> file.getName().startsWith(expectedPrefix) && file.getName().endsWith(extension))
                .max(Comparator.comparingLong(File::lastModified))
                .orElseThrow(() -> new RuntimeException("No downloaded file found with prefix: " + expectedPrefix + " and extension: " + extension));

        String content = "";

        try {
            if (extension.equalsIgnoreCase(".pdf")) {
                // --- Handle PDF with PDFBox ---
                try (PDDocument document = PDDocument.load(new FileInputStream(latestFile));) {
                    PDFTextStripper stripper = new PDFTextStripper();
                    content = stripper.getText(document);
                }
            } else {
                // --- Handle text-based files with Scanner ---
                StringBuilder sb = new StringBuilder();
                try (Scanner scanner = new Scanner(latestFile)) {
                    while (scanner.hasNextLine()) {
                        sb.append(scanner.nextLine()).append("\n");
                    }
                }
                content = sb.toString();
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to read file: " + latestFile.getAbsolutePath(), e);
        }

        // --- Log content for debugging ---
        System.out.println("File read from: " + latestFile.getName());
        System.out.println("----- File Content Start -----");
        System.out.println(content);
        System.out.println("----- File Content End -----");

        // --- Assert all expected texts are present ---
        for (String expected : expectedTexts) {
            Assert.assertTrue(
                    content.contains(expected),
                    "Expected text \"" + expected + "\" not found.\n\n📄 Full file content:\n" + content
            );
        }
    }
}