package org.innodata.pageobjects.admin;

import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class TalentInvitationPage extends BasePage {

    private final By resourceMenu = By.xpath("(//a[@id='contractDropdown'])[2]");
    private final By talentInvitationMenu = By.xpath("//a[normalize-space()='Talent Invitation' and contains(@href, 'TalentInvitation')]");
    private final By searchUser = By.id("searchInput");
    private final By sendInvitationButton = By.xpath("//button[@type='button' and contains(@class, 'btn-primary') and normalize-space(text())='Send Invitation']");
    private final By downloadTemplate = By.xpath("//a[normalize-space(text())='Download Template']");
    private final By importUserButton = By.xpath("//button[normalize-space(text())='Download Template']");
    private final By firstNameTextBox = By.xpath("//label[normalize-space(text())='First Name']/following-sibling::input");
    private final By lastNameTextBox = By.xpath("//label[normalize-space(text())='Last Name']/following-sibling::input");
    private final By emailAddressTextBox = By.xpath("//label[normalize-space(text())='Email Address']/following-sibling::input");
    private final By addButton = By.xpath("//button[@type='button' and normalize-space(text())='Add']");
    private final By sendInviteButton = By.xpath("//button[@type='submit' and normalize-space(text())='Send Invite']");

    private final By statusDropdown = By.id("statusFilter");
    private final By invitedCountCard = By.id("invitedCount");
    private final By registeredCountCard = By.id("registeredCount");
    private final By tableRows = By.xpath("//table[@id='userTable']/tbody/tr");
    private final By nextPageButton = By.id("userTable_next");
    private final By tableProcessing = By.id("userTable_processing");

    private final By resendInviteButton = By.id("resendInviteBtn");
    private final By confirmResendButton = By.id("confirmResend");
    private final By fileUploadInput = By.id("uploadExcel");
    private final By modalPreloader = By.id("modal-preloader");



    // --- Navigation ---
    public void navigateToTalentInvitationPage() {
        click(resourceMenu);
        click(talentInvitationMenu);
    }

    // --- Invite User ---
    public void clickSendInviteButton() {
        click(sendInvitationButton);
    }

    public void addInviteUser(String firstName, String lastName, String emailAddress) {
        enterText(firstNameTextBox, firstName);
        enterText(lastNameTextBox, lastName);
        enterText(emailAddressTextBox, emailAddress);
    }

    public void clickingAddButton() {
        click(addButton);
        sleep(500); // short wait for table update
    }

    public void iSentInvite() {
        click(sendInviteButton);
        sleep(200); // short wait for success message
    }

    public boolean inviteWasSuccessful() {
        return successNotification();
    }

    // --- Search User ---
    public void iSearchUser(String firstName) {
        enterTextJSThenPressEnter(searchUser, firstName);
        sleep(500); // wait for table filter
    }

    public boolean isUserDisplayedInSearchResults(String firstName) {
        String xpath = "//table//tr/td[contains(normalize-space(), '" + firstName + "')]";
        By locator = By.xpath(xpath);
        try {
            waitForElementVisibility(locator);
            return isElementDisplayed(locator);
        } catch (Exception e) {
            return false;
        }
    }

    // --- Filter Status ---
    public void filterStatus(String status) {
        selectDropdownByVisibleText(statusDropdown, status);
        waitForElementInvisibility(tableProcessing);// wait for table reload
        sleep(300);
    }

    // --- Card count ---
    public int getStatusCountFromCard(String status) {
        By cardLocator = status.equalsIgnoreCase("Registered") ? registeredCountCard : invitedCountCard;
        String countText = waitForElementVisibility(cardLocator).getText().replaceAll("[^0-9]", "").trim();
        return Integer.parseInt(countText);
    }

    // --- Table users with pagination ---
    public int getTotalUsersByStatus(String status) {
        int totalUsers = 0;
        boolean hasNextPage;

        do {
            List<WebElement> rows = waitForElementsVisibility(tableRows);

            for (int i = 0; i < rows.size(); i++) {
                try {
                    String rowStatus = rows.get(i).findElement(By.xpath("td[last()]")).getText().trim();
                    if (rowStatus.equalsIgnoreCase(status)) {
                        totalUsers++;
                    }
                } catch (StaleElementReferenceException e) {
                    rows = waitForElementsVisibility(tableRows);
                    String rowStatus = rows.get(i).findElement(By.xpath("td[last()]")).getText().trim();
                    if (rowStatus.equalsIgnoreCase(status)) {
                        totalUsers++;
                    }
                }
            }

            WebElement next = driver.findElement(nextPageButton);
            if (next.getAttribute("class").contains("disabled")) {
                hasNextPage = false;
            } else {
                jsClick(nextPageButton); // avoid stale element
                waitForElementInvisibility(tableProcessing);
                sleep(500); // allow table to stabilize
                hasNextPage = true;
            }

        } while (hasNextPage);

        return totalUsers;
    }

    // --- Verify card matches table ---
    public boolean statusCountMatchesTable(String status) {
        int cardCount = getStatusCountFromCard(status);
        int tableCount = getTotalUsersByStatus(status);
        return cardCount == tableCount;
    }

    // --- Helper ---
    public void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // --- Select User Checkbox for Resend Invite ---

    public boolean selectMultipleUsersCheckbox(List<Map<String, String>> usersToSelect) {
        boolean hasNextPage;

        do {
            List<WebElement> rows = waitForElementsVisibility(tableRows); // e.g., By.cssSelector("#userTable tbody tr")

            for (int i = 0; i < rows.size(); i++) {
                WebElement row = rows.get(i);
                String fName = row.findElement(By.xpath("td[2]")).getText().trim();
                String lName = row.findElement(By.xpath("td[3]")).getText().trim();

                // Use iterator to safely remove matched users
                Iterator<Map<String, String>> it = usersToSelect.iterator();
                while (it.hasNext()) {
                    Map<String, String> user = it.next();

                    if (fName.equalsIgnoreCase(user.get("firstName")) &&
                            lName.equalsIgnoreCase(user.get("lastName"))) {

                        // Build a locator (By) for THIS row's checkbox (1-based index)
                        By checkboxLocator = By.cssSelector(
                                "#userTable tbody tr:nth-of-type(" + (i + 1) + ") td:nth-of-type(1) input[type='checkbox']"
                        );

                        waitForElementToBeClickable(checkboxLocator);
                        if (!driver.findElement(checkboxLocator).isSelected()) {
                            click(checkboxLocator); // your BasePage click(By)
                        }

                        it.remove(); // remove from original list via iterator
                        break;       // next table row
                    }
                }

                if (usersToSelect.isEmpty()) break;
            }

            if (usersToSelect.isEmpty()) break;

            // Handle pagination
            WebElement next = driver.findElement(nextPageButton);
            if (next.getAttribute("class").contains("disabled")) {
                hasNextPage = false;
            } else {
                click(nextPageButton);
                waitForElementInvisibility(tableProcessing);
                hasNextPage = true;
            }

        } while (!usersToSelect.isEmpty() && hasNextPage);

        return usersToSelect.isEmpty();
    }


    public void clickResendInviteButton() {
        click(resendInviteButton);
    }

    public void confirmResendInvite() {
        click(confirmResendButton);
    }

    public boolean resendWasSuccessful() { return successNotification(); }


    // --- Verify all checkboxes are disabled for Registered users ---
    public boolean areCheckboxesDisabledForRegistered() {
        boolean hasNextPage;
        do {
            List<WebElement> rows = waitForElementsVisibility(tableRows);

            for (int i = 0; i < rows.size(); i++) {
                WebElement row = rows.get(i);

                // grab status from last column
                String status = row.findElement(By.xpath("td[last()]")).getText().trim();
                if (status.equalsIgnoreCase("Registered")) {
                    WebElement checkbox = row.findElement(By.cssSelector("td input[type='checkbox']"));
                    if (checkbox.isEnabled()) {
                        return false; // found one enabled checkbox
                    }
                }
            }

            WebElement next = driver.findElement(nextPageButton);
            if (next.getAttribute("class").contains("disabled")) {
                hasNextPage = false;
            } else {
                click(nextPageButton);
                waitForElementInvisibility(tableProcessing);
                sleep(300);
                hasNextPage = true;
            }

        } while (hasNextPage);

        return true; // all checkboxes disabled
    }

    public boolean isDuplicateEmailErrorDisplayed() {
        return errorNotifDisplay();
    }

    //Uploading of File
    public void importUsersFromFile(String fileName) {
        File file = new File("src/test/resources/upload-files/" + fileName);
        String absolutePath = file.getAbsolutePath();

        WebElement fileInput = driver.findElement(fileUploadInput);
        fileInput.sendKeys(absolutePath);

        // wait until "Processing..." spinner disappears
        waitForElementInvisibility(modalPreloader);
    }

    public void waitForImportedUsers() {
        waitForElementVisibility(tableRows); // wait until at least one row is visible
        sleep(500); // optional short pause for table stability
    }






}
