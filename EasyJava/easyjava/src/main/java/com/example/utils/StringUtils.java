package com.example.utils;

/**
 * 字符串工具类
 * 提供字符串处理的通用方法
 */
public class StringUtils {
    /**
     * 将字符串的首字母转换为大写
     * 
     * @param field 需要处理的字符串
     * @return 首字母大写后的字符串，如果输入为null则返回null
     * 例如：
     * - "user" -> "User"
     * - "firstName" -> "FirstName"
     * - null -> null
     */
    public static String upperCaseFirstLetter(String field) {
        if (field == null) {
            return field;
        }
        return field.substring(0, 1).toUpperCase() + field.substring(1);
    }
}
