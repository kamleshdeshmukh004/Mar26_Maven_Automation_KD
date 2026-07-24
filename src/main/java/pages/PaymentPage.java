package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class PaymentPage extends CommonPage {

    private final String payPlaceOrderBtn = "//button[@id='pay-btn']";
    private final String TOTAL_PAYABLE_AMOUNT_TEXT = "//span[@data-testid='payment-total']";
    private final String CAPTCHA_ERROR = "//p[@data-testid='payment-captcha-error']";
    private final String CAPTCHA_CHECKBOX = "//input[@id='pay-captcha']";
    private final String UPI_ERROR = "//p[@data-testid='upi-error']";
    private final String UPI_INPUT = "//input[@id='f-upi']";

    public void waitForPageLoad() {
        waitForElementVisibility(By.xpath(payPlaceOrderBtn));
    }

    @Step("Click on Pay and Place Order button")
    public void clickOnPayPlaceOrderBtn() {
        clickOnElement(By.xpath(payPlaceOrderBtn));
    }

    @Step("Get Total Payable Amount")
    public String getTotalPayable() {
        return getTextFromElement(By.xpath(TOTAL_PAYABLE_AMOUNT_TEXT));
    }

    @Step("Check if Error Captcha is Displayed")
    public boolean isErrorCaptaDisplayed() {
//        WebElement errorConfirmCapta = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(CAPTCHA_ERROR)));
//        return errorConfirmCapta.isDisplayed();

        return isElementDisplayed(By.xpath(CAPTCHA_ERROR), true);
    }

    @Step("Click on Captcha Checkbox")
    public void clickOnCaptaCheckbox() {
        clickOnElement(By.xpath(CAPTCHA_CHECKBOX));
    }

    @Step("Check if UPI ID Error Notification is Displayed")
    public boolean isUPIIdErrorNotificationDisplayed() {
//        WebElement upiErrorNotification  = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(UPI_ERROR)));
//        return upiErrorNotification.isDisplayed();
        return isElementDisplayed(By.xpath(UPI_ERROR), true);
    }

    @Step("Set UPI ID: {upiId}")
    public void setUPIId(String upiId) {
        setTextOnElement(By.xpath(UPI_INPUT), upiId);
    }
}














