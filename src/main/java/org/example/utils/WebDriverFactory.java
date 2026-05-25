package org.example.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;

public class WebDriverFactory {

//    use system properties to determine remote execution
    private static String remote = System.getProperty("remote");
    private static String hubUrl = "http://localhost:4444/wd/hub";

    public WebDriverFactory(){}

//    functions which will create driver instance
    public static WebDriver createDriver(Browser browser) throws MalformedURLException, URISyntaxException {
        WebDriver driver;
        if("true".equalsIgnoreCase(remote)){
            driver = getRemoteWebDrive(browser);
        }else {
            driver = getLocalWebDriver(browser);
        }
        return driver;
    }

//    Local
    public static WebDriver getLocalWebDriver(Browser browser){
        WebDriver driver;

        switch (browser){
            case EDGE:
                driver = new EdgeDriver();
                break;

            case FIREFOX:
                driver = new FirefoxDriver();
                break;

            default:
                driver= new ChromeDriver();
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;
    }

//    remote
    public static WebDriver getRemoteWebDrive(Browser browser) throws MalformedURLException, URISyntaxException {
        WebDriver driver;

        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(browser.getBrowserName());
        driver = new RemoteWebDriver(new URL(hubUrl).toURI().toURL(),capabilities);
        return driver;
    }

}
