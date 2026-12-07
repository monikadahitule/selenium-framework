package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage {
    private final WebDriver driver;
    private final By shoppingCartId = By.id("shopping_cart_container");
    private final By productNames = By.className("inventory_item_name");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver){
        this.driver = driver;
    }
    public void openCart(){
        driver.findElement(shoppingCartId).click();
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(checkoutButton));
    }
    public List<String> getItemNames(){
        List<String> itemNames = driver.findElements(productNames).stream().map(WebElement::getText).toList();
        return itemNames;
    }
}
