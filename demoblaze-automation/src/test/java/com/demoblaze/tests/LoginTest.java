package com.demoblaze.tests;

import com.demoblaze.base.BaseTest;
import com.demoblaze.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private final String password = "Test@123";

    // A new username every time, because a username can be used only once
    private String newUsername() {
        return "qauser" + System.currentTimeMillis();
    }

    private String createUser(HomePage home) {
        String username = newUsername();
        home.signUp(username, password);
        Assert.assertEquals(home.acceptAlert(), "Sign up successful.");
        driver.navigate().refresh();
        return username;
    }

    @Test
    public void userCanSignUp() {
        createUser(new HomePage(driver));
    }

    @Test
    public void userCanLogInAndLogOut() {
        HomePage home = new HomePage(driver);
        String username = createUser(home);

        home.logIn(username, password);
        Assert.assertEquals(home.getWelcomeText(), "Welcome " + username);

        home.logOut();
        Assert.assertTrue(home.isLoginLinkVisible());
    }

    @Test
    public void wrongPasswordShowsError() {
        HomePage home = new HomePage(driver);
        String username = createUser(home);

        home.logIn(username, "WrongPassword");
        Assert.assertEquals(home.acceptAlert(), "Wrong password.");
    }

    @Test
    public void existingUsernameIsRejected() {
        HomePage home = new HomePage(driver);
        String username = createUser(home);

        home.signUp(username, password);
        Assert.assertEquals(home.acceptAlert(), "This user already exist.");
    }

    @Test
    public void emptySignUpIsRejected() {
        HomePage home = new HomePage(driver);
        home.signUp("", "");
        Assert.assertEquals(home.acceptAlert(), "Please fill out Username and Password.");
    }

    @Test
    public void emptyLoginIsRejected() {
        HomePage home = new HomePage(driver);
        home.logIn("", "");
        Assert.assertEquals(home.acceptAlert(), "Please fill out Username and Password.");
    }

    @Test
    public void unknownUserCannotLogIn() {
        HomePage home = new HomePage(driver);
        home.logIn(newUsername() + "none", password);
        Assert.assertEquals(home.acceptAlert(), "User does not exist.");
    }
}
