package org.example.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.example.pages.LoginPage;
import org.example.utils.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {
    private final TestContext context;

    public Hooks(TestContext context){
        this.context = context;
    }
    @Before
    public void setUp(){
        context.driver = DriverFactory.createDriver();
        context.loginPage = new LoginPage(context.driver);
    }
    @After
    public void tearDown(Scenario scenario){
        if(scenario.isFailed()){
            byte[] png = ((TakesScreenshot) context.driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(png,"image/png",scenario.getName());
        }
        context.driver.quit();
    }
}
