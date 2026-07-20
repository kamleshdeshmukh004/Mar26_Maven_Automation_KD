package pages;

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

    public void clickOnProceedToCheckout() {
        clickOnElement(By.xpath(proceedToCheckoutBtn));
    }

    public String getRestaurantName() {
//        String restaurantMenu_RestaurantName = driver.findElement(By.xpath(RESTAURANT_NAME)).getText();
//        return restaurantMenu_RestaurantName;
        return getTextFromElement(By.xpath(RESTAURANT_NAME));
    }

    public String getFirstAvailableDish() {
//        String dish = driver.findElement(By.xpath(FIRST_AVAILABLE_DISH)).getText();
//        return dish;
        return getTextFromElement(By.xpath(FIRST_AVAILABLE_DISH));
    }

    public void setQuantityOfGivenDish(String dish, int quantity) {

        WebElement quantityBox = waitForElementToBeCLickable(
                By.xpath(String.format(DISH_QUANTITY, dish)));

        quantityBox.click();

        for (int i = 1; i <= quantity; i++) {
            quantityBox.sendKeys(Keys.ARROW_UP);
        }
    }

    public String getSubTotal() {
//        String subTotalText = driver.findElement(By.xpath(SUB_TOTAL)).getText();
//        return subTotalText;
        return getTextFromElement(By.xpath(SUB_TOTAL));
    }


}
