package base;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeOptions;
import utility.PropertyOperations;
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
    private static ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    private static ThreadLocal<WebDriverWait> waitThreadLocal = new ThreadLocal<>();
    private static ThreadLocal<Actions> actionsThreadLocal = new ThreadLocal<>();

    public static WebDriver start() {
        return start("CHROME", "http://automationbykrishna.com");
    }

    public static WebDriver start(String url) {
        return start(getBrowserName(), url);
    }


    public static WebDriver start(String browser, String url) {
        Allure.step("Launch browser & hit url");
        // headless: System property overrides config file
        String headlessProp = System.getProperty("headless");
        boolean headless;
        if (headlessProp != null) {
            headless = Boolean.parseBoolean(headlessProp);
        } else {
            PropertyOperations propOps = new PropertyOperations(FilePaths.CONFIG_FILE_PATH);
            String cfg = propOps.getValue("headless");
            headless = cfg == null ? false : Boolean.parseBoolean(cfg);
        }
        switch (browser.toUpperCase()) {
            case "CHROME": {
                ChromeOptions options = new ChromeOptions();
                if (headless) options.addArguments("--headless=new", "--window-size=1920,1080", "--disable-gpu");
                driverThreadLocal.set(new ChromeDriver(options));
                break;
            }
            case "EDGE": {
                EdgeOptions options = new EdgeOptions();
                if (headless) options.addArguments("--headless=new", "--window-size=1920,1080");
                driverThreadLocal.set(new EdgeDriver(options));
                break;
            }
            case "FIREFOX": {
                FirefoxOptions options = new FirefoxOptions();
                if (headless) {
                    options.addArguments("-headless");
                }
                driverThreadLocal.set(new FirefoxDriver(options));
                break;
            }
            default:
                throw new BrowserInvalidException("Given browser not supported");
        }
        driverThreadLocal.get().manage().window().maximize();
        driverThreadLocal.get().manage().deleteAllCookies();
        driverThreadLocal.get().get(url);
        waitThreadLocal.set(new WebDriverWait(driverThreadLocal.get(), Duration.ofSeconds(10)));
        actionsThreadLocal.set(new Actions(driverThreadLocal.get()));
        return driverThreadLocal.get();
    }

    public static void quitBrowser() {
        driverThreadLocal.get().quit();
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

    public static String getExecutionMode() {
        String executionMode = System.getProperty("executionMode");
        executionMode = executionMode == null ? "" : executionMode;   //to handle when the execution mode
        return executionMode.toUpperCase();
    }

    public static void takeScreenshot(String methodName) {
        TakesScreenshot takesScreenshot = (TakesScreenshot) driverThreadLocal.get();
        File srcFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(srcFile, new File(String.format(FilePaths.FAILED_TESTCASE_SCREENSHOT_PATH, methodName)));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Attachment(value = "{0}", type = "image/png")
    public static byte[] takeScreenshotForAllure(String methodName) {
        TakesScreenshot takesScreenshot = (TakesScreenshot) driverThreadLocal.get();
        return takesScreenshot.getScreenshotAs(OutputType.BYTES);
    }

    protected WebDriver getDriver() {
        return driverThreadLocal.get();
    }

//    protected actionsThreadLocal getActions() {
//        return actionsThreadLocal.get();
//    }

    protected void mouseHoverAndClick(WebElement mouseHoverElement, WebElement clickElement) {
        actionsThreadLocal.get().moveToElement(mouseHoverElement).click(clickElement).clickAndHold(clickElement).perform();
    }

    protected WebElement waitForElementVisibility(By by) {
        return waitThreadLocal.get().until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    protected WebElement waitForElementVisibility(WebElement element) {
        return waitThreadLocal.get().until(ExpectedConditions.visibilityOf(element));
    }

    protected WebElement waitForElementVisibility(By by, boolean shouldWait) {
        if (shouldWait)
            return waitThreadLocal.get().until(ExpectedConditions.visibilityOfElementLocated(by));
        else
            return driverThreadLocal.get().findElement(by);
    }

    protected WebElement waitForElementToBeCLickable(By by) {
        return waitThreadLocal.get().until(ExpectedConditions.elementToBeClickable(by));
    }

    protected WebElement waitForElementToBeCLickable(WebElement element) {
        return waitThreadLocal.get().until(ExpectedConditions.elementToBeClickable(element));
    }

    protected List<WebElement> waitForAllElementVisibility(By by) {
        return waitThreadLocal.get().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(by));
    }

    protected void waitForElementTOBe(By by, int num) {
        waitThreadLocal.get().until(ExpectedConditions.numberOfElementsToBe(by, num));
    }

    protected void waitForElementTOBeMoreThan(By by, int num) {
        waitThreadLocal.get().until(ExpectedConditions.numberOfElementsToBeMoreThan(by, num));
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

    protected void selectAutoCompleteValue(By inputLocator, By suggestionLocator, String value) {

        WebElement input = waitForElementToBeCLickable(inputLocator);

        input.click();
        input.clear();
        input.sendKeys(value);

        waitForElementVisibility(suggestionLocator);

        List<WebElement> suggestions = getDriver().findElements(suggestionLocator);

        for (WebElement suggestion : suggestions) {

            if (suggestion.getText().trim().equalsIgnoreCase(value)) {
                suggestion.click();
                return;
            }
        }

        throw new NoSuchElementException("Suggestion not found : " + value);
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
                return driverThreadLocal.get().findElement(by).isDisplayed();
            }
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }

    }

    protected String getTextFromElement(By by) {
        return waitForElementVisibility(by).getText().trim();
    }

    protected void waitUntilWindowsCount(int windowsCount) {

        waitThreadLocal.get().until(ExpectedConditions.numberOfWindowsToBe(windowsCount));
    }

    protected void switchToWindowByTitle(String windowTitle) {
        Set<String> allWindowHandleIds = driverThreadLocal.get().getWindowHandles();

        for (String id : allWindowHandleIds) {
            driverThreadLocal.get().switchTo().window(id);
            String currentTitle = driverThreadLocal.get().getTitle();
            if (currentTitle.equals(windowTitle)) {
                break;
            }
        }
    }

    protected String getPageTitle() {
        return driverThreadLocal.get().getTitle();
    }

    protected String getAttributeOfElement(By by, String attributeName) {
        return waitForElementVisibility(by).getAttribute(attributeName);
    }

    protected void waitForAttributeContains(By by, String attribute, String value) {
        waitThreadLocal.get().until(ExpectedConditions.attributeContains(by, attribute, value));
    }

}


