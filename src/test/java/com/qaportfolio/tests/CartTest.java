package com.qaportfolio.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qaportfolio.framework.base.BaseTest;
import com.qaportfolio.framework.data.User;
import com.qaportfolio.framework.pages.CartPage;
import com.qaportfolio.framework.pages.InventoryPage;
import com.qaportfolio.framework.pages.LoginPage;

public class CartTest extends BaseTest {

    private InventoryPage inventory;

    @BeforeMethod (alwaysRun = true)
    public void login() {
        inventory= new LoginPage(driver()).open().loginAs(User.STANDARD);
    }
    
    @Test 
    public void addedProductAppearsInTheCart() {
        CartPage cart= inventory.addToCart("Sauce Labs Backpack").openCart();

        Assert.assertEquals(cart.itemNames(), java.util.List.of("Sauce Labs Backpack"));
    }

    @Test 
    public void newCartIsEmpty() {
        CartPage cart= inventory.openCart();

        Assert.assertTrue(cart.itemNames().isEmpty(), "unexpected items: "+ cart.itemNames());
    }
}
