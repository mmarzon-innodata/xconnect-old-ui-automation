package org.innodata.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.net.URI;

public class ImageComparison {
    /**
     * Compares two images from file paths.
     */
    public static boolean compareImagesFromPaths(String expectedImagePath, String actualImagePath) {
        try {
            BufferedImage expectedImage = ImageIO.read(new File(expectedImagePath));
            BufferedImage actualImage = ImageIO.read(new File(actualImagePath));

            return compareBufferedImages(expectedImage, actualImage);
        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to load images from paths.", e);
        }
    }

    /**
     * Compares two images from URLs.
     */
    public static boolean compareImagesFromUrls(String expectedImageUrl, String actualImageUrl) {
        try {
            URI expectedUri = URI.create(expectedImageUrl);
            URI actualUri = URI.create(actualImageUrl);

            BufferedImage expectedImage = ImageIO.read(expectedUri.toURL());
            BufferedImage actualImage = ImageIO.read(actualUri.toURL());

            return compareBufferedImages(expectedImage, actualImage);
        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to load images from URLs.", e);
        }
    }

    /**
     * Compares a local image path with an image from a URL.
     */
    public static boolean compareImageFromPathAndUrl(String expectedImagePath, String actualImageUrl) {
        Assert.assertNotNull(expectedImagePath, "The image path is null");
        Assert.assertNotNull(actualImageUrl, "The image uri is null");

        try {
            BufferedImage expectedImage = ImageIO.read(new File(expectedImagePath));
            URI actualUri = URI.create(actualImageUrl);
            BufferedImage actualImage = ImageIO.read(actualUri.toURL());

            return compareBufferedImages(expectedImage, actualImage);
        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to load or compare images.", e);
        }
    }

    /**
     * Compares two BufferedImage objects.
     */
    private static boolean compareBufferedImages(BufferedImage expectedImage, BufferedImage actualImage) {
        ImageDiff diff = new ImageDiffer().makeDiff(expectedImage, actualImage);
        return !diff.hasDiff();
    }

    /**
     * Takes a screenshot of the specified element using its locator and saves it to a file.
     *
     * @param driver   Selenium WebDriver
     * @param locator  By locator for the element to screenshot
     * @param savePath Output path to save the image (e.g., "screenshots/logo.png")
     */
    public static void saveElementScreenshot(WebDriver driver, By locator, String savePath) {
        try {
            WebElement element = driver.findElement(locator);
            Screenshot screenshot = new AShot().takeScreenshot(driver, element);
            File output = new File(savePath);

            // Ensure directory exists
            File parentDir = output.getParentFile();
            if (!parentDir.exists() && !parentDir.mkdirs()) {
                throw new RuntimeException("❌ Failed to create directories: " + parentDir.getAbsolutePath());
            }

            ImageIO.write(screenshot.getImage(), "PNG", output);
        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to save element screenshot.", e);
        }
    }

}

