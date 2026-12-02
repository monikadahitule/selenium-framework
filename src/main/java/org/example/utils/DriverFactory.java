package org.example.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class DriverFactory {
    public static WebDriver createDriver(){
        String browser = ConfigReader.get("browser").trim().toLowerCase();
        if(browser.equals("chrome")){
            ChromeOptions options = new ChromeOptions();
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled", false);
            prefs.put("profile.password_manager_leak_detection", false);
            options.addArguments("--start-maximized");
            options.setExperimentalOption("prefs", prefs);
            return new ChromeDriver(options);
        }
        if(browser.equals("edge")){
            return new EdgeDriver();
        }
        throw new IllegalArgumentException("Unsupported browser: " + browser);
    }
}
