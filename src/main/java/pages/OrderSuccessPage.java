package pages;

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

    public boolean isOrderPlacedDisplayed() {
        return isElementDisplayed(By.xpath(orderPlacedHeaderElement), true);
    }

    public String getRestaurantName() {
        return getTextFromElement(By.xpath(RESTRAUNT_NAME));
    }

    public String getAmtPaid() {
        return getTextFromElement(By.xpath(AMOUNT_PAID));
    }

    public String getOrderNumber() {
        return getTextFromElement(By.xpath(ORDER_NUMBER));
    }

    public String getPaymentMode() {
        return getTextFromElement(By.xpath(PAYMENT_MODE));
    }

    public void clickOnViewMyOrder() {
        clickOnElement(By.xpath(VIEW_MY_ORDERS_BUTTON));
    }

    public void clickOnTrackOrder() {
        clickOnElement(By.linkText(TRACK_ORDER_BUTTON));
    }
}
