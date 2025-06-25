package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class PersonalInfoPage extends BasePage {
    private final By firstNameInput = By.id("FirstName");
    private final By lastNameInput = By.id("LastName");
    private final By birthDateInput = By.id("Birthday");
    private final By genderSelect = By.id("Gender");
    private final By civilStatusSelect = By.id("CivilStatus");
    private final By emailAddressInput = By.id("EmailAddress");
    private final By phoneNumberInput = By.id("Phone");
    private final By countryInput = By.id("Country");
    private final By cityInput = By.id("City");
    private final By postalCodeInput = By.id("PostalCode");

    private final By nextButton = By.xpath("(//button[text()='Next'])[1]");
    private final By personalInfoTabButton = By.id("Personal-Tab");

    public PersonalInfoPage(WebDriver driver) { super(driver);}

    public void navigateToPersonalInfoTab() {
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");
    }

    public void clickNext() {
        click(nextButton);
    }

    public void enterPersonalDetails(String firstName, String lastName, String birthDate,
                                     String gender, String civilStatus) {
        enterText(firstNameInput, firstName);
        enterText(lastNameInput, lastName);
        enterText(birthDateInput, birthDate);
        selectDropdownByVisibleText(genderSelect, gender);
        selectDropdownByVisibleText(civilStatusSelect, civilStatus);
    }

    public void enterContactDetails(String emailAddress, String phoneNumber) {
        enterText(emailAddressInput, emailAddress);
        enterText(phoneNumberInput, phoneNumber);
    }

    public void enterAddressDetails(String country, String city, String postalCode) {
        enterText(countryInput, country);
        enterText(cityInput, city);
        enterText(postalCodeInput, postalCode);
    }

    public void verifyPersonalDetails(String firstName, String lastName, String birthDate,
                                      String gender, String civilStatus) {
        Assert.assertNotNull(firstName, "First name is null");
        Assert.assertNotNull(lastName, "Last name is null");
        Assert.assertNotNull(birthDate, "Birth date is null");
        Assert.assertNotNull(gender, "Gender is null");
        Assert.assertNotNull(civilStatus, "Civil status is null");

        String firstNameInputValue = waitForElementVisibility(firstNameInput).getAttribute("value");
        String lastNameInputValue = waitForElementVisibility(lastNameInput).getAttribute("value");
        String birthDateInputValue = waitForElementVisibility(birthDateInput).getAttribute("value");
        String genderSelectValue = waitForElementVisibility(genderSelect).getAttribute("value");
        String civilStatusSelectValue = waitForElementVisibility(civilStatusSelect).getAttribute("value");

        Assert.assertEquals(firstNameInputValue, firstName, "First name does not match");
        Assert.assertEquals(lastNameInputValue, lastName, "Last name does not match");

        try {
            // Normalize both dates to MM/dd/yyyy format
            String expectedDate = normalizeDateToMMddyyyy(birthDate);
            String actualDate = normalizeDateToMMddyyyy(birthDateInputValue);
            Assert.assertEquals(actualDate, expectedDate, "Birth date does not match");
        } catch (ParseException e) {
            throw new RuntimeException("Failed to parse birth date values", e);
        }

        Assert.assertEquals(genderSelectValue, gender, "Gender does not match");
        Assert.assertEquals(civilStatusSelectValue, civilStatus, "Civil status does not match");
    }

    public void verifyContactDetails(String emailAddress, String phoneNumber) {
        Assert.assertNotNull(emailAddress, "Email address is null");
        Assert.assertNotNull(phoneNumber, "Phone number is null");

        String emailAddressInputValue = waitForElementVisibility(emailAddressInput)
                .getAttribute("value");
        String phoneNumberInputValue = waitForElementVisibility(phoneNumberInput)
                .getAttribute("value");

        Assert.assertEquals(emailAddressInputValue, emailAddress,
                "Email address does not match");
        Assert.assertEquals(phoneNumberInputValue, phoneNumber,
                "Phone number does not match");
    }

    public void verifyAddressDetails(String country, String city, String postalCode) {
        String countryInputValue = waitForElementVisibility(countryInput)
                .getAttribute("value");
        String cityInputValue = waitForElementVisibility(cityInput)
                .getAttribute("value");
        String postalCodeInputValue = waitForElementVisibility(postalCodeInput)
                .getAttribute("value");

        Assert.assertEquals(countryInputValue, country);
        Assert.assertEquals(cityInputValue, city);
        Assert.assertEquals(postalCodeInputValue, postalCode);
    }

    private String normalizeDateToMMddyyyy(String dateStr) throws ParseException {
        if (dateStr.contains("/")) {
            // Already in MM/dd/yyyy format
            return new SimpleDateFormat("MM/dd/yyyy").format(
                    new SimpleDateFormat("MM/dd/yyyy").parse(dateStr));
        } else if (dateStr.contains("-")) {
            // Convert from yyyy-MM-dd
            return new SimpleDateFormat("MM/dd/yyyy").format(
                    new SimpleDateFormat("yyyy-MM-dd").parse(dateStr));
        } else {
            throw new ParseException("Unrecognized date format: " + dateStr, 0);
        }
    }
}
