package com.qaportfolio.framework.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.qaportfolio.framework.driver.DriverManager;

public abstract class BaseTest {
    
    @BeforeMethod (alwaysRun = true)
    public void startBrowser() {
        DriverManager.start();
    }

    @AfterMethod (alwaysRun = true)
    public void stopBrowser() {
        DriverManager.quit();
    }

    protected WebDriver driver() {
        return DriverManager.getDriver();
    }
}
