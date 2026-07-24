package testScripts;


import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.*;


@Epic("Order Management")
@Feature("Verify complete order flow from selecting restaurant to placing order and verifying order summary")
public class TC1_CompleteOrderFlow extends TestBase{


    @Story("TCP-001")
    @Test
    public void verifyOrderFlow() {
        FindFoodPage findFoodPage = new FindFoodPage();
        findFoodPage.waitForPageLoad();

        Allure.step("STEP - Select location as Baner");
        findFoodPage.setLocationInDropdown("Baner");

        Allure.step("Get the name of the first restaurant having dishes");
        String restaurantName = findFoodPage.getFirstRestaurantNameHavingDishes();
        Allure.step(restaurantName);

        Allure.step("STEP - Click on View & Order of the restaurants having dishes");
        findFoodPage.clickViewAndOrderBtn(restaurantName);

        RestaurantMenuPage restaurantMenuPage = new RestaurantMenuPage();
        restaurantMenuPage.waitForPageLoad();

        Allure.step("VERIFY - Navigated to Selected Restaurant Menu and verify restaurant name is matching.");
        String restaurantMenu_RestaurantName = restaurantMenuPage.getRestaurantName();
        Assert.assertEquals(restaurantMenu_RestaurantName, restaurantName);

        Allure.step("Get first available dish");
        String dish = restaurantMenuPage.getFirstAvailableDish();

        Allure.step("STEP - From the restaurant menu, locate the first food item whose Stock value is greater than 0 and increase its quantity by clicking the Qty Up Arrow.");
        restaurantMenuPage.setQuantityOfGivenDish(dish, 2);

        Allure.step("VERIFY - that the cart Subtotal is greater than 0.");
        String subTotalText = restaurantMenuPage.getSubTotal();
        Assert.assertNotEquals(subTotalText, "₹0.00");

        Allure.step("STEP - Click the Proceed to Checkout → button.");
        restaurantMenuPage.clickOnProceedToCheckout();

        OrderSummary_CheckoutPage orderSummaryCheckoutPage = new OrderSummary_CheckoutPage();
        orderSummaryCheckoutPage.waitForPageLoad();

        Allure.step("STEP - In the Delivery Details section, Enter a valid delivery address.");
        orderSummaryCheckoutPage.setDeliveryAddress("Wakad");

        Allure.step("STEP - Enter a valid mobile number");
        orderSummaryCheckoutPage.setPhoneNumber("7720926008");

        Allure.step("Capture total payable amount in checkout order summary");
        String orderSummaryTotalPayableAmt = orderSummaryCheckoutPage.getTotalPayableAmt();

        Allure.step("STEP - Click the Continue to Payment button.");
        orderSummaryCheckoutPage.clickOnContinueToPaymentBtn();

        PaymentPage paymentPage = new PaymentPage();
        paymentPage.waitForPageLoad();

        Allure.step("Capture total payable in the payment section");
        String paymentSummaryTotalPayableAmt = paymentPage.getTotalPayable();

        Allure.step("VERIFY - that the amount displayed in the Payable section of the Order Summary screen matches the amount displayed in the Total Payable section of the Bill screen.");
        Assert.assertEquals(paymentSummaryTotalPayableAmt, orderSummaryTotalPayableAmt);

        Allure.step("STEP - Click on Pay & Place Order");
        paymentPage.clickOnPayPlaceOrderBtn();
//
        Allure.step("VERIFY - Confirm the capta error notification displayed");
        boolean captaFlag = paymentPage.isErrorCaptaDisplayed();
        Assert.assertTrue(captaFlag);

        Allure.step("STEP - Click on Capta checkbox");
        paymentPage.clickOnCaptaCheckbox();

        Allure.step("STEP - Click on Pay & Place Order");
        paymentPage.clickOnPayPlaceOrderBtn();

        Allure.step("VERIFY - Confirm the UPI ID error notification displayed");
        boolean upiFlag = paymentPage.isUPIIdErrorNotificationDisplayed();
        //Assert.assertTrue(upiFlag);
        Assert.assertTrue(upiFlag, "UPI ID error notification is not displayed");

        Allure.step("STEP - Enter a valid UPI ID in the payment field.");
        paymentPage.setUPIId("kdeshmukh@ybl");

        Allure.step("STEP - Click on Pay & Place Order");
        paymentPage.clickOnPayPlaceOrderBtn();

        OrderSuccessPage orderSuccessPage = new OrderSuccessPage();
        orderSuccessPage.waitForPageLoad();

        SoftAssert softAssert = new SoftAssert();

        Allure.step("VERIFY - Order Placed text is displayed");
        boolean orderFlag = orderSuccessPage.isOrderPlacedDisplayed();
        softAssert.assertTrue(orderFlag);

        Allure.step("VERIFY - Restaurant Details");
        String orderSummaryPage_restuarantName = orderSuccessPage.getRestaurantName();
        softAssert.assertEquals(orderSummaryPage_restuarantName, restaurantName);

        Allure.step("VERFIY - Amount Paid");
        String orderSummaryPage_amountPaid = orderSuccessPage.getAmtPaid();
        softAssert.assertEquals(orderSummaryPage_amountPaid, paymentSummaryTotalPayableAmt);

        Allure.step("VERIFY - Order id format is as expected");
        String orderSummaryPage_orderId = orderSuccessPage.getOrderNumber();
        softAssert.assertTrue(orderSummaryPage_orderId.startsWith("ORDER#"));

        Allure.step("VERIFY - Payment Method (Paid Via)");
        String orderSummaryPage_paymentMethod = orderSuccessPage.getPaymentMode();
        softAssert.assertEquals(orderSummaryPage_paymentMethod, "UPI");
        softAssert.assertAll();

        Allure.step("STEP - Click on View my orders");
        orderSuccessPage.clickOnViewMyOrder();


    }


}
