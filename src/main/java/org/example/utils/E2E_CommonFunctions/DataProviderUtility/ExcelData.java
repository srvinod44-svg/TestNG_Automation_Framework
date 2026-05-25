package org.example.utils.E2E_CommonFunctions.DataProviderUtility;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ExcelData {

    @DataProvider(name = "getData")
    public static Object[][] getData(){
        Object[][] array = {
                {"C:\\Users\\rekha\\TestNG_Automation\\TestNG_Automation_Framework\\src\\test\\resouces\\testData.xlsx", "login"}
        };
        return array;
    }

    @Test(dataProvider = "getData")
    public static void readFromXL(String path, String name) throws IOException, InterruptedException {
            FileInputStream inputStream = new FileInputStream(path);

            int ch;
        while ((ch = inputStream.read())>-1){
            System.out.print((char) ch);
//            System.out.print((char)inputStream.read());
        }

    }
}
