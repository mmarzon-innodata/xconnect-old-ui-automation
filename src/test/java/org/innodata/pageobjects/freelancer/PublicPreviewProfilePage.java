package org.innodata.pageobjects.freelancer;

import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.util.HashMap;
import java.util.Map;

import static org.innodata.utils.ImageComparison.compareImageFromPathAndUrl;

public class PublicPreviewProfilePage extends BasePage {

    // See Public View
    private final By seePublicViewButton = By.xpath("//a[text()='See public view']");

    // Profile locator
    private final By profilePictureImg = By.id("FreelancerPhoto");
    private final By profileNameH3 = By.cssSelector("h3.profile-username.text-center");
    private final By profileOverviewParagraph = By.id("dpProfileOverview");
    private final By profileTitlePositionH3 = By.xpath("(//div[@id='Personal']//h3)[1]");

    // Preference section locator
    private final By preferenceRateSpan = By.xpath("(//div[@id='Personal']//span)[1]");
    private final By preferenceScheduleDiv = By.xpath("(//div[@class='card-body']//p)[1]");

    // Language section locator
    private final By languageNameSpan = By.xpath("//a[contains(text(), 'Language')]");
    private final By languageProficiencySpan = By.xpath("//span[contains(text(), 'Proficiency')]");

    // Skill section locator
    private final By skillSectionDiv = By.cssSelector("div.skills-section");
    private final By skillsSpan = By.xpath("//span[@class='skill-tag']");

    // Education section locators
    private final By educationGraduationYearSpan = By.xpath("//span[@class='time']");
    private final By educationCourseNameH3 = By.xpath("//h3[@class='timeline-header']");
    private final By educationsData = By.xpath("//div[@class='timeline-body']");

    // Employment History locators
    private final By empHistoryJobDesc = By.xpath("(//div[@class='timeline-body'])[2]");
    private final By empHistoryTitlePosition = By.xpath("(//h3[@class='timeline-header'])[2]");
    private final By empHistoryCompanyName = By.xpath("(//div[@class='time-label']//span)[2]");

    // Notification locators
    private final By successToast = By.cssSelector(".toast-success");

    public PublicPreviewProfilePage() { super(); }

    public void switchToNewWindow() {
        storeOriginalWindowHandle();
        switchToWindowByUrl("/ProfileView?FreelancerId", 15);
    }
    public void switchToNewTab() {
        storeOriginalWindowHandle();
        waitForNewTabAndSwitch();
    }

    public void clickSeePublicView() { click(seePublicViewButton); }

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

    public void verifyProfileSection(String profilePhoto, String profileName,
                                     String profileOverview, String profileTitlePosition) {
        String actualProfilePhoto = waitForElementVisibility(profilePictureImg).getAttribute("src");
        String actualProfileName = waitForElementVisibility(profileNameH3).getText();
        String actualProfileOverview = waitForElementVisibility(profileOverviewParagraph).getText();
        String actualProfileTitlePosition = waitForElementVisibility(profileTitlePositionH3).getText();

        boolean isImageMatched = compareImageFromPathAndUrl(profilePhoto, actualProfilePhoto);
        Assert.assertTrue(isImageMatched,
                "The uploaded image and the freelancer profile image is not matched");
        Assert.assertEquals(actualProfileName, profileName,
                "The profile name and the entered name is not matched");
        Assert.assertEquals(actualProfileOverview, profileOverview,
                "The profile overview and the entered overview is not matched");
        Assert.assertTrue(actualProfileTitlePosition.contains(profileTitlePosition),
                "The profile title/position and entered title/position is not matched");
    }

    public void verifyPreferenceSection(
            String numDays, String schedule, String rate, String frequency) {
        String numDaysAndSchedule = waitForElementVisibility(preferenceScheduleDiv).getText();
        String rateAndFrequency = waitForElementVisibility(preferenceRateSpan).getText();

        Assert.assertTrue(numDaysAndSchedule.contains(numDays),
                "The profile does not contains the number of days work preference");
        Assert.assertTrue(numDaysAndSchedule.contains(schedule),
                "The profile does not contains the schedule work preference");
        Assert.assertTrue(rateAndFrequency.contains(rate),
                "The profile does not contains the rate work preference");
        Assert.assertTrue(rateAndFrequency.contains(frequency),
                "The profile does not contains the frequency work preference");
    }

    public void verifyLanguageSection(String language, String proficiency) {
        String actualLanguageName = waitForElementVisibility(languageNameSpan).getText();
        String actualLanguageProficiency = waitForElementVisibility(languageProficiencySpan).getText();

        Assert.assertEquals(actualLanguageName, "Language: " + language,
                "The profile language name is not the same as the entered information");
        Assert.assertEquals(actualLanguageProficiency,
                "Proficiency: " + mapProficiencyLabel(proficiency),
                "The profile language proficiency is not the same as the entered information");
    }

    public void verifySkillSection(String skillName) {
        String skills = waitForElementVisibility(skillSectionDiv).getText();

        Assert.assertTrue(skills.contains(skillName),
                "The profile does not contain skill name entered");
    }

    public void verifyEducationSection(
            String schoolName, String schoolAddress, String educationCourse,
            String educationMajor, String educationField, String educationHighestLevel,
            String educationGPA, String educationYearGraduated) {

        String courseName = waitForElementVisibility(educationCourseNameH3).getText();
        String yearGraduated = waitForElementVisibility(educationGraduationYearSpan).getText();

        Map<String, String> educationMap = getEducationData();

        Assert.assertEquals(courseName, educationCourse,
                "The education course name is not matched as entered information");
        Assert.assertEquals(yearGraduated, educationYearGraduated,
                "The education year graduated is not matched as entered information");

        // Assert Education content
        Assert.assertEquals(educationMap.get("Institute/University"), schoolName,
                "The education school name is not matched as entered information");
        Assert.assertEquals(educationMap.get("Address"), schoolAddress,
                "The education school address is not matched as entered information");
        Assert.assertEquals(educationMap.get("Major"), educationMajor,
                "The education major name is not matched as entered information");
        Assert.assertEquals(educationMap.get("Field"), educationField,
                "The education field name is not matched as entered information");
        Assert.assertEquals(educationMap.get("Highest Level Attained"), educationHighestLevel,
                "The highest education attained is not matched as entered information");
        Assert.assertEquals(educationMap.get("GPA/Score"), educationGPA,
                "The education gpa number is not matched as entered information");
        Assert.assertEquals(educationMap.get("Year Graduated"), educationYearGraduated,
                "The education year graduated is not matched as entered information");
    }

    private String mapProficiencyLabel(String label) {
        return switch (label) {
            case "Advanced" -> "C1";
            case "Upper-intermediate" -> "B2";
            case "Intermediate" -> "B1";
            case "Pre-intermediate" -> "A2";
            case "Beginners" -> "A1";
            default -> label;
        };
    }

}
