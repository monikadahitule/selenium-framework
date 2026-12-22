package org.example.tests;

import org.example.pages.CartPage;
import org.example.pages.ProductPage;
import org.example.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
/* product page and cart page scenarios */

public class CartTests extends  BaseTest{
    private ProductPage productpage;
    private CartPage cartpage;

    @BeforeMethod
    public void initPage(){
        loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));
        productpage = new ProductPage(driver);
        cartpage = new CartPage(driver);
    }

    @Test
    public void productsPageShowsSixProducts(){

        Assert.assertEquals(productpage.getProductNames().size(),6,"Product names should be 6 but its showing no "+productpage.getProductNames().size());

    }

    @Test
    public void cartIsEmptyAtStart(){
        Assert.assertEquals(productpage.getCartCount(),0,"Cart count should be 0 at start but got " + productpage.getCartCount());

    }

    @Test
    public void addingOneProductUpdatesCartCount(){
        productpage.addToCart("Sauce Labs Backpack");
        Assert.assertEquals(productpage.getCartCount(),1,"Cart count should be 1 after adding one product");
    }

    @Test
    public void addingTwoProductsUpdatesCartCount(){
        productpage.addToCart("Sauce Labs Backpack");
        productpage.addToCart("Sauce Labs Bike Light");
        Assert.assertEquals(productpage.getCartCount(),2,"Cart count should be 2 after adding 2 products");
    }

    @Test
    public void removingOneProductUpdatesCartCount(){
        productpage.addToCart("Sauce Labs Backpack");
        productpage.removeFromCart("Sauce Labs Backpack");
        Assert.assertEquals(productpage.getCartCount(),0,"Cart count should be 0 after adding and removing a product");
    }

    @Test
    public void addedProductAppearsInCart(){
        productpage.addToCart("Sauce Labs Backpack");
        cartpage.openCart();
        Assert.assertTrue(cartpage.getItemNames().contains("Sauce Labs Backpack"),"Cart item list should contain product name : Sauce Labs Backpack");
    }
}
