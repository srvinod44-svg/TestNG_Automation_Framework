package org.example.Listener;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.example.utils.E2E_CommonFunctions.ScreenShotUtility.ScreenShotClass;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static final ExtentReports extentReports = new ExtentReports();
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    static {
//        create new report into spark report and attach into extent report
        ExtentSparkReporter sparkReport = new ExtentSparkReporter(System.getProperty("user.dir") +"\\vinod-extent-report.html");
        extentReports.attachReporter(sparkReport);
    }

    @Override
    public void onTestStart(ITestResult result){
        ExtentTest test = extentReports.createTest(result.getMethod().getMethodName());
        extentTest.set(test);
        test.info("test started : " +result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result){
        if(extentTest.get() != null){
            extentTest.get().pass("Test passes");
        }
    }

    @Override
    public void onTestFailure(ITestResult result){
        if(extentTest.get() != null){
            extentTest.get().fail("Test failed : " +result.getThrowable());
            WebDriver driver = (WebDriver) result.getTestContext().getAttribute("driver");

            if (driver!= null){
                String screenshotPath = ScreenShotClass.getScreenShotForPage(driver, result.getMethod().getMethodName());
                extentTest.get().addScreenCaptureFromPath(screenshotPath.replace("target", ""));
            }else {
                extentTest.get().info("driver instance is null unable to capture screenshot");
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result){
        if(extentTest.get() != null){
            extentTest.get().skip("Test Skipped : " +result.getThrowable());

        }
    }

    @Override
    public void onFinish(ITestContext context){
        extentReports.flush();
    }

    @Override
    public void onStart(ITestContext context){
        // no implementation needed
    }

    public static ExtentTest getText() {
        return extentTest.get();
    }
}


