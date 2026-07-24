package testScripts;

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

        System.out.println("STEP - Select location as Baner");
        findFoodPage.setLocationInDropdown("Baner");

        System.out.println("Get the name of the first restaurant having dishes");
        String restaurantName = findFoodPage.getFirstRestaurantNameHavingDishes();
        System.out.println(restaurantName);

        System.out.println("STEP - Click on View & Order of the restaurants having dishes");
        findFoodPage.clickViewAndOrderBtn(restaurantName);

        RestaurantMenuPage restaurantMenuPage = new RestaurantMenuPage();
        restaurantMenuPage.waitForPageLoad();

        System.out.println("VERIFY - Navigated to Selected Restaurant Menu and verify restaurant name is matching.");
        String restaurantMenu_RestaurantName = restaurantMenuPage.getRestaurantName();
        Assert.assertEquals(restaurantMenu_RestaurantName, restaurantName);

        System.out.println("Get first available dish");
        String dish = restaurantMenuPage.getFirstAvailableDish();

        System.out.println("STEP - From the restaurant menu, locate the first food item whose Stock value is greater than 0 and increase its quantity by clicking the Qty Up Arrow.");
        restaurantMenuPage.setQuantityOfGivenDish(dish, 2);

        System.out.println("VERIFY - that the cart Subtotal is greater than 0.");
        String subTotalText = restaurantMenuPage.getSubTotal();
        Assert.assertNotEquals(subTotalText, "₹0.00");

        System.out.println("STEP - Click the Proceed to Checkout → button.");
        restaurantMenuPage.clickOnProceedToCheckout();

        OrderSummary_CheckoutPage orderSummaryCheckoutPage = new OrderSummary_CheckoutPage();
        orderSummaryCheckoutPage.waitForPageLoad();

        System.out.println("STEP - In the Delivery Details section, Enter a valid delivery address.");
        orderSummaryCheckoutPage.setDeliveryAddress("Wakad");

        System.out.println("STEP - Enter a valid mobile number");
        orderSummaryCheckoutPage.setPhoneNumber("7720926008");

        System.out.println("Capture total payable amount in checkout order summary");
        String orderSummaryTotalPayableAmt = orderSummaryCheckoutPage.getTotalPayableAmt();

        System.out.println("STEP - Click the Continue to Payment button.");
        orderSummaryCheckoutPage.clickOnContinueToPaymentBtn();

        PaymentPage paymentPage = new PaymentPage();
        paymentPage.waitForPageLoad();

        System.out.println("Capture total payable in the payment section");
        String paymentSummaryTotalPayableAmt = paymentPage.getTotalPayable();

        System.out.println("VERIFY - that the amount displayed in the Payable section of the Order Summary screen matches the amount displayed in the Total Payable section of the Bill screen.");
        Assert.assertEquals(paymentSummaryTotalPayableAmt, orderSummaryTotalPayableAmt);

        System.out.println("STEP - Click on Pay & Place Order");
        paymentPage.clickOnPayPlaceOrderBtn();

        System.out.println("VERIFY - Confirm the capta error notification displayed");
        boolean captaFlag = paymentPage.isErrorCaptaDisplayed();
        Assert.assertTrue(captaFlag);

        System.out.println("STEP - Click on Capta checkbox");
        paymentPage.clickOnCaptaCheckbox();

        System.out.println("STEP - Click on Pay & Place Order");
        paymentPage.clickOnPayPlaceOrderBtn();

        System.out.println("VERIFY - Confirm the UPI ID error notification displayed");
        boolean upiFlag = paymentPage.isUPIIdErrorNotificationDisplayed();
        Assert.assertTrue(upiFlag);

        System.out.println("STEP - Enter a valid UPI ID in the payment field.");
        paymentPage.setUPIId("kdeshmukh@ybl");

        System.out.println("STEP - Click on Pay & Place Order");
        paymentPage.clickOnPayPlaceOrderBtn();

        OrderSuccessPage orderSuccessPage = new OrderSuccessPage();
        orderSuccessPage.waitForPageLoad();

        SoftAssert softAssert = new SoftAssert();

        System.out.println("VERIFY - Order Placed text is displayed");
        boolean orderFlag = orderSuccessPage.isOrderPlacedDisplayed();
        softAssert.assertTrue(orderFlag);

        System.out.println("VERIFY - Restaurant Details");
        String orderSummaryPage_restuarantName = orderSuccessPage.getRestaurantName();
        softAssert.assertEquals(orderSummaryPage_restuarantName, restaurantName);

        System.out.println("VERFIY - Amount Paid");
        String orderSummaryPage_amountPaid = orderSuccessPage.getAmtPaid();
        softAssert.assertEquals(orderSummaryPage_amountPaid, paymentSummaryTotalPayableAmt);

        System.out.println("VERIFY - Order id format is as expected");
        String orderSummaryPage_orderId = orderSuccessPage.getOrderNumber();
        softAssert.assertTrue(orderSummaryPage_orderId.startsWith("ORDER#"));

        System.out.println("VERIFY - Payment Method (Paid Via)");
        String orderSummaryPage_paymentMethod = orderSuccessPage.getPaymentMode();
        softAssert.assertEquals(orderSummaryPage_paymentMethod, "UPI");
        softAssert.assertAll();

        List<String> orderDetailsExpectedList = new ArrayList<>();
        orderDetailsExpectedList.add(orderSummaryPage_orderId);
        orderDetailsExpectedList.add(orderSummaryPage_restuarantName);
        orderDetailsExpectedList.add(orderSummaryPage_amountPaid);

        System.out.println("STEP - Click on track order");
        orderSuccessPage.clickOnTrackOrder();

        System.out.println("Switch to OrderTrackSummaryPage");
        TrackOrderPage trackOrderPage = new TrackOrderPage();

        trackOrderPage.switchToTrackOrderWindow();
        trackOrderPage.waitForPageLoad();

        System.out.println("STEP - get order summary details");
        List<String> orderDetailsActualList = trackOrderPage.getOrderDetails();
        Assert.assertEquals(orderDetailsActualList, orderDetailsExpectedList);

        System.out.println("VERIFY - food deliver status and respective message");
        boolean isOrderDeliveredFlag = trackOrderPage.isOrderDelivered();
        boolean isOrderDeliverTextFlag = trackOrderPage.isEnjoyYourMeanTextPresent();
        System.out.println("Order delivered status present : " + isOrderDeliveredFlag);
        System.out.println("Order deliver text present : " + isOrderDeliverTextFlag);
        Assert.assertEquals(isOrderDeliveredFlag, isOrderDeliverTextFlag);

        System.out.println("STEP - wait for order to be delivered");
        trackOrderPage.waitForOrderToBeDelivered();

        System.out.println("VERIFY - food deliver status and respective message");
        isOrderDeliveredFlag = trackOrderPage.isOrderDelivered();
        isOrderDeliverTextFlag = trackOrderPage.isEnjoyYourMeanTextPresent();
        System.out.println("Order delivered status present : " + isOrderDeliveredFlag);
        System.out.println("Order deliver text present : " + isOrderDeliverTextFlag);
        Assert.assertEquals(isOrderDeliveredFlag, isOrderDeliverTextFlag);


    }

}
