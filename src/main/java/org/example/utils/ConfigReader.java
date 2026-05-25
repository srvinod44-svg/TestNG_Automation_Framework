package org.example.utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private final Properties properties;

    public ConfigReader(){
         properties = new Properties();

        try {
            InputStream inputStream = getClass().getClassLoader().getResourceAsStream("config.properties");
            if(inputStream == null){
                System.out.println("file is not found");
                return;
            }

//            loaded config file into properties using input stream
            properties.load(inputStream);

        }catch (Exception e){
           System.out.println("print exception " +e.getMessage());
        }
    }

//    getting data from config file using properties class by passing keys
    public String getProperties(String key){
        return properties.getProperty(key);
    }
}
