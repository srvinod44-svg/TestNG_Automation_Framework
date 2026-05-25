package org.example.utils;

public enum Browser {

//    declaring enum properties
    CHROME("chrome"),
    EDGE("edge"),
    FIREFOX("firefox");

    private  final String browserName;

     Browser(String browserName){
        this.browserName = browserName;
    }

    public String getBrowserName(){
         return browserName;
    }
}
