package com.example.bulider;

import com.example.bean.Constant;
import com.example.bean.FieldInfo;
import com.example.bean.TableInfo;
import com.example.utils.PropertiesUtils;
import com.example.utils.StringUtils;
import com.google.protobuf.JavaType;
import com.mysql.cj.Constants;
import org.apache.commons.lang3.ArrayUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 数据库表信息查询工具类
 * 用于获取数据库中所有表的状态信息，并将其转换为Java对象
 * 
 * 主要功能：
 * 1. 连接数据库并获取表信息
 * 2. 处理表名，生成对应的Java类名
 * 3. 生成查询参数类名
 */
public class BulidTable {
    /**
     * 日志记录器
     */
    private static final Logger logger = LoggerFactory.getLogger(BulidTable.class);

    /**
     * 数据库连接对象
     * 用于与数据库建立连接并执行SQL查询
     */
    private static Connection conn = null;

    /**
     * 查询表状态的SQL语句
     * 用于获取数据库中所有表的信息，包括表名和表注释
     */
    private static String SQL_SHOW_TABLE_STATUS = "show table status";


    private static String SQL_SHOW_TABLE_FIELDS = "show full fields from %s";
    /**
     * 静态初始化块
     * 在类加载时执行，负责初始化数据库连接
     * 从配置文件中读取数据库连接信息：
     * - 驱动类名
     * - 数据库URL
     * - 用户名
     * - 密码
     */
    static {
        String driverName = PropertiesUtils.getProperty("db.driver.name");
        String url = PropertiesUtils.getProperty("db.url");
        String username = PropertiesUtils.getProperty("db.username");
        String password = PropertiesUtils.getProperty("db.password");
        try {
            Class.forName(driverName);
            conn = DriverManager.getConnection(url, username, password);
        } catch (ClassNotFoundException | SQLException e) {
            logger.error("数据库连接失败", e);
        }
    }

    /**
     * 获取数据库中所有表的状态信息
     * 将表信息转换为TableInfo对象，包含：
     * - 原始表名
     * - Java类名（可能去除前缀）
     * - 表注释
     * - 查询参数类名
     */
    public static void getTAbleStatus() {
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<TableInfo> tableInfoList = new ArrayList<>();
        try {
            preparedStatement = conn.prepareStatement(SQL_SHOW_TABLE_STATUS);
            resultSet = preparedStatement.executeQuery();
            
            while (resultSet.next()) {
                String tableName = resultSet.getString("name");
                String comment = resultSet.getString("comment");

                // 处理表名，根据配置决定是否去除前缀
                String beanName = tableName;
                if(Constant.IGNORE_TABLE_PERFIX){
                    beanName = tableName.substring(beanName.indexOf("_")+1);
                }

                // 将下划线分隔的表名转换为驼峰命名的类名
                beanName = processFiled(beanName, true);
                
                // 创建并填充TableInfo对象
                TableInfo tableInfo = new TableInfo();
                tableInfo.setTableName(tableName);
                tableInfo.setBeanName(beanName);
                tableInfo.setComment(comment);
                tableInfo.setBeanParamName(beanName + Constant.SUFFIX_BEAN_PARAM);
                
                // 记录处理后的表信息
//                logger.info("tableName:{}, comment:{}, beanName:{}, BeanParam:{}",
//                    tableInfo.getTableName(),
//                    tableInfo.getComment(),
//                    tableInfo.getBeanName(),
//                    tableInfo.getBeanParamName());
                List<FieldInfo> fieldInfoList = readFieldInfo(tableInfo);
            }
        } catch (Exception e) {
            logger.error("读表失败", e);
        } finally {
            // 关闭数据库资源
            closeResources(resultSet, preparedStatement, conn);
        }
    }

    /**
     * 处理字段名，将下划线分隔的命名转换为驼峰命名
     * 
     * @param field 需要处理的字段名
     * @param upperCaseFirstLetter 是否将首字母大写
     * @return 处理后的字段名
     * 例如：
     * - user_name + true -> UserName
     * - user_name + false -> userName
     */
    private static String processFiled(String field, Boolean upperCaseFirstLetter) {
        StringBuffer sb = new StringBuffer();
        String[] fields = field.split("_");
        
        // 处理首个单词
        for (int i = 0; i < fields.length; i++) {
            if (i == 0 && !upperCaseFirstLetter) {
                // 首单词且不需要首字母大写，直接追加
                sb.append(fields[i]);
            } else {
                // 其他情况，首字母大写
                sb.append(StringUtils.uperCaseFirstLetter(fields[i]));
            }
        }
        return sb.toString();
    }
    private static List<FieldInfo> readFieldInfo(TableInfo tableInfo) {
        PreparedStatement preparedStatement = null;
        ResultSet fieldresult = null;
        List<FieldInfo> fieldInfoList = new ArrayList<>();
        try {
            // 查询表的所有字段信息
            preparedStatement = conn.prepareStatement(String.format(SQL_SHOW_TABLE_FIELDS, tableInfo.getTableName()));
            fieldresult = preparedStatement.executeQuery();

            while (fieldresult.next()) {
                // 获取字段名、类型、额外信息、注释
                String  field= fieldresult.getString("field");
                String type = fieldresult.getString("type");
                String extra = fieldresult.getString("extra");
                String comment = fieldresult.getString("comment");

                // type.substring(0, type.indexOf("(")) 会截取 "(" 之前的部分，也就是类型的名称（如 "varchar"）。
                if(type.indexOf("(")>0)
                {
                    type = type.substring(0,type.indexOf("("));
                }
                // 将字段名转为Java属性名（驼峰）
                String PropertyName = processFiled(field,false);
                FieldInfo fieldInfo = new FieldInfo();
                fieldInfoList.add(fieldInfo);

                // 设置FieldInfo的各项属性
                fieldInfo.setFieldName(field);
                fieldInfo.setComment(comment);
                fieldInfo.setAutoIncrement("Auto_increment".equalsIgnoreCase(extra)?true:false);
                fieldInfo.setSqlType(type);
                fieldInfo.setJavaType(processJavaType(type));
                fieldInfo.setPropertyName(PropertyName);

                // 检查字段类型，标记TableInfo是否包含特定类型字段
                // 便于后续生成代码时自动导入相关Java类型
                if (ArrayUtils.contains(Constant.SQL_DATE_TIME_TYPES, type)) {
                    tableInfo.setHaveDateTime(true); // 有datetime/timestamp
                }
                if (ArrayUtils.contains(Constant.SQL_DATE_TYPES, type)) {
                    tableInfo.setHaveDate(true); // 有date
                }
                if (ArrayUtils.contains(Constant.SQL_DECIMAL_TYPES, type)) {
                    tableInfo.setHaveBigDecimal(true); // 有decimal/double/float
                }

                logger.info("Javatype:{}",fieldInfo.getJavaType());
//                logger.info("field:{}, type:{}, extra:{}, comment:{}",field,type,extra,comment);
            }
        } catch (Exception e) {
            logger.error("读表失败", e);
        } finally {
            if(fieldresult != null){
                try {
                    fieldresult.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
            if(preparedStatement != null){
                try {
                    preparedStatement.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return fieldInfoList;
    }

    /**
     * 关闭数据库资源
     * 
     * @param resultSet 结果集
     * @param preparedStatement 预编译SQL语句
     * @param connection 数据库连接
     */
    private static void closeResources(ResultSet resultSet, PreparedStatement preparedStatement, Connection connection) {
        if(resultSet != null){
            try {
                resultSet.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        if(preparedStatement != null){
            try {
                preparedStatement.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        if(connection != null){
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
    /**
     * 将SQL类型映射为Java类型
     * @param type SQL字段类型（如int、varchar、datetime等）
     * @return 对应的Java类型（如Integer、String、Date等）
     * @throws RuntimeException 如果类型无法识别
     */
    private static String processJavaType(String type) {
        if (ArrayUtils.contains(Constant.SQL_INTEGER_TYPES, type)){
            return "Integer";
        }
        else if (ArrayUtils.contains(Constant.SQL_LONG_TYPES, type)){
            return "Long";
        }
        else if (ArrayUtils.contains(Constant.SQL_STRING_TYPES, type)){
            return "String";
        }
        else if (ArrayUtils.contains(Constant.SQL_DATE_TIME_TYPES, type)||ArrayUtils.contains(Constant.SQL_DATE_TYPES,type)){
            return "Date";
        }
        else if (ArrayUtils.contains(Constant.SQL_DECIMAL_TYPES, type)){
            return "BigDecimal";
        }
        else{
            throw new RuntimeException("无法识别的类型："+type);
        }
    }
}
