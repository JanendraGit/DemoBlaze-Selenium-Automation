package com.demoblaze.tests;

import com.demoblaze.base.BaseTest;
import com.demoblaze.pages.CartPage;
import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    private CartPage addPhoneAndOpenCart() {
        HomePage home = new HomePage(driver);
        home.openProduct("Samsung galaxy s6");

        String message = new ProductPage(driver).addToCart();
        Assert.assertTrue(message.startsWith("Product added"));

        home.openCart();
        return new CartPage(driver);
    }

    @Test
    public void userCanAddProductToCart() {
        CartPage cart = addPhoneAndOpenCart();

        Assert.assertTrue(cart.hasProduct("Samsung galaxy s6"));
        Assert.assertEquals(cart.getTotal(), "360");
    }

    @Test
    public void userCanDeleteProductFromCart() {
        CartPage cart = addPhoneAndOpenCart();
        Assert.assertTrue(cart.hasProduct("Samsung galaxy s6"));

        cart.deleteFirstProduct();
        Assert.assertTrue(cart.isEmpty());
    }

    @Test
    public void totalIsCorrectForTwoProducts() {
        CartPage cart = addPhoneAndOpenCart();
        Assert.assertTrue(cart.hasProduct("Samsung galaxy s6"));

        HomePage home = new HomePage(driver);
        home.clickHome();
        home.openProduct("Nokia lumia 1520");
        new ProductPage(driver).addToCart();
        home.openCart();

        cart.waitForTotal("1180");
        cart.deleteProduct("Nokia lumia 1520");
        cart.waitForTotal("360");
    }

    @Test
    public void cartKeepsProductAfterRefresh() {
        CartPage cart = addPhoneAndOpenCart();
        Assert.assertTrue(cart.hasProduct("Samsung galaxy s6"));

        driver.navigate().refresh();
        Assert.assertTrue(cart.hasProduct("Samsung galaxy s6"));
    }
}
