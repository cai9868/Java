package com.example.bean;

import com.example.utils.PropertiesUtils;

/**
 * 常量配置类
 * 用于存储从配置文件中读取的全局配置项
 */
public class Constant {
    /**
     * 是否忽略表名前缀
     * 当此值为true时，表名前缀（第一个下划线之前的部分）将被忽略
     * 例如：tb_user表将被处理为user
     */
    public static Boolean IGNORE_TABLE_PERFIX;

    /**
     * Bean参数类的后缀
     * 用于生成查询参数类的名称
     * 例如：User类对应的参数类将命名为UserQuery
     */
    public static String SUFFIX_BEAN_PARAM;

    /**
     * 静态代码块
     * 在类加载时从配置文件中读取配置项
     */
    static {
        IGNORE_TABLE_PERFIX = Boolean.valueOf(PropertiesUtils.getProperty("ignore.table.prefix"));
        SUFFIX_BEAN_PARAM = PropertiesUtils.getProperty("suffix.bean.param");
    }
}
