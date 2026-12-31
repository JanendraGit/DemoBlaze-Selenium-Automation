package com.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

// Cart page and the Place Order form
public class CartPage extends BasePage {

    private final By rows = By.cssSelector("#tbodyid tr");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean hasProduct(String productName) {
        return isVisible(By.xpath("//tbody[@id='tbodyid']//td[text()='" + productName + "']"));
    }

    public String getTotal() {
        return getText(By.id("totalp"));
    }

    public void deleteFirstProduct() {
        click(By.linkText("Delete"));
    }

    public boolean isEmpty() {
        wait.until(ExpectedConditions.numberOfElementsToBe(rows, 0));
        return true;
    }

    public void openOrderForm() {
        click(By.xpath("//button[text()='Place Order']"));
    }

    public void fillOrderForm(String name, String country, String city, String card, String month, String year) {
        type(By.id("name"), name);
        type(By.id("country"), country);
        type(By.id("city"), city);
        type(By.id("card"), card);
        type(By.id("month"), month);
        type(By.id("year"), year);
    }

    public void clickPurchase() {
        click(By.xpath("//button[text()='Purchase']"));
    }

    public String getConfirmationTitle() {
        return getText(By.cssSelector(".sweet-alert h2"));
    }

    public void deleteProduct(String productName) {
        click(By.xpath("//tr[td[text()='" + productName + "']]//a[text()='Delete']"));
    }

    public void waitForTotal(String total) {
        wait.until(ExpectedConditions.textToBe(By.id("totalp"), total));
    }

    public String getConfirmationDetails() {
        return getText(By.cssSelector(".sweet-alert p"));
    }

    public void confirmOrder() {
        click(By.cssSelector(".sweet-alert button.confirm"));
    }

    public void closeOrderForm() {
        click(By.cssSelector("#orderModal .modal-footer .btn-secondary"));
    }

    public boolean isOrderFormClosed() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("orderModal")));
    }
}
