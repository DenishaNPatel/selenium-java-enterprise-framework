package com.qaportfolio.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qaportfolio.framework.base.BaseTest;
import com.qaportfolio.framework.data.User;
import com.qaportfolio.framework.pages.InventoryPage;
import com.qaportfolio.framework.pages.LoginPage;

public class InventoryTest extends BaseTest {

    private static final String BACKPACK= "Sauce Labs Backpack";
    private static final String BIKE_LIGHT= "Sauce Labs Bike Light";

    private InventoryPage inventory;

    @BeforeMethod (alwaysRun = true)
    public void login() {
        inventory= new LoginPage(driver()).open().loginAs(User.STANDARD);
    }

    @Test
    public void showAllProducts() {
        Assert.assertEquals(inventory.productCount(), 6, "Products shown: "+ inventory.productNames());
    }

    @Test (groups = {"smoke"})
    public void addingProductShowsItOnTheCartBadge() {
        inventory.addToCart(BACKPACK);

        Assert.assertEquals(inventory.cartCount(), 1);
    }

    @Test 
    public void addingTwoProductsCountsBoth() {
        inventory.addToCart(BACKPACK).addToCart(BIKE_LIGHT);

         Assert.assertEquals(inventory.cartCount(), 2);
    }

    @Test 
    public void removingTheOnlyProductClearsTheBadge() {
        inventory.addToCart(BACKPACK).removeFromCart(BACKPACK);

         Assert.assertEquals(inventory.cartCount(), 0);
    }
}
