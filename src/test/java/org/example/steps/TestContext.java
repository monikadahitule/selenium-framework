package org.example.steps;

import org.example.pages.CartPage;
import org.example.pages.LoginPage;
import org.example.pages.ProductPage;
import org.openqa.selenium.WebDriver;

public class TestContext {
    public WebDriver driver;
    public LoginPage loginPage;
    public ProductPage productPage;
    public CartPage cartPage;
}
