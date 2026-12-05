package com.qaportfolio.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qaportfolio.framework.base.BaseTest;
import com.qaportfolio.framework.data.User;
import com.qaportfolio.framework.pages.InventoryPage;
import com.qaportfolio.framework.pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test (groups = {"smoke"})
    public void standardUsercanLogin() {
        InventoryPage inventory= new LoginPage(driver()).open().loginAs(User.STANDARD);

        Assert.assertEquals(inventory.title(), "Products");
    }

    @Test 
    public void lockedOutUserSeesAnError() {
        LoginPage login= new LoginPage(driver()).open().loginExpectingFailure(User.LOCKED_OUT.username(), User.LOCKED_OUT.password());

        String message= login.errorMessage();
        Assert.assertTrue(message.contains("locked out"), "Unexpected error text: " + message);
    }
    
    @Test 
    public void wrongPasswordSeesAnError() {
        LoginPage login= new LoginPage(driver()).open().loginExpectingFailure(User.STANDARD.username(), "not-the-password");

        String message= login.errorMessage();
        Assert.assertTrue(message.contains("do not match"), "Unexpected error text: " + message);
    }

    @Test 
    public void emptyUsernameSeesAnError() {
        LoginPage login= new LoginPage(driver()).open().loginExpectingFailure("", User.STANDARD.password());

        String message= login.errorMessage();
        Assert.assertTrue(message.contains("Username is required"), "Unexpected error text: " + message);
    }
}
