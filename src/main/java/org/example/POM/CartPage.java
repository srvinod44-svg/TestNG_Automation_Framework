package org.example.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    private WebDriver driver;

    public CartPage(WebDriver driver){
        this.driver = driver;

    }

    By removeBtn = By.xpath("//button[@id=\"remove-sauce-labs-backpack\"]");
    By checkOutBtn = By.xpath("//button[@id=\"checkout\"]");
    By continueShoppingBtn = By.xpath("//button[@id=\"continue-shopping\"]");


    public boolean isProductInCart(String productName){
        return driver.getPageSource().contains(productName);
    }

    public void removeProductFromCart(){
        driver.findElement(removeBtn).click();
    }





}
