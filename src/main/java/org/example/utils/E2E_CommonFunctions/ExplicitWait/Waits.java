package org.example.utils.E2E_CommonFunctions.ExplicitWait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

public class Waits {

    private WebDriver driver ;

    public Waits(WebDriver driver){
        this.driver = driver;
    }

    //    explicit waits
    public void waitElementToBeClickable(By locator, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
            wait.until(ExpectedConditions.elementToBeClickable(locator));
            System.out.println("element is clickable :");
        }catch (Exception e){
            System.out.println("exception is :" +e.getMessage());
        }
    }

    public void waitVisibilityOfElementLocated(By locator, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            System.out.println("element is visible :");
        }catch (Exception e){
            System.out.println("exception is :" +e.getMessage());
        }
    }

    //    fluent wait
    public void fluentWait(By locator, int timeOut, int polling){
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeOut))
                .pollingEvery(Duration.ofSeconds(polling))
                .ignoring(NoSuchElementException.class);

        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    //    wait alert
    public void waitForAlert(int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
            wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("element is visible :");
        }catch (Exception e){
            System.out.println("exception is :" +e.getMessage());
        }
    }

    //    wait title
    public void waitForTitle(String title, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
            wait.until(ExpectedConditions.titleContains(title));
            System.out.println("element is visible :");
        }catch (Exception e){
            System.out.println("exception is :" +e.getMessage());
        }
    }

}

