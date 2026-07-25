package testScripts;

import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.ArrayList;
import java.util.List;

@Epic("Order Management")
@Feature("Verify complete order flow from selecting restaurant to placing order and verifying order summary")
public class TC2_TrackOrderFlow extends TestBase {


    @Story("TCP-002")
    @Test
    public void verifyTrackOrderFlow() throws InterruptedException {

        FindFoodPage findFoodPage = new FindFoodPage();
        findFoodPage.waitForPageLoad();

        Allure.step("Select location as Baner");
        findFoodPage.setLocationInDropdown("Baner");

        Allure.step("Get the name of the first restaurant having dishes");
        String restaurantName = findFoodPage.getFirstRestaurantNameHavingDishes();
        Allure.step(restaurantName);

        Allure.step("Click on View & Order of the restaurants having dishes");
        findFoodPage.clickViewAndOrderBtn(restaurantName);

        RestaurantMenuPage restaurantMenuPage = new RestaurantMenuPage();
        restaurantMenuPage.waitForPageLoad();

        Allure.step("Navigated to Selected Restaurant Menu and verify restaurant name is matching.");
        String restaurantMenu_RestaurantName = restaurantMenuPage.getRestaurantName();
        Assert.assertEquals(restaurantMenu_RestaurantName, restaurantName);

        Allure.step("Get first available dish");
        String dish = restaurantMenuPage.getFirstAvailableDish();

        Allure.step("From the restaurant menu, locate the first food item whose Stock value is greater than 0 and increase its quantity by clicking the Qty Up Arrow.");
        restaurantMenuPage.setQuantityOfGivenDish(dish, 2);

        Allure.step("VERIFY that the cart Subtotal is greater than 0.");
        String subTotalText = restaurantMenuPage.getSubTotal();
        Assert.assertNotEquals(subTotalText, "₹0.00");

        Allure.step("Click the Proceed to Checkout → button.");
        restaurantMenuPage.clickOnProceedToCheckout();

        OrderSummary_CheckoutPage orderSummaryCheckoutPage = new OrderSummary_CheckoutPage();
        orderSummaryCheckoutPage.waitForPageLoad();

        Allure.step("In the Delivery Details section, Enter a valid delivery address.");
        orderSummaryCheckoutPage.setDeliveryAddress("Wakad");

        Allure.step("Enter a valid mobile number");
        orderSummaryCheckoutPage.setPhoneNumber("7720926008");

        Allure.step("Capture total payable amount in checkout order summary");
        String orderSummaryTotalPayableAmt = orderSummaryCheckoutPage.getTotalPayableAmt();

        Allure.step("Click the Continue to Payment button.");
        orderSummaryCheckoutPage.clickOnContinueToPaymentBtn();

        PaymentPage paymentPage = new PaymentPage();
        paymentPage.waitForPageLoad();

        Allure.step("Capture total payable in the payment section");
        String paymentSummaryTotalPayableAmt = paymentPage.getTotalPayable();

        Allure.step("Verify that the amount displayed in the Payable section of the Order Summary screen matches the amount displayed in the Total Payable section of the Bill screen.");
        Assert.assertEquals(paymentSummaryTotalPayableAmt, orderSummaryTotalPayableAmt);

        Allure.step("Click on Pay & Place Order");
        paymentPage.clickOnPayPlaceOrderBtn();

        Allure.step("VERIFY that confirm the CAPTCHA error notification displayed");
        boolean captaFlag = paymentPage.isErrorCaptaDisplayed();
        Assert.assertTrue(captaFlag);

        Allure.step("Click on CAPTCHA checkbox");
        paymentPage.clickOnCaptaCheckbox();

        Allure.step("Click on Pay & Place Order");
        paymentPage.clickOnPayPlaceOrderBtn();

        Allure.step("VERIFY that confirm the UPI ID error notification displayed");
        boolean upiFlag = paymentPage.isUPIIdErrorNotificationDisplayed();
        Assert.assertTrue(upiFlag);

        Allure.step("Enter a valid UPI ID in the payment field.");
        paymentPage.setUPIId("kdeshmukh@ybl");

        Allure.step("Click on Pay & Place Order");
        paymentPage.clickOnPayPlaceOrderBtn();

        OrderSuccessPage orderSuccessPage = new OrderSuccessPage();
        orderSuccessPage.waitForPageLoad();

        SoftAssert softAssert = new SoftAssert();

        Allure.step("VERIFY that Order Placed text is displayed");
        boolean orderFlag = orderSuccessPage.isOrderPlacedDisplayed();
        softAssert.assertTrue(orderFlag);

        Allure.step("Verify restaurant details/name");
        String orderSummaryPage_restaurantName = orderSuccessPage.getRestaurantName();
        softAssert.assertEquals(orderSummaryPage_restaurantName, restaurantName);

        Allure.step("Verify Amount Paid");
        String orderSummaryPage_amountPaid = orderSuccessPage.getAmtPaid();
        softAssert.assertEquals(orderSummaryPage_amountPaid, paymentSummaryTotalPayableAmt);

        Allure.step("Verify Order id format is as expected");
        String orderSummaryPage_orderId = orderSuccessPage.getOrderNumber();
        softAssert.assertTrue(orderSummaryPage_orderId.startsWith("ORDER#"));

        Allure.step("Verify Payment Method (Paid Via)");
        String orderSummaryPage_paymentMethod = orderSuccessPage.getPaymentMode();
        softAssert.assertEquals(orderSummaryPage_paymentMethod, "UPI");
        softAssert.assertAll();

        List<String> orderDetailsExpectedList = new ArrayList<>();
        orderDetailsExpectedList.add(orderSummaryPage_orderId);
        orderDetailsExpectedList.add(orderSummaryPage_restaurantName);
        orderDetailsExpectedList.add(orderSummaryPage_amountPaid);

        Allure.step("Click on track order");
        orderSuccessPage.clickOnTrackOrder();

        Allure.step("Switch to OrderTrackSummaryPage");
        TrackOrderPage trackOrderPage = new TrackOrderPage();

        trackOrderPage.switchToTrackOrderWindow();
        trackOrderPage.waitForPageLoad();

        Allure.step("Get order summary details");
        List<String> orderDetailsActualList = trackOrderPage.getOrderDetails();
        Assert.assertEquals(orderDetailsActualList, orderDetailsExpectedList);

        Allure.step("Verify food deliver status and respective message");
        boolean isOrderDeliveredFlag = trackOrderPage.isOrderDelivered();
        boolean isOrderDeliverTextFlag = trackOrderPage.isEnjoyYourMeanTextPresent();
        Allure.step("Order delivered status present : " + isOrderDeliveredFlag);
        Allure.step("Order deliver text present : " + isOrderDeliverTextFlag);
        Assert.assertNotEquals(isOrderDeliveredFlag, isOrderDeliverTextFlag);

        Allure.step("Wait for order to be delivered");
        trackOrderPage.waitForOrderToBeDelivered();

        Allure.step("Verify food deliver status and respective message");
        isOrderDeliveredFlag = trackOrderPage.isOrderDelivered();
        isOrderDeliverTextFlag = trackOrderPage.isEnjoyYourMeanTextPresent();
        Allure.step("Order delivered status present : " + isOrderDeliveredFlag);
        Allure.step("Order deliver text present : " + isOrderDeliverTextFlag);
        Assert.assertEquals(isOrderDeliveredFlag, isOrderDeliverTextFlag);


    }

}
