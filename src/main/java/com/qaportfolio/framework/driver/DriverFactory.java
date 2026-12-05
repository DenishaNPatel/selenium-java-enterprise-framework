package com.qaportfolio.framework.driver;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.qaportfolio.framework.config.Browser;
import com.qaportfolio.framework.config.Config;

import java.net.URL;
import java.time.Duration;
import java.util.Map;
import java.util.Optional;

public final class DriverFactory {
    
    private static final Dimension WINDOW_SIZE= new Dimension(1920,1080);

    private DriverFactory() {}

    public static WebDriver create() {
        Browser browser= Config.browser();
        boolean headless= Config.headless();
        Optional<URL> grid= Config.gridUrl();

        WebDriver driver= switch (browser) {
            case CHROME -> {
                ChromeOptions options= chromeOptions(headless);
                yield grid.isPresent() ? remote(grid.get(), options) : new ChromeDriver(options);
            }
            case FIREFOX -> {
                FirefoxOptions options= firefoxOptions(headless);
                yield grid.isPresent() ? remote(grid.get(), options) : new FirefoxDriver(options);
            }
            case EDGE -> {
                EdgeOptions options= edgeOptions(headless);
                yield grid.isPresent() ? remote(grid.get(), options) : new EdgeDriver(options);
            }
        };

        driver.manage().window().setSize(WINDOW_SIZE);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        return driver;
    }

    private static WebDriver remote(URL gridUrl, Capabilities options) {
        return new RemoteWebDriver(gridUrl, options);
    }

    private static ChromeOptions chromeOptions(boolean headless) {
        ChromeOptions options= new ChromeOptions();
        options.setExperimentalOption("prefs", Map.of(
            "credentials_enable_service", false,
            "profile.password_manager_enabled", false,
            "profile.password_manager_leak_detection", false));
        if ((headless)) {
           options.addArguments("--headless=new"); 
        }
        return options;
    }

    private static FirefoxOptions firefoxOptions(boolean headless) {
        FirefoxOptions options= new FirefoxOptions();
        options.addPreference("signon.rememberSignons",false);
        if ((headless)) {
           options.addArguments("--headless"); 
        }
        return options;
    }

    private static EdgeOptions edgeOptions(boolean headless) {
        EdgeOptions options= new EdgeOptions();
        if ((headless)) {
           options.addArguments("--headless=new"); 
        }
        return options;
    }
}
