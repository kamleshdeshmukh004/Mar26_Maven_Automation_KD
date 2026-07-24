package pages;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.util.LinkedHashMap;
import java.util.Map;

public class MyOrderPage extends CommonPage {
    private final String SEARCH_INPUT = "//input[@id='filter-search']";
    private final String ORDERS_TABLE_BODY = "//tbody[@id='orders-tbody']/tr";
    private final String ORDER_ID_COLUMN = "//tbody[@id='orders-tbody']/tr[1]/td[2]";
    private final String ORDER_DATE_COLUMN = "//tbody[@id='orders-tbody']/tr[1]/td[3]";
    private final String RESTAURANT_NAME_COLUMN = "//tbody[@id='orders-tbody']/tr[1]/td[4]";
    private final String ORDER_TOTAL_COLUMN = "//tbody[@id='orders-tbody']/tr[1]/td[5]";
    private final String ORDER_STATUS_COLUMN = "//tbody[@id='orders-tbody']/tr[1]/td[6]";

    public void waitForPageLoad() {
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(SEARCH_INPUT)));
        waitForElementVisibility(By.xpath(SEARCH_INPUT));
    }

    @Step("Search order with exact id: {orderId}")
    public void searchOrderWithExactId(String orderId) {
//        driver.findElement(By.xpath(SEARCH_INPUT)).sendKeys(orderId);
//        wait.until(ExpectedConditions.numberOfElementsToBe(By.xpath(ORDERS_TABLE_BODY), 1));
        setTextOnElement(By.xpath(SEARCH_INPUT), orderId);
        Allure.step("Searching order with exact id: " + orderId);
        waitForElementTOBe(By.xpath(ORDERS_TABLE_BODY), 1);
    }

    @Step("Get order details from first row of orders table")
    public Map<String, String> getOrderDetails() {
        Map<String, String> mapOfOrderItem = new LinkedHashMap<String, String>();

        mapOfOrderItem.put("Order #", getTextFromElement(By.xpath(ORDER_ID_COLUMN)));
        mapOfOrderItem.put("Date", getTextFromElement(By.xpath(ORDER_DATE_COLUMN)));
        mapOfOrderItem.put("Restaurant", getTextFromElement(By.xpath(RESTAURANT_NAME_COLUMN)));
        mapOfOrderItem.put("Total", getTextFromElement(By.xpath(ORDER_TOTAL_COLUMN)));
        mapOfOrderItem.put("Status", getTextFromElement(By.xpath(ORDER_STATUS_COLUMN)));

        Allure.step("Order details from first row of orders table: " + mapOfOrderItem);
        return mapOfOrderItem;
    }
}
