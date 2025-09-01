package org.innodata.pageobjects;

import org.innodata.context.TestContext;
import org.innodata.utils.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Refactored BasePage using specialized utility classes
 */
public abstract class BasePage {
    protected final WebDriver driver;
    protected final TestContext testContext;
    
    // Utility classes
    protected final WebElementUtils elementUtils;
    protected final WindowUtils windowUtils;
    protected final FileUtils fileUtils;
    protected final BrowserUtils browserUtils;
    protected final ActionUtils actionUtils;

    public BasePage() {
        this.testContext = TestContext.getInstance();
        this.driver = testContext.getDriver();
        
        // Initialize utility classes
        this.elementUtils = new WebElementUtils(driver);
        this.windowUtils = new WindowUtils(driver);
        this.fileUtils = new FileUtils(driver);
        this.browserUtils = new BrowserUtils(driver);
        this.actionUtils = new ActionUtils(driver);
    }



    // Navigation methods
    protected void navigateTo(String url) {
        browserUtils.navigateTo(url);
    }

    // Wait methods - delegated to WebElementUtils
    protected WebElement waitForElementVisibility(By locator) {
        return elementUtils.waitForElementVisibility(locator);
    }

    protected WebElement waitForElementToBeClickable(By locator) {
        return elementUtils.waitForElementToBeClickable(locator);
    }

    protected List<WebElement> waitForElementsVisibility(By locator) {
        return elementUtils.waitForElementsVisibility(locator);
    }

    protected List<WebElement> findVisibleElements(By locator) {
        return elementUtils.findVisibleElements(locator);
    }

    protected void waitUntilElementNotVisible(By locator) {
        elementUtils.waitUntilElementNotVisible(locator);
    }

    protected WebElement fluentWaitForElementToBeClickable(By locator) {
        return elementUtils.fluentWaitForElementToBeClickable(locator);
    }

    protected WebElement fluentWaitForElementVisibility(By locator) {
        return elementUtils.fluentWaitForElementVisibility(locator);
    }

    protected boolean isElementVisible(By locator) {
        return elementUtils.isElementVisible(locator);
    }

    protected void waitForElementInvisibility(By locator) {
        elementUtils.waitForElementInvisibility(locator);
    }

    // Interaction methods - delegated to WebElementUtils
    protected void click(By locator) {
        elementUtils.click(locator);
    }

    protected void click(By primaryLocator, By fallbackLocator) {
        elementUtils.click(primaryLocator, fallbackLocator);
    }

    protected void jsClick(By locator) {
        elementUtils.jsClick(locator);
    }

    protected void enterText(By locator, String text) {
        elementUtils.enterText(locator, text);
    }

    protected void enterTextJSThenPressEnter(By locator, String text) { elementUtils.enterTextJSThenPressEnter(locator, text); }

    protected void enterTextSimple(By locator, String text) {
        elementUtils.enterTextSimple(locator, text);
    }

    protected void selectDropdownByVisibleText(By dropdownLocator, String visibleText) {
        elementUtils.selectDropdownByVisibleText(dropdownLocator, visibleText);
    }

    protected void selectNativeDropdownByVisibleText(By dropdownLocator, String visibleText) {
        elementUtils.selectNativeDropdownByVisibleText(dropdownLocator, visibleText);
    }

    protected void selectDropdownByVisibleTextWithPostfix(By locator, String visibleText, int postFix) {
        elementUtils.selectDropdownByVisibleTextWithPostfix(locator, visibleText, postFix);
    }

    protected void selectDropdownByTextWithinLocator(By locator, String visibleText) {
        elementUtils.selectDropdownByTextWithinLocator(locator, visibleText);
    }

    protected void selectDropdownByTextWithinLocatorWithoutFocus(By locator, String visibleText) {
        elementUtils.selectDropdownByTextWithinLocatorWithoutFocus(locator, visibleText);
    }

    // File operations - delegated to FileUtils
    protected void uploadFiles(By locator, List<String> relativePathsInTarget) {
        fileUtils.uploadFiles(locator, relativePathsInTarget);
    }

    protected void verifyFilesExist(List<String> relativePathsInTarget) {
        fileUtils.verifyFilesExist(relativePathsInTarget);
    }

    protected String getLatestDownloadedFileName(String prefix, String extension) {
        return fileUtils.getLatestDownloadedFileName(prefix, extension);
    }

    protected void assertDownloadedFileContainsTexts(String expectedPrefix, List<String> expectedTexts, String extension) {
        fileUtils.assertDownloadedFileContainsTexts(expectedPrefix, expectedTexts, extension);
    }

    protected void assertDownloadedExcelContainsTexts(String expectedPrefix, List<String> expectedTexts, String extension) {
        fileUtils.assertDownloadedExcelContainsTexts(expectedPrefix, expectedTexts, extension);
    }

    protected void enterTextByPasting(By locator, String textToPaste) {
        fileUtils.enterTextByPasting(locator, textToPaste);
    }

    // Window management - delegated to WindowUtils
    protected void storeOriginalWindowHandle() {
        windowUtils.storeOriginalWindowHandle();
    }

    protected void switchToOriginalWindow() {
        windowUtils.switchToOriginalWindow();
    }

    protected void switchToWindowByUrl(String partialUrl, int timeoutSeconds) {
        windowUtils.switchToWindowByUrl(partialUrl, timeoutSeconds);
    }

    protected void switchToWindowByTitle(String expectedTitle, int timeoutSeconds) {
        windowUtils.switchToWindowByTitle(expectedTitle, timeoutSeconds);
    }



    protected void waitForNewTabAndSwitch() {
        windowUtils.waitForNewTabAndSwitch();
    }

    protected void addNewTabAndSwitch() {
        windowUtils.addNewTabAndSwitch();
    }

    protected void closeAllExceptCurrentWindow() {
        windowUtils.closeAllExceptCurrentWindow();
    }

    protected void closeAllOtherTabsAndSwitchToOriginal() {
        windowUtils.closeAllOtherTabsAndSwitchToOriginal();
    }

    protected void switchToOriginalTab() {
        windowUtils.switchToOriginalTab();
    }

    // Browser operations - delegated to BrowserUtils
    protected void zoomOutPage(int percentage) {
        browserUtils.zoomOutPage(percentage);
    }

    protected void zoomOutUsingKeys(By locator, int times) {
        browserUtils.zoomOutUsingKeys(locator, times);
    }

    protected void zoomElement(By locator, int percentage) {
        browserUtils.zoomElement(locator, percentage);
    }

    protected void zoomOutAndExpandContent(int zoomPercent) {
        browserUtils.zoomOutAndExpandContent(zoomPercent);
    }

    protected void scrollToElement(By locator) {
        browserUtils.scrollToElement(locator);
    }

    protected void scrollToTop() {
        browserUtils.scrollToTop();
    }

    protected void scrollToBottom() {
        browserUtils.scrollToBottom();
    }

    protected void refreshPage() {
        browserUtils.refreshPage();
    }

    protected String getCurrentUrl() {
        return browserUtils.getCurrentUrl();
    }

    protected String getPageTitle() {
        return browserUtils.getPageTitle();
    }

    // Action operations - delegated to ActionUtils
    protected void hoverOverElement(By locator) {
        actionUtils.hoverOverElement(locator);
    }

    protected void doubleClick(By locator) {
        actionUtils.doubleClick(locator);
    }

    protected void rightClick(By locator) {
        actionUtils.rightClick(locator);
    }

    protected void dragAndDrop(By sourceLocator, By targetLocator) {
        actionUtils.dragAndDrop(sourceLocator, targetLocator);
    }

    protected void pressEnter() {
        actionUtils.pressEnter();
    }

    protected void pressTab() {
        actionUtils.pressTab();
    }

    protected void pressEscape() {
        actionUtils.pressEscape();
    }

    protected void selectAll() {
        actionUtils.selectAll();
    }

    protected void copy() {
        actionUtils.copy();
    }

    protected void paste() {
        actionUtils.paste();
    }

    // Utility methods
    protected boolean successNotification() {
        return elementUtils.successNotification();
    }

    protected boolean errorNotification() {
        return elementUtils.errorNotification();
    }

    protected By tableRow(String tableBodyId, String col1, String col2) {
        String xp = "//*[@id='%s']/tr"
                + "[td[1][normalize-space()='%s']"
                + " and td[2][normalize-space()='%s']]";
        return By.xpath(String.format(xp, tableBodyId, col1, col2));
    }

    protected By tableRow1(String tableBodyId, String col1) {
        String xp = "//*[@id='%s']/tr[td[1][normalize-space()='%s']]";
        return By.xpath(String.format(xp, tableBodyId, col1));
    }

}