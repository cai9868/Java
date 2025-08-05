package com.example.utils;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;

/**
 * 配置文件工具类
 * 用于读取和管理application.properties配置文件中的配置项
 */
public class PropertiesUtils {
    /**
     * Properties对象，用于加载配置文件
     */
    private static Properties properties = new Properties();

    /**
     * 配置项Map，用于存储配置文件中的键值对
     * 将配置项缓存在内存中，避免重复读取配置文件
     */
    private static Map<String, String> propertiesMap = new HashMap<>();

    /**
     * 静态代码块
     * 在类加载时读取配置文件，并将配置项存储到propertiesMap中
     */
    static {
        InputStream inputStream = null;
        try{
            // 从类路径下加载application.properties文件
            inputStream = PropertiesUtils.class.getClassLoader().getResourceAsStream("application.properties");
            // 加载配置文件到properties对象
            properties.load(new InputStreamReader(inputStream, "UTF-8"));
            // 遍历配置项并存储到Map中
            Iterator<Object> iterator = properties.keySet().iterator();
            while (iterator.hasNext()) {
                String key = (String) iterator.next();
                propertiesMap.put(key, properties.getProperty(key));
            }
        }catch (Exception e){
            // TODO: 建议添加日志记录配置文件加载失败的异常
            System.err.println("配置文件加载失败: " + e.getMessage());
        }finally {
            // 确保输入流被正确关闭
            if(inputStream != null){
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    /**
     * 获取配置项的值
     * 
     * @param key 配置项的键
     * @return 配置项的值，如果键不存在则返回null
     */
    public static String getProperty(String key) {
        return propertiesMap.get(key);
    }
}
