package org.example.utils.E2E_CommonFunctions.Listeners;

import org.example.utils.E2E_CommonFunctions.ScreenShotUtility.ScreenShotClass;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListenerClass implements ITestListener {

    @Override
    public void onTestStart(ITestResult result){
        System.out.println(result.getMethod().getMethodName() +" :test started");
    }

    @Override
    public void onTestSuccess(ITestResult result){
        System.out.println(": test pass :");
    }

    @Override
    public void onTestFailure(ITestResult result){
        System.out.println("test failed get screen shot  :");
        Object testClass = result.getInstance();
//        WebDriver driver = ((BaseTest) testClass).driver;
        WebDriver driver = (WebDriver) result.getTestContext().getAttribute("driver");
        if (driver != null){
            System.out.println("test failed get screen shot :");
            String screenShotName = result.getMethod().getMethodName();
            ScreenShotClass.getScreenShotForFullPage(driver, screenShotName);
        }else {
            System.out.println("driver is null");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result){
        System.out.println("test skipped :");
    }

    @Override
    public void onStart(ITestContext context){
        System.out.println("Execution started :");
    }

    @Override
    public void onFinish(ITestContext context){
        System.out.println("Execution finish :");
    }

}
