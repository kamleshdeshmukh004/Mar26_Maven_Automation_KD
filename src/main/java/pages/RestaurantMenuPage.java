package pages;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class RestaurantMenuPage extends CommonPage {
    private static final String DISH_QUANTITY = "//div[text()='%s']/following::input[@type='number'][1]";
    private final String proceedToCheckoutBtn = "//button[@id='proceed-checkout-btn']";
    private final String RESTAURANT_NAME = "//h2[@data-testid='restaurant-name']";
    private final String FIRST_AVAILABLE_DISH = "(//table[@data-testid='menu-table']/tbody/tr/td[4][text()!='0'])[1]/preceding-sibling::td[3]/div/div/div[1]";
    private final String SUB_TOTAL = "//strong[@id='ot-subtotal']";


    public void waitForPageLoad() {
        //wait.until(ExpectedConditions.elementToBeClickable(By.xpath(proceedToCheckoutBtn)));
        waitForElementVisibility(By.xpath(proceedToCheckoutBtn));
    }

    @Step("Click on Proceed to Checkout button")
    public void clickOnProceedToCheckout() {
        clickOnElement(By.xpath(proceedToCheckoutBtn));
    }

    @Step("Get Restaurant Name")
    public String getRestaurantName() {
        String restaurantMenu_RestaurantName = getTextFromElement(By.xpath(RESTAURANT_NAME));
        Allure.step("Restaurant Name retrieved: " + restaurantMenu_RestaurantName);
        return restaurantMenu_RestaurantName;
    }

    @Step("Get First Available Dish")
    public String getFirstAvailableDish() {
        String dish = getTextFromElement(By.xpath(FIRST_AVAILABLE_DISH));
        Allure.step("First available dish retrieved: " + dish);
        return dish;
    }

    @Step("Set Quantity of Given Dish {0} to {1}")
    public void setQuantityOfGivenDish(String dish, int quantity) {
        WebElement quantityBox = waitForElementToBeCLickable(By.xpath(String.format(DISH_QUANTITY, dish)));
        quantityBox.click();
        Allure.step("Set quantity of dish: " + dish + " to " + quantity);

        for (int i = 1; i <= quantity; i++) {
            quantityBox.sendKeys(Keys.ARROW_UP);
        }
    }

    @Step("Get Sub Total")
    public String getSubTotal() {
        String subTotalText = getTextFromElement(By.xpath(SUB_TOTAL));
        Allure.step("Sub Total retrieved: " + subTotalText);
        return subTotalText;
    }


}
