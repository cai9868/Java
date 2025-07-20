package com.example.bean;

import com.example.utils.PropertiesUtils;

import java.util.PropertyPermission;

/**
 * 常量配置类
 * 用于存储从配置文件中读取的全局配置项，以及常用SQL类型的映射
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

    public static String PATH_BASE;
    public static String PATH_PO;
    public static String PACKAGE_BASE;
    public static String PACKAGE_PO;

    public static String PATH_JAVA = "java";
    public static String PATH_RESOURRCES = "resources";


    /**
     * 静态代码块
     * 在类加载时从配置文件中读取配置项
     */
    static {
        IGNORE_TABLE_PERFIX = Boolean.valueOf(PropertiesUtils.getProperty("ignore.table.prefix"));
        SUFFIX_BEAN_PARAM = PropertiesUtils.getProperty("suffix.bean.param");

        PATH_BASE = PropertiesUtils.getProperty("path.base");
        PATH_BASE = PATH_BASE + PATH_JAVA + "/" + PropertiesUtils.getProperty("package.base");
        PATH_BASE = PATH_BASE.replace(".","/");
        PATH_PO = PATH_BASE + "/" +PropertiesUtils.getProperty("package.po").replace(".","/");

        PACKAGE_BASE = PropertiesUtils.getProperty("package.base");
        PACKAGE_PO = PACKAGE_BASE + "." +PropertiesUtils.getProperty("package.po");

    }

    /**
     * SQL中常见的日期时间类型
     * 用于判断字段是否为时间类型（如datetime、timestamp）
     */
    public final static String[] SQL_DATE_TIME_TYPES = new String[]{"datetime", "timestamp"};

    /**
     * SQL中常见的日期类型
     * 用于判断字段是否为日期类型（如date）
     */
    public final static String[] SQL_DATE_TYPES = new String[]{"date"};

    /**
     * SQL中常见的高精度数字类型
     * 用于判断字段是否为BigDecimal类型（如decimal、double、float）
     */
    public final static String[] SQL_DECIMAL_TYPES = new String[]{"decimal", "double", "float"};

    /**
     * SQL中常见的字符串类型
     * 用于判断字段是否为String类型（如char、varchar、text等）
     */
    public final static String[] SQL_STRING_TYPES = new String[]{"char", "varchar", "text", "mediumtext", "longtext"};

    /**
     * SQL中常见的整型类型
     * 用于判断字段是否为Integer类型（如int、tinyint）
     */
    public final static String[] SQL_INTEGER_TYPES = new String[]{"int", "tinyint"};

    /**
     * SQL中常见的长整型类型
     * 用于判断字段是否为Long类型（如bigint）
     */
    public final static String[] SQL_LONG_TYPES = new String[]{"bigint"};

}
