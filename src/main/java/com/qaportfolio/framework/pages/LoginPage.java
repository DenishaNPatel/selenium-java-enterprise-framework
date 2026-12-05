package com.qaportfolio.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qaportfolio.framework.base.BasePage;
import com.qaportfolio.framework.config.Config;
import com.qaportfolio.framework.data.User;

public class LoginPage extends BasePage {

    private static final By USERNAME= By.cssSelector("[data-test='username']");
    private static final By PASSWORD= By.cssSelector("[data-test='password']");
    private static final By LOGIN_BUTTON= By.cssSelector("[data-test='login-button']");
    private static final By ERROR= By.cssSelector("[data-test='error']");
    
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(Config.baseUrl());
        visible(LOGIN_BUTTON);
        return this;
    }

    public InventoryPage loginAs(User user) {
        submit(user.username(),user.password());
        return new InventoryPage(driver).waitUntilLoaded();
    }

    public LoginPage loginExpectingFailure(String username, String password) {
        submit(username, password);
        visible(ERROR);
        return this;
    }

    public String errorMessage() {
        return textOf(ERROR);
    }

    private void submit(String username, String password) {
        type(USERNAME, username);
        type(PASSWORD, password);
        click(LOGIN_BUTTON);
    }
}
