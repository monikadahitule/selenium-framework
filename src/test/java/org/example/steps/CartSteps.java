package org.example.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class CartSteps {
    private final TestContext context;
    public CartSteps(TestContext context){
        this.context = context;
    }

    @Then("the product page shows {int} products")
    public void theProductPageShowsProducts(int expectedCount) {
        Assert.assertEquals(context.productPage.getProductNames().size(),expectedCount,"Number of products on the page should be " + expectedCount);
    }

    @Then("the cart count is {int}")
    public void theCartCountIs(int expectedCount) {
        Assert.assertEquals(context.productPage.getCartCount(),expectedCount,"Cart count should be " + expectedCount);
    }

    @When("the user adds {string} to the cart")
    public void theUserAddsToTheCart(String productName) {
        context.productPage.addToCart(productName);
    }

    @When("the user removes {string} from the cart")
    public void theUserRemovesFromTheCart(String productName) {
        context.productPage.removeFromCart(productName);
    }

    @When("the user opens the cart")
    public void theUserOpensTheCart() {
        context.cartPage.openCart();
    }

    @Then("the cart contains {string}")
    public void theCartContains(String productName) {
        Assert.assertListContainsObject(context.cartPage.getItemNames(),productName,"Cart should contain " + productName);
    }

}