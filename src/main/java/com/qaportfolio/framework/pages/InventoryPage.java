package com.qaportfolio.framework.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qaportfolio.framework.base.BasePage;

public class InventoryPage extends BasePage {

    private static final By TITLE= By.cssSelector("[data-test='title']");
    private static final By PRODUCT_NAMES= By.cssSelector("[data-test='inventory-item-name']");
    private static final By CART_BADGE= By.cssSelector("[data-test='shopping-cart-badge']");
    private static final By CART_LINK= By.cssSelector("[data-test='shopping-cart-link']");
    
    private static final String ADD_LABEL= "Add to cart";
    private static final String REMOVE_LABEL= "Remove";

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public InventoryPage waitUntilLoaded() {
        waitForUrlContains("inventory");
        visible(TITLE);
        return this;
    }

    public String title() {
        return textOf(TITLE);
    }
    
    public List<String> productNames() {
        return allTexts(PRODUCT_NAMES);
    }

    public int productCount() {
        return count(PRODUCT_NAMES);
    }

    public InventoryPage addToCart(String productName) {
        By button= buttonFor(productName);
        click(button);
        waitForText(button, REMOVE_LABEL);
        return this;
    }

    public InventoryPage removeFromCart(String productName) {
        By button= buttonFor(productName);
        click(button);
        waitForText(button, ADD_LABEL);
        return this;
    }

    public int cartCount() {
        return isDisplayed(CART_BADGE) ? Integer.parseInt(textOf(CART_BADGE)) : 0;
    }

    public CartPage openCart() {
        click(CART_LINK);
        return new CartPage(driver).waitUntilLoaded();
    }

    private static By buttonFor(String productName) {
        if (productName.contains("'")) {
            throw new IllegalArgumentException("Product names containing a quote are not supported: "+ productName);
        }
        return By.xpath("//div[contains(concat(' ', normalize-space(@class), ' '), ' inventory_item ')]"
            + "[.//*[@data-test='inventory-item-name' and normalize-space()='" + productName + "']]"
            + "//button");
    }
}
