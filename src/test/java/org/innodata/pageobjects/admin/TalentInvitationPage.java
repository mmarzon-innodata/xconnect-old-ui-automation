package org.innodata.pageobjects.admin;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class TalentInvitationPage extends BasePage {

    // --- Locators ---
    private final By resourceMenu = By.xpath("(//a[@id='contractDropdown'])[2]");
    private final By talentInvitationMenu = By.xpath("//a[normalize-space()='Talent Invitation' and contains(@href, 'TalentInvitation')]");
    private final By searchUser = By.id("searchInput");
    private final By sendInvitationButton = By.xpath("//button[@type='button' and contains(@class, 'btn-primary') and normalize-space(text())='Send Invitation']");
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
    private By errorNotification = By.cssSelector(".toast.toast-error");

    // --- Navigation ---
    // Navigate to Talent Invitation page
    public void navigateToTalentInvitationPage() {
        click(resourceMenu);
        click(talentInvitationMenu);
    }

    // --- Invite User ---
    // Click top "Send Invitation" button
    public void clickSendInvitationButton() {
        click(sendInvitationButton);
    }

    // Fill in user details for invitation
    public void addInviteUser(String firstName, String lastName, String emailAddress) {
        enterText(firstNameTextBox, firstName);
        enterText(lastNameTextBox, lastName);
        enterText(emailAddressTextBox, emailAddress);
    }

    // Click "Add" button to add user to the invite list
    public void clickAddButton() {
        click(addButton);
        waitForElementInvisibility(tableProcessing);
        sleep(500);
    }

    // Wait until a newly added user appears in the table by email
    public void waitForUserInList(String email) {
        By locator = By.xpath("//table[@id='TalentTable']//td[normalize-space(text())='" + email + "']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }



    // Click "Send Invite" and wait for success notification
    public void clickSendInviteButton() {
        WebElement button = waitForElementToBeClickable(sendInviteButton);
        button.click();
    }

    public void waitForSendInviteButtonEnabled() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(driver -> {
            WebElement button = driver.findElement(sendInviteButton);
            return button.isDisplayed() && button.isEnabled();
        });
    }



    // --- Search User ---
    // Search user by first name
    public void searchUser(String firstName) {
        enterTextJSThenPressEnter(searchUser, firstName);
        sleep(500);
    }

    // Check if a given element is displayed
    public boolean isElementDisplayed(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Check if user appears in search results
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
    // Filter users by status
    public void filterStatus(String status) {
        selectDropdownByVisibleText(statusDropdown, status);
        waitForElementInvisibility(tableProcessing);
        sleep(300);
    }

    // --- Card count ---
    // Get count from Invited or Registered card
    public int getStatusCountFromCard(String status) {
        By cardLocator = status.equalsIgnoreCase("Registered") ? registeredCountCard : invitedCountCard;
        String countText = waitForElementVisibility(cardLocator).getText().replaceAll("[^0-9]", "").trim();
        return Integer.parseInt(countText);
    }

    // --- Table users with pagination ---
    // Count total users with specific status in the table
    public int getTotalUsersByStatus(String status) {
        int totalUsers = 0;
        boolean hasNextPage;

        do {
            // Always fetch fresh rows after page/table update
            List<WebElement> rows = waitForElementsVisibility(tableRows);

            for (WebElement row : rows) {
                try {
                    String rowStatus = row.findElement(By.xpath("td[last()]")).getText().trim();
                    if (rowStatus.equalsIgnoreCase(status)) {
                        totalUsers++;
                    }
                } catch (StaleElementReferenceException e) {
                    // retry once for this row
                    rows = waitForElementsVisibility(tableRows);
                    String rowStatus = rows.get(rows.size() - 1)  // get fresh row reference
                            .findElement(By.xpath("td[last()]"))
                            .getText().trim();
                    if (rowStatus.equalsIgnoreCase(status)) {
                        totalUsers++;
                    }
                }
            }

            WebElement next = driver.findElement(nextPageButton);
            if (next.getAttribute("class").contains("disabled")) {
                hasNextPage = false;
            } else {
                jsClick(nextPageButton);
                waitForElementInvisibility(tableProcessing);
                // add a short wait so DOM stabilizes
                waitForElementsVisibility(tableRows);
                hasNextPage = true;
            }
        } while (hasNextPage);

        return totalUsers;
    }

    // --- Verify card matches table ---
    // Verify that card count matches table count
    public boolean statusCountMatchesTable(String status) {
        int cardCount = getStatusCountFromCard(status);
        int tableCount = getTotalUsersByStatus(status);
        return cardCount == tableCount;
    }

    // --- Helper ---
    // Simple thread sleep
    public void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // --- Select User Checkbox for Resend Invite ---
    // Select checkboxes of multiple users to resend invite
    public boolean selectMultipleUsersCheckbox(List<Map<String, String>> usersToSelect) {
        boolean hasNextPage;
        do {
            List<WebElement> rows = waitForElementsVisibility(tableRows);
            for (int i = 0; i < rows.size(); i++) {
                WebElement row = rows.get(i);
                String fName = row.findElement(By.xpath("td[2]")).getText().trim();
                String lName = row.findElement(By.xpath("td[3]")).getText().trim();

                Iterator<Map<String, String>> it = usersToSelect.iterator();
                while (it.hasNext()) {
                    Map<String, String> user = it.next();
                    if (fName.equalsIgnoreCase(user.get("firstName")) && lName.equalsIgnoreCase(user.get("lastName"))) {
                        By checkboxLocator = By.cssSelector(
                                "#userTable tbody tr:nth-of-type(" + (i + 1) + ") td:nth-of-type(1) input[type='checkbox']"
                        );
                        waitForElementToBeClickable(checkboxLocator);
                        if (!driver.findElement(checkboxLocator).isSelected()) click(checkboxLocator);
                        it.remove();
                        break;
                    }
                }
                if (usersToSelect.isEmpty()) break;
            }
            if (usersToSelect.isEmpty()) break;

            WebElement next = driver.findElement(nextPageButton);
            if (next.getAttribute("class").contains("disabled")) hasNextPage = false;
            else {
                click(nextPageButton);
                waitForElementInvisibility(tableProcessing);
                hasNextPage = true;
            }
        } while (!usersToSelect.isEmpty() && hasNextPage);
        return usersToSelect.isEmpty();
    }

    // Click resend invite button
    public void clickResendInviteButton() {
        click(resendInviteButton);
    }

    // Confirm resend invite in modal
    public void confirmResendInvite() {
        click(confirmResendButton);
    }

    // Verify resend invite success
    public boolean resendWasSuccessful() {
        return successNotification();
    }

    // Check if checkboxes for registered users are disabled
    public boolean areCheckboxesDisabledForRegistered() {
        boolean hasNextPage;

        do {
            // Always fetch rows fresh after table/page update
            List<WebElement> rows = waitForElementsVisibility(tableRows);

            for (int i = 0; i < rows.size(); i++) {
                try {
                    // Re-locate the row each iteration to avoid stale element issues
                    WebElement row = waitForElementsVisibility(tableRows).get(i);

                    String status = row.findElement(By.xpath("td[last()]")).getText().trim();
                    if (status.equalsIgnoreCase("Registered")) {
                        WebElement checkbox = row.findElement(By.cssSelector("td input[type='checkbox']"));
                        if (checkbox.isEnabled()) {
                            return false; // Found an enabled checkbox → fail
                        }
                    }
                } catch (StaleElementReferenceException e) {
                    // If element goes stale, restart loop for safety
                    i--;
                }
            }

            WebElement next = driver.findElement(nextPageButton);
            if (next.getAttribute("class").contains("disabled")) {
                hasNextPage = false;
            } else {
                click(nextPageButton);
                waitForElementInvisibility(tableProcessing);
                sleep(300); // let DOM settle
                hasNextPage = true;
            }

        } while (hasNextPage);

        return true; // All checked, all disabled ✅
    }


    // Check if duplicate email error toast is displayed
    public boolean isDuplicateEmailErrorDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement notif = wait.until(ExpectedConditions.visibilityOfElementLocated(errorNotification));
            return notif.getText().toLowerCase().contains("already");
        } catch (Exception e) {
            return false;
        }
    }

    // --- File Upload ---
    // Upload users from Excel file
    public void importUsersFromFile(String fileName) {
        File file = new File("src/test/resources/upload-files/" + fileName);
        String absolutePath = file.getAbsolutePath();
        WebElement fileInput = driver.findElement(fileUploadInput);
        fileInput.sendKeys(absolutePath);

        waitForElementInvisibility(modalPreloader);
        waitForImportedUsers(0);
    }

    // Wait until all imported users are loaded in table
    public void waitForImportedUsers(int expectedRowCount) {
        int previousCount = -1;
        int stableCount = 0;

        while (stableCount < 3) {
            int currentCount = driver.findElements(tableRows).size();
            if (expectedRowCount > 0 && currentCount >= expectedRowCount) break;
            if (currentCount == previousCount) stableCount++;
            else stableCount = 0;
            previousCount = currentCount;
            sleep(500);
        }
    }

    // Get number of users from Excel file
    public int getNumberOfUsersInFile(String fileName) {
        int rowCount = 0;
        try {
            File file = new File("src/test/resources/upload-files/" + fileName);
            FileInputStream fis = new FileInputStream(file);
            Workbook workbook = WorkbookFactory.create(fis);
            Sheet sheet = workbook.getSheetAt(0);
            rowCount = sheet.getPhysicalNumberOfRows() - 1; // skip header
            workbook.close();
            fis.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rowCount;
    }

    // Wait until invite is successful ("Done!" label appears)
    public boolean inviteWasSuccessful() {
        try {
            return waitForElementVisibility(
                    By.xpath("//span[@id='lblSending' and text()='Done!']"))
                    .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
