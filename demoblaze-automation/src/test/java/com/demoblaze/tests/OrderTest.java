package com.demoblaze.tests;

import com.demoblaze.base.BaseTest;
import com.demoblaze.pages.CartPage;
import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrderTest extends BaseTest {

    @Test
    public void userCanPlaceOrder() {
        HomePage home = new HomePage(driver);
        home.openProduct("Samsung galaxy s6");
        new ProductPage(driver).addToCart();
        home.openCart();

        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.hasProduct("Samsung galaxy s6"));

        // Test data only. Never use a real card number.
        cart.openOrderForm();
        cart.fillOrderForm("Test User", "Sri Lanka", "Colombo",
                "4111111111111111", "12", "2027");
        cart.clickPurchase();

        Assert.assertEquals(cart.getConfirmationTitle(), "Thank you for your purchase!");
    }

    @Test
    public void confirmationShowsOrderDetails() {
        HomePage home = new HomePage(driver);
        home.openProduct("Samsung galaxy s6");
        new ProductPage(driver).addToCart();
        home.openCart();

        CartPage cart = new CartPage(driver);
        cart.waitForTotal("360");
        cart.openOrderForm();
        cart.fillOrderForm("Test User", "Sri Lanka", "Colombo",
                "4111111111111111", "12", "2027");
        cart.clickPurchase();

        String details = cart.getConfirmationDetails();
        Assert.assertTrue(details.contains("Amount: 360 USD"));
        Assert.assertTrue(details.contains("Name: Test User"));

        cart.confirmOrder();
        Assert.assertTrue(home.isProductShown("Samsung galaxy s6"));
    }

    @Test
    public void emptyOrderFormIsRejected() {
        new HomePage(driver).openCart();

        CartPage cart = new CartPage(driver);
        cart.openOrderForm();
        cart.clickPurchase();

        Assert.assertEquals(cart.acceptAlert(), "Please fill out Name and Creditcard.");
    }

    @Test
    public void orderFormCanBeClosed() {
        new HomePage(driver).openCart();

        CartPage cart = new CartPage(driver);
        cart.openOrderForm();
        cart.fillOrderForm("Test User", "", "", "", "", "");
        cart.closeOrderForm();

        Assert.assertTrue(cart.isOrderFormClosed());
    }
}
