package org.innodata.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Screenshot {
    private static final String BASE_SCREENSHOT_PATH = "target/images/";

    public static String takeScreenshot(WebDriver driver, String scenarioName) {
        if (driver != null) {
            try {
                TakesScreenshot ts = (TakesScreenshot) driver;
                File source = ts.getScreenshotAs(OutputType.FILE);
                String filePath = String.format("%s%s.png", BASE_SCREENSHOT_PATH,scenarioName);
                File destination = new File(filePath);
                FileUtils.copyFile(source, destination);
                System.out.println("✅ WebDriver screenshot saved: " + filePath);
                return filePath;
            } catch (Exception e) {
                System.err.println("⚠️ Failed WebDriver screenshot: " + e.getMessage());
            }
        }

        // Fallback to desktop screenshot (last resort)
        try {
            Robot robot = new Robot();
            Rectangle screenRect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
            BufferedImage screenFullImage = robot.createScreenCapture(screenRect);
            String filePath = String.format("%s%s-desktop.png", BASE_SCREENSHOT_PATH,scenarioName);
            ImageIO.write(screenFullImage, "png", new File(filePath));
            System.out.println("📸 Desktop screenshot saved: " + filePath);
            return filePath;
        } catch (Exception ex) {
            System.err.println("⚠️ Failed fallback screenshot: " + ex.getMessage());
        }

        return null;
    }

}
