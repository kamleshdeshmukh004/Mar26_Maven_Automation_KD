package base;


import constant.FilePaths;
import customexception.BrowserInvalidException;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

public abstract class BrowserActions {
    private static WebDriver driver = null;
    private static WebDriverWait wait;
    private static Actions actions;

    public static WebDriver start() {
        return start("CHROME", "http://automationbykrishna.com");
    }

    public static WebDriver start(String url) {
        return start(getBrowserName(), url);
    }


    public static WebDriver start(String browser, String url) {
        //System.out.println("STEP - Launch browser & hit url");
        Allure.step("Launch browser & hit url");
        switch (browser.toUpperCase()) {
            case "CHROME":
                driver = new ChromeDriver();
                break;

            case "EDGE":
                driver = new EdgeDriver();
                break;

            case "FIREFOX":
                driver = new FirefoxDriver();
                break;

            default:
                throw new BrowserInvalidException("Given browser not supported");
        }

        driver.get(url);
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        actions = new Actions(driver);
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;
    }

    public static void quitBrowser() {
        driver.quit();
    }

    public static String getBrowserName() {

        String browser = System.getProperty("browser");
        browser = browser == null ? "CHROME" : browser;
        return browser.toUpperCase();
    }

    public static String getEnv() {
        String env = System.getProperty("environment");
        env = env == null ? "QA" : env;   //to handle when the standalone scripts
        return env.toUpperCase();
    }

    public static void takeScreenshot(String methodName) {
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File srcFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(srcFile, new File(String.format(FilePaths.FAILED_TESTCASE_SCREENSHOT_PATH, methodName)));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Attachment(value = "{0}", type="image/png")
    public static byte[] takeScreenshotForAllure(String methodName){
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        return takesScreenshot.getScreenshotAs(OutputType.BYTES);
    }

    protected WebDriver getDriver() {
        return driver;
    }

    protected Actions getActions() {
        return actions;
    }

    protected void mouseHoverAndClick(WebElement mouseHoverElement, WebElement clickElement) {
        actions.moveToElement(mouseHoverElement).click(clickElement).clickAndHold(clickElement).perform();
    }

    protected WebElement waitForElementVisibility(By by) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    protected WebElement waitForElementVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected WebElement waitForElementVisibility(By by, boolean shouldWait) {
        if (shouldWait)
            return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        else
            return driver.findElement(by);

    }

    protected WebElement waitForElementToBeCLickable(By by) {
        return wait.until(ExpectedConditions.elementToBeClickable(by));
    }

    protected WebElement waitForElementToBeCLickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected List<WebElement> waitForAllElementVisibility(By by) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(by));
    }

    protected void waitForElementTOBe(By by, int num) {
        wait.until(ExpectedConditions.numberOfElementsToBe(by, num));
    }

    protected void waitForElementTOBeMoreThan(By by, int num) {
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(by, num));
    }

    protected void setTextOnElement(WebElement element, String text) {
        WebElement ele = waitForElementVisibility(element);
        if (ele.isEnabled()) {
            ele.sendKeys(text);
        } else {
            throw new ElementNotInteractableException("Element is not interactable.");
        }
    }

    protected void setTextOnElement(By by, String text) {
        waitForElementVisibility(by).sendKeys(text);
    }

    protected void clickOnElement(WebElement element) {
        waitForElementToBeCLickable(element).click();
    }

    protected void clickOnElement(By by) {
        waitForElementToBeCLickable(by).click();

    }

    protected List<String> getTextOfAllDropdownOptions(By by) {
        Select select = new Select(waitForElementVisibility(by));
        List<WebElement> dropdownList = select.getOptions();
        List<String> options = new ArrayList<>();
        for (WebElement element : dropdownList) {
            options.add(element.getText());
        }
        return options;
    }

    protected List<WebElement> getAllElements(By by) {
        return waitForAllElementVisibility(by);
    }

    protected int getSizeOfElements(By by) {
        return getAllElements(by).size();
    }

    protected void selectDropdownValueByVisibleText(By by, String dropDownVisibleText) {
        Select locationSelect = new Select(waitForElementToBeCLickable(by));
        locationSelect.selectByVisibleText(dropDownVisibleText);
    }

    protected boolean isElementDisplayed(By by) {
        try {
            return waitForElementVisibility(by).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    protected boolean isElementDisplayed(By by, boolean shouldWait) {
        try {
            if (shouldWait) {
                return waitForElementVisibility(by).isDisplayed();
            } else {
                return driver.findElement(by).isDisplayed();
            }
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }

    }

    protected String getTextFromElement(By by) {
        return waitForElementVisibility(by).getText().trim();
    }

    protected void waitUntilWindowsCount(int windowsCount) {

        wait.until(ExpectedConditions.numberOfWindowsToBe(windowsCount));
    }

    protected void switchToWindowByTitle(String windowTitle) {
        Set<String> allWindowHandleIds = driver.getWindowHandles();

        for (String id : allWindowHandleIds) {
            driver.switchTo().window(id);
            String currentTitle = driver.getTitle();
            if (currentTitle.equals(windowTitle)) {
                break;
            }
        }
    }

    protected String getPageTitle() {
        return driver.getTitle();
    }

    protected String getAttributeOfElement(By by, String attributeName) {
        return waitForElementVisibility(by).getAttribute(attributeName);
    }

    protected void waitForAttributeContains(By by, String attribute, String value) {
        wait.until(ExpectedConditions.attributeContains(by, attribute, value));
    }

}


