package com.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

// Top menu, sign up, log in, contact form and product list
public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void signUp(String username, String password) {
        click(By.id("signin2"));
        type(By.id("sign-username"), username);
        type(By.id("sign-password"), password);
        click(By.xpath("//button[text()='Sign up']"));
    }

    public void logIn(String username, String password) {
        click(By.id("login2"));
        type(By.id("loginusername"), username);
        type(By.id("loginpassword"), password);
        click(By.xpath("//button[text()='Log in']"));
    }

    public void logOut() {
        click(By.id("logout2"));
    }

    public String getWelcomeText() {
        return getText(By.id("nameofuser"));
    }

    public boolean isLoginLinkVisible() {
        return isVisible(By.id("login2"));
    }

    // category must be: Phones, Laptops or Monitors
    public void selectCategory(String category) {
        // Wait for the first product list, so it does not overwrite our choice
        isVisible(By.cssSelector("#tbodyid .hrefch"));
        click(By.linkText(category));
    }

    public void openProduct(String productName) {
        click(By.linkText(productName));
    }

    public boolean isProductShown(String productName) {
        return isVisible(By.linkText(productName));
    }

    public boolean isProductHidden(String productName) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(By.linkText(productName)));
    }

    public void sendContactMessage(String email, String name, String message) {
        click(By.linkText("Contact"));
        type(By.id("recipient-email"), email);
        type(By.id("recipient-name"), name);
        type(By.id("message-text"), message);
        click(By.xpath("//button[text()='Send message']"));
    }

    public void openCart() {
        click(By.id("cartur"));
    }

    public void clickHome() {
        click(By.partialLinkText("Home"));
    }

    public void openAboutUs() {
        click(By.linkText("About us"));
    }

    public String getAboutUsTitle() {
        return getText(By.id("videoModalLabel"));
    }

    public void closeAboutUs() {
        click(By.cssSelector("#videoModal .modal-footer button"));
    }

    public boolean isAboutUsClosed() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("videoModal")));
    }

    public String getSliderImage() {
        return driver.findElement(By.cssSelector(".carousel-item.active img")).getDomAttribute("src");
    }

    public void clickSliderNext() {
        click(By.cssSelector(".carousel-control-next"));
    }

    public void clickSliderPrevious() {
        click(By.cssSelector(".carousel-control-prev"));
    }

    public void waitForSliderToChange(String oldImage) {
        wait.ignoring(NoSuchElementException.class)
            .ignoring(StaleElementReferenceException.class)
            .until(d -> !getSliderImage().equals(oldImage));
    }

    public String getFirstProductName() {
        return getText(By.cssSelector("#tbodyid .hrefch"));
    }

    // The list reloads, so wait until the first product is different
    public void waitForFirstProductToChange(String oldName) {
        wait.ignoring(StaleElementReferenceException.class)
            .until(d -> !d.findElement(By.cssSelector("#tbodyid .hrefch")).getText().equals(oldName));
    }

    public void clickNextProducts() {
        click(By.id("next2"));
    }

    public void clickPreviousProducts() {
        click(By.id("prev2"));
    }
}
