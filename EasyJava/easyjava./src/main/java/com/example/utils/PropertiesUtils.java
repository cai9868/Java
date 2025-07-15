package com.example.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;

public class PropertiesUtils {
    private static Properties properties = new Properties();
    private static Map<String, String> propertiesMap = new HashMap();
    static {
        InputStream inputStream = null;
        try{
            inputStream = PropertiesUtils.class.getClassLoader().getResourceAsStream("application.properties");
            properties.load(inputStream);
            Iterator<Object> iterator = properties.keySet().iterator();
            while (iterator.hasNext()) {
                String key = (String) iterator.next();
                propertiesMap.put(key, properties.getProperty(key));
            }
        }catch (Exception e){

        }finally {
            if(inputStream != null){
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }
        }
    }
    public static String getProperty(String key) {
        return propertiesMap.get(key);
    }
}
