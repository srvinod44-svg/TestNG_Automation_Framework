package org.example.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LogOutTest extends BaseTest {

    @Test
    public void testLogOut(){
        Assert.assertTrue(productPage.productTitleIsDisplayed("Sauce Labs Backpack"), "product title is not displayed");
        productPage.logOutBtn();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
    }
}
