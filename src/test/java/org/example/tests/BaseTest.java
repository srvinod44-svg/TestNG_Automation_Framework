package org.example.tests;

import org.example.POM.CartPage;
import org.example.POM.LoginPage;
import org.example.POM.ProductPage;
import org.example.utils.Browser;
import org.example.utils.ConfigReader;
import org.example.utils.WebDriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.MalformedURLException;
import java.net.URISyntaxException;

// this Base class should not be instantiated can be used as in child class so make it abstact
public abstract class BaseTest {

//     driver is always protected
    public WebDriver driver;
    ConfigReader configReader = new ConfigReader();
//    page object model classes
    protected LoginPage loginPage;
    protected ProductPage productPage;
    protected CartPage cartPage;


    @BeforeClass(alwaysRun = true) //if any exception occur it should run always
    public void setUp() throws MalformedURLException, URISyntaxException {
//        String name = "chrome"; // read this from xml file
        String name = configReader.getProperties("app.environment");
        Browser browser = Browser.valueOf(name.toUpperCase());
        driver = WebDriverFactory.createDriver(browser);
        driver.get(configReader.getProperties("app.url"));

        loginPage = new LoginPage(driver);
        loginPage.enterLoginCredentials(configReader.getProperties("app.userName"),configReader.getProperties("app.password"));
         productPage = new ProductPage(driver);
    }

    @AfterClass(alwaysRun = true) //if any exception occur it should run always
    public void tearDown(){
        if (driver != null)
        driver.close();
    }
}
