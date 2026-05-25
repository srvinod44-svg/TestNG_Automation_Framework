package org.example.utils.E2E_CommonFunctions.DropDownUtility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class DropDownClass {

    private WebDriver driver;

    public DropDownClass(WebDriver driver){
        this.driver = driver;
    }

//    By visible text
    public void byVisibleText(WebElement element, String text){
        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    //    By value
    public void byValue(WebElement element, String value){
        Select select = new Select(element);
        select.selectByValue(value);
    }

    //    By Index
    public void byIndex(WebElement element, int index){
        Select select = new Select(element);
        select.selectByIndex(index);
    }

//    generic method
    public void genericDropDown(String type, WebElement element, String value){

        Select select = new Select(element);

        switch (type.toLowerCase()){

            case "text":
                select.selectByVisibleText(value);
                break;

            case "value":
                select.selectByValue(value);
                break;

            case "index":
                select.selectByIndex(Integer.parseInt(value));
                break;

            default:
                throw new RuntimeException("Invalid drop Down type :");
        }
    }

//    validate drop down contains value
    public void validateDropDownContains(WebElement element, String value){

        Select select = new Select(element);
        List<WebElement> webElements = select.getOptions();
        for (WebElement element1 : webElements){
            if (element1.getText().equals(value)){
                element1.click();
            }
        }
    }

    //    select dynamic drop down without using select class
    public void withoutSelectClass(By allDropDownLocator, String value){

        List<WebElement> webElements = driver.findElements(allDropDownLocator);
        for (WebElement element1 : webElements){
            if (element1.getText().equals(value)){
                element1.click();
            }
        }
    }

}
