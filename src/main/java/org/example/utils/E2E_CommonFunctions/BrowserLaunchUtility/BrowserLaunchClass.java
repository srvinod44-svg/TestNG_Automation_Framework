package org.example.utils.E2E_CommonFunctions.BrowserLaunchUtility;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserLaunchClass {

    private static WebDriver driver;
    public static WebDriver selectBrowser(String browserName){

        switch (browserName.toLowerCase()){

            case "chrome":
//                setup chrome driver automatically
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;

            default:
                throw new IllegalArgumentException("invalid browser name :");
        }

        return driver;
    }

    public static void tearDown(){
        if (driver!= null) {
            driver.close();
        }
    }
}
