package testScripts;

import base.BrowserActions;
import constant.FilePaths;
import pages.LoginPage;
import utility.PropertyOperations;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class TestBase {
    //WebDriver driver;
    PropertyOperations configProperties = new PropertyOperations(FilePaths.CONFIG_FILE_PATH);

    @BeforeMethod
    public void setup() {

        BrowserActions.start(configProperties.getValue(BrowserActions.getEnv()+".URL"));
        LoginPage loginPage = new LoginPage();
        loginPage.doLogin();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        String methodName = result.getMethod().getMethodName();
        if (result.getStatus() == ITestResult.FAILURE) {
            System.out.println("Test case failed!");
            BrowserActions.takeScreenshotForAllure(methodName);
            BrowserActions.takeScreenshot(methodName+ "_failed_method");
        }
        BrowserActions.quitBrowser();
    }
}
