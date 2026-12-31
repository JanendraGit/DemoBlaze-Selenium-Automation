package com.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// Details page of one product
public class ProductPage extends BasePage {

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return getText(By.cssSelector("h2.name"));
    }

    public String getPrice() {
        return getText(By.cssSelector("h3.price-container"));
    }

    // Returns the popup message
    public String addToCart() {
        click(By.linkText("Add to cart"));
        return acceptAlert();
    }
}
