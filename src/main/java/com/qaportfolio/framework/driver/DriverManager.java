package com.qaportfolio.framework.driver;

import org.openqa.selenium.WebDriver;

public final class DriverManager {
    
    private static final ThreadLocal<WebDriver> DRIVER= new ThreadLocal<>();

    public static void start() {
        if (DRIVER.get() != null) {
            throw new IllegalStateException(
                "A WebDriver is already running on thread" + Thread.currentThread().getName());
        }
        DRIVER.set(DriverFactory.create());
    }

    public static WebDriver getDriver() {
        WebDriver driver= DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException(
                "No WebDriver on thread" + Thread.currentThread().getName() + " Does the test class extend BaseTest?");
        }
        return driver;
    }

    public static void quit() {
        WebDriver driver= DRIVER.get();
        if (driver == null) {
            return ;
        }
        try {
            driver.quit();
        } finally {
            DRIVER.remove();
        }
    }
}
