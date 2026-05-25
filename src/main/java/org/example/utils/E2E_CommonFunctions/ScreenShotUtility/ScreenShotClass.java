package org.example.utils.E2E_CommonFunctions.ScreenShotUtility;

import org.apache.commons.io.FileUtils;
import org.example.POM.LoginPage;
import org.openqa.selenium.*;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.FileFilter;
import java.io.IOException;

public class ScreenShotClass {
//
//    private WebDriver driver;
//
//    public ScreenShotClass(WebDriver driver){
//        this.driver = driver;
//    }


    public static void getScreenShotForElement(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        File srcFile = element.getScreenshotAs(OutputType.FILE);

        try {
            File destinationFile = new File(System.getProperty("user.dir") + "\\ScreenShots.png");
            if (destinationFile.createNewFile()){
                System.out.println("file is created");
            }
                FileUtils.copyFile(srcFile, destinationFile);
        }catch (IOException e){
            System.out.println("Io Exception");
        }
    }

    public static void getScreenShotForFullPage(WebDriver driver) {
        File srcFile =  ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destinationFile = new File(System.getProperty("user.dir") + "\\ScreenShots.png");
        try {
            FileUtils.copyFile(srcFile, destinationFile);
        }catch (IOException e){
            System.out.println("Io Exception");
        }
    }

    public static void getScreenShotForFullPage(WebDriver driver, String name) {
        File srcFile =  ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String screenShotName = "\\" +name;
        File destinationFile = new File(System.getProperty("user.dir") + screenShotName + ".png");
        try {
            FileUtils.copyFile(srcFile, destinationFile);
        }catch (IOException e){
            System.out.println("Io Exception");
        }
    }

    public static String getScreenShotForPage(WebDriver driver, String name) {
        File srcFile =  ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//        String screenShotName = "\\" +name;
        String path = System.getProperty("user.dir") + "\\" +name + ".png";
//        String path = System.getProperty("user.dir") + screenShotName + ".png";
        File destinationFile = new File(path);
        try {
            FileUtils.copyFile(srcFile, destinationFile);
        }catch (IOException e){
            System.out.println("Io Exception");
        }
        return path;
    }
}
