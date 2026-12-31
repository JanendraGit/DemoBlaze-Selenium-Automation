package com.demoblaze.tests;

import com.demoblaze.base.BaseTest;
import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    @Test
    public void categoryShowsOnlyItsProducts() {
        HomePage home = new HomePage(driver);
        home.selectCategory("Laptops");

        Assert.assertTrue(home.isProductShown("Sony vaio i5"));
        Assert.assertTrue(home.isProductHidden("Samsung galaxy s6"));
    }

    @Test
    public void productPageShowsNameAndPrice() {
        new HomePage(driver).openProduct("Samsung galaxy s6");

        ProductPage product = new ProductPage(driver);
        Assert.assertEquals(product.getProductName(), "Samsung galaxy s6");
        Assert.assertTrue(product.getPrice().contains("$360"));
    }

    @Test
    public void phonesCategoryWorks() {
        HomePage home = new HomePage(driver);
        home.selectCategory("Phones");

        Assert.assertTrue(home.isProductShown("Samsung galaxy s6"));
        Assert.assertTrue(home.isProductHidden("Sony vaio i5"));
    }

    @Test
    public void monitorsCategoryWorks() {
        HomePage home = new HomePage(driver);
        home.selectCategory("Monitors");

        Assert.assertTrue(home.isProductShown("Apple monitor 24"));
        Assert.assertTrue(home.isProductHidden("Samsung galaxy s6"));
    }

    @Test
    public void nextAndPreviousButtonsChangeProducts() {
        HomePage home = new HomePage(driver);
        String firstPage = home.getFirstProductName();

        home.clickNextProducts();
        home.waitForFirstProductToChange(firstPage);
        String secondPage = home.getFirstProductName();

        home.clickPreviousProducts();
        home.waitForFirstProductToChange(secondPage);
    }
}
