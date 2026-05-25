package org.example.utils.E2E_CommonFunctions.DataProviderUtility;

public class DataProvider {

    @org.testng.annotations.DataProvider(name = "Vinod")
    public static Object[][] dataProvider(){
         Object[][] array = {
                {"Vinod", 101},
                {"raj", 112},
                {"anu", 145},
                {"josh", 187}
        };
         return array;
    }
}
