//package org.example.tests.api;
//
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.Status;
//import io.restassured.response.Response;
//import org.example.API.APIClient;
//import org.example.Listener.APITestListener;
//import org.testng.Assert;
//import org.testng.ITestContext;
//import org.testng.annotations.Test;
//
//public class APITests {
//
//    private static final String PET_ID = "6789";
//    private static final ThreadLocal<ExtentReports> extentTest = new ThreadLocal<>();
//
//
//    @Test
//    public void testGETRequest(ITestContext context){
//        ExtentTest test = APITestListener.getTest();
////        extentTest.set(test);
//
//        test.log(Status.INFO, "sending get request to retrieve pet with ID" +PET_ID);
//        Response response = APIClient.get("/" +PET_ID);
//
////        store Request and Response in the context for failure handling
//        context.setAttribute("apiRequest", "/pet/" +PET_ID);
//        context.setAttribute("apiResponse", response);
//
//        test.log(Status.INFO, "response recieved with status code " +response.statusCode());
//
//        Assert.assertEquals(response.statusCode(), 200);
//        Assert.assertEquals(response.path("name").toString(), "doggie-restassured");
//        test.log(Status.PASS, "pet retrieved successfully with ID " +PET_ID);
//    }
//}
