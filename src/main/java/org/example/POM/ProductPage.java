package org.example.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class ProductPage {

    private WebDriver driver;

//    its own driver is initialised using driver instants
    public ProductPage(WebDriver driver){
        this.driver = driver;
    }

//    below are static webElement so we keeping here
    private By bagPackCartBtn = By.xpath("//button[@id=\"add-to-cart-sauce-labs-backpack\"]");
    private By productList = By.xpath("//div[@class=\"inventory_item_name \"]");
//    private By bagPackItemPrice = By.xpath("//div[text()=\"29.99\"]");
    private By menuButton = By.xpath("//button[@id=\"react-burger-menu-btn\"]");
    private By cartLink = By.xpath("//a[@class=\"shopping_cart_link\"]");
    private By logOutBtn = By.xpath("//a[@id=\"logout_sidebar_link\"]");


    public boolean productPageIsDisplayed(){
        return driver.findElement(bagPackCartBtn).isDisplayed();
    }

    public boolean productListIsDisplayed(){
        return !driver.findElements(productList).isEmpty();
    }

    public String getCurrentURL(){
        return driver.getCurrentUrl();
    }

    public void clickAddToCart(){
        driver.findElement(bagPackCartBtn).click();
    }

//    below are dynamic web element
    public void addProductToCart(String productName){
        driver.findElement(By.xpath("//div[text()=\""+productName+"\"]/parent::a/parent::div/following-sibling::div/button")).click();
    }

    public boolean productTitleIsDisplayed(String productName){
        return driver.findElement(By.xpath("//div[text()=\""+productName+"\"]")).isDisplayed();
    }

    public String isProductPriceDisplayed(){
        return driver.findElement(By.xpath("//div[text()=\"Sauce Labs Backpack\"]/parent::a/parent::div/following-sibling::div/div")).getText();
    }


    public boolean ProductPriceDisplayed(){
        return driver.findElement(By.xpath("//div[text()=\"Sauce Labs Backpack\"]/parent::a/parent::div/following-sibling::div/div")).isDisplayed();
    }

    public boolean isProductInCart(String productName){
        driver.findElement(cartLink).click();
        return driver.getPageSource().contains(productName);
    }

    public CartPage goToCart(){
        driver.findElement(cartLink).click();
        return new CartPage(driver);
    }
    public void logOutBtn(){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(menuButton)).click();
            driver.findElement(logOutBtn).click();

        }catch (Exception e) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(menuButton)).click();
            driver.findElement(logOutBtn).click();        }
    }
}
