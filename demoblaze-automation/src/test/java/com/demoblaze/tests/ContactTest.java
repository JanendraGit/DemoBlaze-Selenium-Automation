package com.demoblaze.tests;

import com.demoblaze.base.BaseTest;
import com.demoblaze.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactTest extends BaseTest {

    @Test
    public void userCanSendContactMessage() {
        HomePage home = new HomePage(driver);
        home.sendContactMessage("test@example.com", "Test User", "Hello from automation");

        Assert.assertEquals(home.acceptAlert(), "Thanks for the message!!");
    }
}
