package com.qaportfolio.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.qaportfolio.framework.base.BaseTest;
import com.qaportfolio.framework.config.Config;

public class SmokeTest extends BaseTest {

   
    @Test
    public void standardUserCanLogIn() {
        driver().get(Config.baseUrl());
        driver().findElement(By.id("user-name")).sendKeys("standard_user");
        driver().findElement(By.id("password")).sendKeys("secret_sauce");
        driver().findElement(By.id("login-button")).click();

        Assert.assertTrue(driver().getCurrentUrl().contains("inventory"),
                "Expected to land on the inventory page but was: " + driver().getCurrentUrl());
    }

}