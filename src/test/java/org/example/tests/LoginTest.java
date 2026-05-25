package org.example.tests;

import org.example.Listener.TestListener;
import org.example.Listener.TestListenerClas;
import org.example.utils.E2E_CommonFunctions.Listeners.TestListenerClass;
import org.example.utils.E2E_CommonFunctions.ScreenShotUtility.ScreenShotClass;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Listeners(TestListener.class)
public class LoginTest extends BaseTest{

    @Test(priority = 1)
    public void POM_loginTest(){
//        ExtentTest test = TestListener.getText();

//        test.log(Status.INFO, "starting Test: testLoginSuccess");
        assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");

//        test.log(Status.INFO, "starting Test: verifying product page is displayed");
        Assert.assertTrue(productPage.productPageIsDisplayed(), "product page is not displayed");

//        test.log(Status.PASS, "starting Test: product page is displayed");


//                verify page URL
        String currentURL = productPage.getCurrentURL();
        assertEquals(currentURL, "https://www.saucedemo.com/inventory.html", "url is not expected");

//        verify product list is displayed
        assertTrue(productPage.productListIsDisplayed(), "product list is not displayed");
//        test.log(status.INFO, "starting Test: test loginTest is passed successfully");

    }

    @Test(priority = 2)
    public void testLoginFailure(){
        productPage.logOutBtn();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        loginPage.enterLoginCredentials("standard_user","wrong_password");
//        try {
            loginPage.loginBtn();
//        }catch (Exception e){
//            System.out.println("exception is " +e.getMessage());
//        }

        Assert.assertTrue(loginPage.errorMessageIsDisplayed());
    }
}










//////li[@class='j1ei8c']//following-sibling::span[@data-text='Account']
//@Test
//public void getDropDownList() {
//    WebDriver driver1 = new ChromeDriver();
//    driver1.get("https://www.google.com/?zx=1779100746951");
//    driver1.manage().window().maximize();
//    driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//    WebElement icon = driver1.findElement(By.xpath("//a[@aria-label='Google apps']"));
//    Assert.assertTrue(icon.isDisplayed());
//    icon.click();
//    driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
////         List<WebElement> element = driver1.findElements(By.xpath("//li[@class='j1ei8c']//following-sibling::span"));
//    WebElement element  = driver1.findElement(By.xpath("//li[@class='j1ei8c']//following-sibling::span[@data-text='Account']"));
//    WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(30));
//    wait.until(ExpectedConditions.elementToBeClickable(element));
//    Assert.assertTrue(element.isDisplayed());
////         for (WebElement webElement : element) {
//
//    System.out.println("element text is :" + element.getText());
////         }
//}
