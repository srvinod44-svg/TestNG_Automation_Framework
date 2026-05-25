package org.example.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    @Test
    public void testProductDetails(){
        Assert.assertTrue(productPage.productListIsDisplayed(), "product list is not displayed");
        Assert.assertTrue(productPage.ProductPriceDisplayed(), "product price is not displayed");
        Assert.assertTrue(productPage.productTitleIsDisplayed("Sauce Labs Backpack"), "product title is not displayed");
    }

    public void testAddToCart(){
        productPage.addProductToCart("Sauce Labs Backpack");

        productPage.isProductInCart("Sauce Labs Backpack");
    }
}
