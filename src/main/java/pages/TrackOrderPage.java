package pages;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.List;

public class TrackOrderPage extends CommonPage {

    private final String ORDER_TRACK_SUMMARY_PAGE_TITLE = "Track Order · Technocredits";
    private final String ORDER_NUMBER_HEADER = "//div[starts-with(text(),'ORDER#')]";
    private final String ORDER_NUMBER = "//div[@data-testid='track-order-number']";
    private final String RESTAURANT_NAME = "//div[@class='text-sm text-slate-600']/div[1]";
    private final String ORDER_TOTAL = "//div[@data-testid='track-order-total']";
    private final String DELIVERY_STATUS = "//div[@data-testid='track-step-delivered']/div[1]";
    private final String ENJOY_MEAL_TEXT = "//span[contains(text(),'Delivered — Enjoy your meal!')]";


    public void waitForPageLoad() {
        waitForElementVisibility(By.xpath(ORDER_NUMBER_HEADER));
    }

    @Step("Get order details from Track Order page")
    public List<String> getOrderDetails() {
        List<String> orderDetailList = new ArrayList<>();
        orderDetailList.add(getTextFromElement(By.xpath(ORDER_NUMBER)));
        String restaurantName = getTextFromElement(By.xpath(RESTAURANT_NAME)).replace("Restaurant:", "").trim();
        orderDetailList.add(restaurantName);
        orderDetailList.add(getTextFromElement(By.xpath(ORDER_TOTAL)));
        return orderDetailList;
    }

    @Step("Switch to Track Order window")
    public void switchToTrackOrderWindow() {
        waitUntilWindowsCount(2);
        switchToWindowByTitle(ORDER_TRACK_SUMMARY_PAGE_TITLE);

        Allure.step("Switched to Track Order window with title: " + getPageTitle());

        //System.out.println("----------After Tab Switch, title of the page is : " + getPageTitle());
//        for(String id : allWindowHandleIds){
//            if(!id.equals(mainWindowHandleId)){
//                driver.switchTo().window(id);
//                break;
//            }
//        }
    }

    public boolean isOrderDelivered() {
        // String className = driver.findElement(By.xpath(DELIVERY_STATUS)).getAttribute("class");
        String className = getAttributeOfElement(By.xpath(DELIVERY_STATUS), "class");
        if (className.contains("border-slate-300 text-slate-400")) {
            return false;
        } else if (className.contains("border-fd-brand text-fd-brand ring-4 ring-emerald-100")) {
            return true;
        }
        return false;
    }

    public boolean isEnjoyYourMeanTextPresent() {
//        try {
//            return driver.findElement(By.xpath(ENJOY_MEAL_TEXT)).isDisplayed();
//        } catch (NoSuchElementException ne) {
//            return false;
//        }
        return isElementDisplayed(By.xpath(ENJOY_MEAL_TEXT), true);
    }

    public void waitForOrderToBeDelivered() {
        waitForAttributeContains(By.xpath(DELIVERY_STATUS), "class", "border-fd-brand");
    }
}
