package pages;

import org.openqa.selenium.By;

public class OrderSummary_CheckoutPage extends CommonPage {
    private final String continueToPaymentBtn = "//button[@data-testid='checkout-continue']";
    private final String DELIVERY_ADDRESS_INPUT = "//textarea[@id='co-address']";
    private final String PHONE_NUMBER_INPUT = "//input[@id='co-mobile']";
    private final String TOTAL_PAYABL_AMT = "//span[@data-testid='checkout-payable']";

    public void waitForPageLoad() {
        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(continueToPaymentBtn)));
        waitForElementVisibility(By.xpath(continueToPaymentBtn));
    }

    public void clickOnContinueToPaymentBtn() {
        clickOnElement(By.xpath(continueToPaymentBtn));
    }

    public void setDeliveryAddress(String address) {
        //driver.findElement(By.xpath(DELIVERY_ADDRESS_INPUT)).sendKeys(address);
        setTextOnElement(By.xpath(DELIVERY_ADDRESS_INPUT), address);
    }

    public void setPhoneNumber(String phoneNumber) {
        //driver.findElement(By.xpath(PHONE_NUMBER_INPUT)).sendKeys(phoneNumber);
        setTextOnElement(By.xpath(PHONE_NUMBER_INPUT), phoneNumber);
    }

    public String getTotalPayableAmt() {
        return getTextFromElement(By.xpath(TOTAL_PAYABL_AMT));
    }


}
