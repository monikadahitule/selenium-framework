package org.example.tests;

import org.example.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;


public class LoginTests extends BaseTest {

    @Test
    public void validLoginOpensProductsPage() {
        // 1. type the username and password, click the login button
        loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));
        // 2. check the URL
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }

    @Test
    public void wrongPasswordShowsError() {
        loginPage.login("standard_user", "secret_sauce1");
        String errorText = loginPage.getErrorMessage();
        Assert.assertTrue(errorText.contains("do not match"), "Error message should say the credentials do not match, but it was:" + errorText);
    }

    @Test
    public void emptyUsernameShowsError() {
        loginPage.login("", "secret_sauce1");
        String errorText = loginPage.getErrorMessage();
        Assert.assertTrue(errorText.contains("Username is required"), "Error message should say the Username is required, but it was:" + errorText);
    }

    @Test
    public void lockedOutUserShowsError() {
        loginPage.login("locked_out_user", "secret_sauce");
        String errorText = loginPage.getErrorMessage();
        Assert.assertTrue(errorText.contains("locked out"),"Error should say locked out but it was" + errorText);
    }
}