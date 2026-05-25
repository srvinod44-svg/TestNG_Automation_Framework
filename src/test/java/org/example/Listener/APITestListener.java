package org.example.Listener;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.restassured.mapper.ObjectMapper;
import io.restassured.response.Response;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class APITestListener implements ITestListener{

    private static final ExtentReports extentReports = new ExtentReports();
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    static {
//        create new report into spark report and attach into extent report
        ExtentSparkReporter sparkReport = new ExtentSparkReporter("target/extent-report.html");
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
            Response apiResponse = (Response) result.getTestContext().getAttribute("apiResponse");
            extentTest.get().pass("Test passes");
            extentTest.get().info("Response body: " +apiResponse.getBody().prettyPrint().toString());
        }
    }

    @Override
    public void onTestFailure(ITestResult result){
        if(extentTest.get() != null){
            extentTest.get().fail("Test failed : " +result.getThrowable());

//            retrieve request and response of API
            String apiRequest = (String)result.getTestContext().getAttribute("apiRequest");
            Response apiResponse = (Response)result.getTestContext().getAttribute("apiResponse");

            if(apiRequest != null && apiResponse != null){
                extentTest.get().info("request Details:" +apiRequest);
                extentTest.get().info("Response Details:" +apiResponse.getBody().prettyPrint());
                extentTest.get().info("Response Details:" +apiResponse.statusCode());
            }else {
                extentTest.get().info("API request and response details are not available");
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result){
        if(extentTest.get() != null){
            extentTest.get().fail("Test Skipped : " +result.getThrowable());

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

    public static ExtentTest getTest() {
        return extentTest.get();
    }

//    utility method to formate the Json for better readability
//    public String formateJson(){
//        try{
//            return new ObjectMapper().
//        }catch (){
//
//        }
//    }
}



