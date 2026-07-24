package pages;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class OrderSummary_CheckoutPage extends CommonPage {
    private final String CONTINUE_TO_PAYMENT_BUTTON = "//button[@data-testid='checkout-continue']";
    private final String DELIVERY_ADDRESS_INPUT = "//textarea[@id='co-address']";
    private final String PHONE_NUMBER_INPUT = "//input[@id='co-mobile']";
    private final String TOTAL_PAYABL_AMT = "//span[@data-testid='checkout-payable']";

    public void waitForPageLoad() {
        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(continueToPaymentBtn)));
        waitForElementToBeCLickable(By.xpath(CONTINUE_TO_PAYMENT_BUTTON));
    }

    @Step("Click on Continue to Payment button")
    public void clickOnContinueToPaymentBtn() {
        clickOnElement(By.xpath(CONTINUE_TO_PAYMENT_BUTTON));
    }

    @Step("Set Delivery Address: {address}")
    public void setDeliveryAddress(String address) {
        //driver.findElement(By.xpath(DELIVERY_ADDRESS_INPUT)).sendKeys(address);
        setTextOnElement(By.xpath(DELIVERY_ADDRESS_INPUT), address);
        Allure.step("Set Delivery Address: " + address);
    }

    @Step("Set Phone Number: {phoneNumber}")
    public void setPhoneNumber(String phoneNumber) {
        //driver.findElement(By.xpath(PHONE_NUMBER_INPUT)).sendKeys(phoneNumber);
        setTextOnElement(By.xpath(PHONE_NUMBER_INPUT), phoneNumber);
        Allure.step("Set Phone Number: " + phoneNumber);
    }

    @Step("Get Total Payable Amount")
    public String getTotalPayableAmt() {
        return getTextFromElement(By.xpath(TOTAL_PAYABL_AMT));

    }


}
