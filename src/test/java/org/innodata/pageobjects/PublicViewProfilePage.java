package org.innodata.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.HashMap;
import java.util.Map;

public class PublicViewProfilePage extends BasePage {

    // General locators
    private final By profileOverviewParagraph = By.id("dpProfileOverview");
    private final By skillsSpan = By.xpath("//span[@class='skill-tag']");

    // Education section locators
    private final By educationYearGraduationSpan = By.xpath("//span[@class='time']");
    private final By educationCourseH3 = By.xpath("//h3[@class='timeline-header']");
    private final By educationsData = By.xpath("//div[@class='timeline-body']");

    // Employment History locators
    private final By empHistoryJobDesc = By.xpath("(//div[@class='timeline-body'])");
    private final By empHistoryCompanyName = By.xpath("(//div[@class='time-label']//span)");


    public PublicViewProfilePage(WebDriver driver) { super(driver); }

    private Map<String, String> getEducationData() {
        String[] lines = waitForElementVisibility(educationsData).getText().split("\\n");
        Map<String, String> educationDataMap = new HashMap<>();

        for (String line : lines) {
            String[] parts = line.split(":", 2);
            if (parts.length == 2) {
                String key = parts[0].trim();
                String value = parts[1].trim();
                educationDataMap.put(key, value);
                System.out.println(key + " = " + value);
            }
        }
        return educationDataMap;
    }



}
