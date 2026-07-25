package pages;

import base.BrowserActions;
import constant.FilePaths;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import utility.PropertyOperations;
import org.openqa.selenium.By;

public class LoginPage extends CommonPage {

    private final String STUDENT_ID_INPUT = "//input[@data-testid='access-student-id']";
    private final String ACCESS_CODE_INPUT = "//input[@data-testid='access-code']";
    private final String CONTINUE_BUTTON = "//button[text()= 'Continue']";
    private final String SIGN_IN_FOOD_LINK = "//button[@data-testid='choose-food']//span[text()='Sign in to Food app →']";
    private final String EMAIL_INPUT = "//input[@data-testid='login-email']";
    private final String PASSWORD_INPUT = "//input[@data-testid='login-password']";
    private final String LOGIN_BUTTON = "//button[@data-testid='login-submit-btn']";
    PropertyOperations configProperties = new PropertyOperations(FilePaths.CONFIG_FILE_PATH);

    @Step("Login to application")
    public void doLogin() {
//      driver.findElement(By.xpath(STUDENT_ID_INPUT)).sendKeys(configProperties.getValue("STUDENTID"));
        Allure.step("Enter Student id as "+configProperties.getValue(BrowserActions.getEnv()+".STUDENTID"));
        setTextOnElement(By.xpath(STUDENT_ID_INPUT), configProperties.getValue(BrowserActions.getEnv()+".STUDENTID"));

        //driver.findElement(By.xpath(ACCESS_CODE_INPUT)).sendKeys(configProperties.getValue("ACCESSCODE"));
        Allure.step("Enter Access code as "+configProperties.getValue(BrowserActions.getEnv()+".ACCESSCODE"));
        setTextOnElement(By.xpath(ACCESS_CODE_INPUT), configProperties.getValue(BrowserActions.getEnv()+".ACCESSCODE"));

//      driver.findElement(By.xpath(CONTINUE_BUTTON)).click();
        Allure.step("Click on Continue button");
        clickOnElement(By.xpath(CONTINUE_BUTTON));

//      WebElement signInFoodElement  = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(SIGN_IN_FOOD_LINK)));
//      signInFoodElement.click();
        Allure.step("Click on Sign In Food link");
        clickOnElement(By.xpath(SIGN_IN_FOOD_LINK));

//        Allure.step("STEP - Click on AutoFill & SignIn as customer");
//        driver.findElement(By.xpath("//button[@data-email='user@technocredits.com']")).click();

//      driver.findElement(By.xpath(EMAIL_INPUT)).sendKeys(configProperties.getValue("USEREMAIL"));
        Allure.step("Enter Email as "+configProperties.getValue(BrowserActions.getEnv()+".USEREMAIL"));
        setTextOnElement(By.xpath(EMAIL_INPUT), configProperties.getValue(BrowserActions.getEnv()+".USEREMAIL"));


//      driver.findElement(By.xpath(PASSWORD_INPUT)).sendKeys(configProperties.getValue("PASSWORD"));
        Allure.step("Enter Password as "+configProperties.getValue(BrowserActions.getEnv()+".PASSWORD"));
        setTextOnElement(By.xpath(PASSWORD_INPUT), configProperties.getValue(BrowserActions.getEnv()+".PASSWORD"));

        //driver.findElement(By.xpath(LOGIN_BUTTON)).click();
        Allure.step("STEP - click on login button");
        clickOnElement(By.xpath(LOGIN_BUTTON));
    }
}
