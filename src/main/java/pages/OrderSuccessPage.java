package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class OrderSuccessPage extends CommonPage {
    private final String orderPlacedHeaderElement = "//h1[text()='Order placed!']";
    private final String RESTRAUNT_NAME = "//strong";
    private final String AMOUNT_PAID = "//span[@data-testid='success-amount']";
    private final String ORDER_NUMBER = "//span[@data-testid='success-order-number']";
    private final String PAYMENT_MODE = "//span[text()='Paid via']/following-sibling::span";
    private final String VIEW_MY_ORDERS_BUTTON = "//a[@data-testid='success-view-orders']";
    private final String TRACK_ORDER_BUTTON = "Track order";


    public void waitForPageLoad() {
        // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(orderPlacedHeaderElement)));
        waitForElementVisibility(By.xpath(orderPlacedHeaderElement));
    }

    @Step("Verify order placed header is displayed")
    public boolean isOrderPlacedDisplayed() {
        return isElementDisplayed(By.xpath(orderPlacedHeaderElement), true);
    }

    @Step("Get restaurant name from success page")
    public String getRestaurantName() {
        return getTextFromElement(By.xpath(RESTRAUNT_NAME));
    }

    @Step("Get amount paid from success page")
    public String getAmtPaid() {
        return getTextFromElement(By.xpath(AMOUNT_PAID));
    }

    @Step("Get order number from success page")
    public String getOrderNumber() {
        return getTextFromElement(By.xpath(ORDER_NUMBER));
    }

    @Step("Get payment mode from success page")
    public String getPaymentMode() {
        return getTextFromElement(By.xpath(PAYMENT_MODE));
    }

    @Step("Click on View My Orders button")
    public void clickOnViewMyOrder() {
        clickOnElement(By.xpath(VIEW_MY_ORDERS_BUTTON));
    }

    @Step("Click on Track Order button")
    public void clickOnTrackOrder() {
        clickOnElement(By.linkText(TRACK_ORDER_BUTTON));
    }
}
