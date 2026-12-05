package com.qaportfolio.framework.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qaportfolio.framework.base.BasePage;

public class CartPage extends BasePage {

    private static final By TITLE= By.cssSelector("[data-test='title']");
    private static final By ITEM_NAMES= By.cssSelector("[data-test='inventory-item-name']");
    
    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage waitUntilLoaded() {
        waitForUrlContains("cart");
        visible(TITLE);
        return this;
    }

    public String title() {
        return textOf(TITLE);
    }

    public List<String> itemNames() {
        return allTexts(ITEM_NAMES);
    }
}
