package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class FindFoodPage extends CommonPage {
    private final String LOCALITYFILTER_XPATH = "//select[@data-testid='locality-dropdown']";
    private final String RESTRAUNT_GRID = "//div[@id='restaurants-grid']/div";
    private final String RESTRAUNT_LOCATION = "//div[@id='restaurants-grid']/div//p";
    private final String NO_RESTRAUNT_AVAILABLE_LABLE = "//div[text()='No restaurants match your filters.']";
    private final String DOC_BANNER_DISMISS_BUTTON = "//button[@id='docs-banner-dismiss']";
    private final String VIEW_AND_ORDER_BUTTON = "//a[text()='View & order']";
    private final String DOC_NOTIFICATION = "//p[text()='Please read the Docs page first before performing any operations.']";
    private final String FIRST_RESTRAUNT_WITH_DISH = "(//a[text()='View & order'])[1] | //div[@data-testid='restaurants-empty']";
    private final String RESTRAUNT_NAME_HAVING_DISH = "//div[@data-testid = 'restaurants-grid']//p[1][not(contains(text(),' 0 dishes'))]/preceding-sibling::h3";

    public void waitForPageLoad() {
        //wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath(RESTRAUNT_GRID), 1));
        waitForElementTOBeMoreThan(By.xpath(RESTRAUNT_GRID), 1);
    }

    public Set<String> getLocationsFromLocationDropdown() {
        List<String> filterOptions = getTextOfAllDropdownOptions(By.xpath(LOCALITYFILTER_XPATH));
        filterOptions.remove("All localities");
        System.out.println("Total location from dropdown " + filterOptions.size());
        System.out.println(filterOptions);
        return new HashSet<>(filterOptions);
    }

    public Set<String> getUniueSetOfRestaurantsLocation() {
        List<WebElement> listOfRestLoc = getAllElements(By.xpath(RESTRAUNT_LOCATION));
        Set<String> setOfLoation = new TreeSet<>();
        for (WebElement e : listOfRestLoc) {
            String locationText = e.getText().split(" · ")[0];
            setOfLoation.add(locationText);
        }
        System.out.println(setOfLoation);
        return setOfLoation;
    }

    public int getCountOfListedRestaurants() {
        //return driver.findElements(By.xpath(RESTRAUNT_GRID)).size();
        return getSizeOfElements(By.xpath(RESTRAUNT_GRID));
    }

    public void setLocationInDropdown(String locationText) {
//        WebElement locationDD = driver.findElement(By.xpath(LOCALITYFILTER_XPATH));
//        Select locationSelect = new Select(locationDD);
//        locationSelect.selectByVisibleText(locationText);
        selectDropdownValueByVisibleText(By.xpath(LOCALITYFILTER_XPATH), locationText);
    }

    public boolean isNoRestaurantsLabelIsDisplayed() {
//        boolean flag = driver.findElement(By.xpath(NO_RESTRAUNT_AVAILABLE_LABLE)).isDisplayed();
//        return flag;
        //return isElementDisplayed(By.xpath(NO_RESTRAUNT_AVAILABLE_LABLE));
        return isElementDisplayed(By.xpath(NO_RESTRAUNT_AVAILABLE_LABLE), false);
    }

    public void clickOnDismiss() {
        // driver.findElement(By.xpath(DOC_BANNER_DISMISS_BUTTON)).click();
        clickOnElement(By.xpath(DOC_BANNER_DISMISS_BUTTON));
    }

    public boolean isDocNotificationDisplayed() {
//        try {
//            return driver.findElement(By.xpath(DOC_NOTIFICATION)).isDisplayed();
//        } catch (NoSuchElementException ne) {
//            return false;
//        }
        return isElementDisplayed(By.xpath(DOC_NOTIFICATION));
    }


    public String getFirstRestaurantNameHavingDishes() {
        // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(FIRST_RESTRAUNT_WITH_DISH)));
        waitForElementVisibility(By.xpath(FIRST_RESTRAUNT_WITH_DISH));
        String restaurantName = null;
        try {
            restaurantName = getTextFromElement(By.xpath(RESTRAUNT_NAME_HAVING_DISH));
        } catch (NoSuchElementException ne) {
            System.out.println("Either no restaurants or all the restaurants having 0 dishes");
        }
        String[] arr = restaurantName.split(" ");
        //String[] tempArr = Arrays.copyOf(arr,arr.length-1);
        //restaurantName = String.join(" ",tempArr);
        restaurantName = "";
        for (int index = 0; index < arr.length - 1; index++) {
            restaurantName += arr[index] + " ";
        }
        return restaurantName.trim();
    }

    public void clickViewAndOrderBtn(String restaurantName) {

//        WebElement ViewAndOrderBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(VIEW_AND_ORDER_BUTTON)));
//        ViewAndOrderBtn.click();
        clickOnElement(By.xpath(VIEW_AND_ORDER_BUTTON));
    }


}
