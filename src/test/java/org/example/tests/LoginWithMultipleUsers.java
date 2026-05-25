package org.example.tests;

import org.example.POM.LoginPage;
import org.example.utils.Browser;
import org.example.utils.ConfigReader;
import org.example.utils.WebDriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URISyntaxException;

public class LoginWithMultipleUsers {

//    LoginPage loginPage;
    WebDriver driver;
    LoginPage loginPage;
    ConfigReader configReader = new ConfigReader();

    @Test(dataProvider = "userData")
    public void testLoginWithMultipleUser(String userName, String passWord) throws MalformedURLException, URISyntaxException {
        String name = configReader.getProperties("app.environment");
        Browser browser = Browser.valueOf(name.toUpperCase());
        driver = WebDriverFactory.createDriver(browser);
        driver.get(configReader.getProperties("app.url"));

        loginPage = new LoginPage(driver);
        loginPage.enterLoginCredentials(userName, passWord);
        loginPage.loginSuccessful();
    }

    @DataProvider(name = "userData")
    public static Object[] UserData(){
          return new Object[][]  {
            {"standard_user","secret_sauce"},
            {"locked_out_user","secret_sauce"},
            {"problem_user","secret_sauce"},
            {"performance_glitch_user","secret_sauce"},
            {"error_user","secret_sauce"},
            {"visual_user","secret_sauce"},
        };
    }
}
