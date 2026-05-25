package org.example.POM;

import org.example.utils.E2E_CommonFunctions.ExplicitWait.Waits;
import org.example.utils.E2E_CommonFunctions.ScreenShotUtility.ScreenShotClass;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginPage {

    // private variables are not been used outside this class
    private WebDriver driver;
    Waits waits;

    //elements
    private By userNameField = By.id("user-name");
    private By passWordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.xpath("//button[@class=\"error-button\"]");
//    By headerText = By.xpath("//div[@class=\"app_logo\"]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        waits = new Waits(driver);
    }


    public void enterLoginCredentials(String userName, String passWord ){
        enterUserName(userName);
        enterPassWord(passWord);
//        clickLoginButton();
        loginBtn();
//        loginSuccessful();
        ScreenShotClass.getScreenShotForFullPage(driver);
    }

    // actions
    public void enterUserName(String userName){
         waits.waitElementToBeClickable(userNameField, 10);

        driver.findElement(userNameField).clear();
        driver.findElement(userNameField).sendKeys(userName);

        ScreenShotClass.getScreenShotForElement(driver, userNameField);
    }

    public void enterPassWord(String passWord){
//        waits.fluentWait(passWordField, 60, 10);
        waits.waitElementToBeClickable(userNameField, 30);

        driver.findElement(passWordField).clear();
        driver.findElement(passWordField).sendKeys(passWord);
    }

    public void loginBtn(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
//        driver.findElement(loginButton).click();
    }
    public ProductPage clickLoginButton(){
        driver.findElement(loginButton).click();
        if(errorMessageIsDisplayed()){
            throw new RuntimeException();
        }
        return new ProductPage(driver);
    }

    public boolean errorMessageIsDisplayed(){
        waits.waitVisibilityOfElementLocated(errorMessage,30);
        try {
            return driver.findElement(errorMessage).isDisplayed();

        }catch (NoSuchElementException e) {
            return false;
        }
    }
    public void loginSuccessful(){
//        Assert.assertEquals(driver.findElement(headerText).getText(), "Swag Labs");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }
}
