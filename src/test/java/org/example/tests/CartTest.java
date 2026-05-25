package org.example.tests;

import org.example.POM.CartPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {
    CartPage cartPage;

    @Test
    public void testAddingProductToCart(){
        productPage.addProductToCart("Sauce Labs Backpack");
        cartPage = productPage.goToCart();
        Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Backpack"), "product is not added to cart");
    }

    @Test
    public void testRemoveProductFromCart(){
        cartPage.removeProductFromCart();

        Assert.assertFalse(cartPage.isProductInCart("Sauce Labs Backpack"));
    }
}
