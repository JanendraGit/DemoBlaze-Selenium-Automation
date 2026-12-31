package com.demoblaze.tests;

import com.demoblaze.base.BaseTest;
import com.demoblaze.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

// Menu, About us popup and image slider
public class PageTest extends BaseTest {

    @Test
    public void homeLinkOpensHomePage() {
        HomePage home = new HomePage(driver);
        home.openCart();
        home.clickHome();

        Assert.assertTrue(home.isProductShown("Samsung galaxy s6"));
    }

    @Test
    public void aboutUsOpensAndCloses() {
        HomePage home = new HomePage(driver);
        home.openAboutUs();
        Assert.assertEquals(home.getAboutUsTitle(), "About us");

        home.closeAboutUs();
        Assert.assertTrue(home.isAboutUsClosed());
    }

    @Test
    public void sliderNextChangesImage() {
        HomePage home = new HomePage(driver);
        String image = home.getSliderImage();

        home.clickSliderNext();
        home.waitForSliderToChange(image);
    }

    @Test
    public void sliderPreviousChangesImage() {
        HomePage home = new HomePage(driver);
        String image = home.getSliderImage();

        home.clickSliderPrevious();
        home.waitForSliderToChange(image);
    }
}
