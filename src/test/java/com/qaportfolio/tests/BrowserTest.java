package com.qaportfolio.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qaportfolio.framework.config.Browser;

public class BrowserTest {
    
    @DataProvider(name = "validNames")
    public Object[][] validNames() {
        return new Object[][] {
            {"chrome", Browser.CHROME},
            {"CHROME", Browser.CHROME},
            {"  Firefox ", Browser.FIREFOX},
            {"edge", Browser.EDGE},
        };
    }

    @Test (dataProvider = "validNames")
    public void parsesBrowserNamesIgnoringCaseAndSpaces(String input, Browser expected) {
        Assert.assertEquals(Browser.from(input), expected);
    }

    @DataProvider(name = "invalidNames")
    public Object[][] invalidNames() {
        return new Object[][] {{"safari"}, {""}, {"  "}};
    }

    @Test (dataProvider = "invalidNames")
    public void rejectUnKnownBrowserNames(String input) {
        try {
            Browser result= Browser.from(input);
            Assert.fail("Expected IllegalArgumentException for input '" + input + "' but got " + result);
        } catch (IllegalArgumentException expected) {
            // expected: the input was rejected
        }
        
    }
}
