package com.example.bulider;

import com.example.utils.PropertiesUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;

/**
 * 数据库表信息查询工具类
 * 用于获取数据库中所有表的状态信息，包括表名和表注释
 */
public class BulidTable {
    // 使用SLF4J日志框架记录日志
    private static final Logger logger = LoggerFactory.getLogger(BulidTable.class);
    // Connection: 与数据库之间的物理连接，用于发送SQL命令和接收结果
    private static Connection conn = null;
    // SQL查询语句：获取所有表的状态信息
    private static String SQL_SHOW_TABLE_STATUS = "show table status";

    /**
     * 静态代码块：在类加载时执行，用于初始化数据库连接
     * 从配置文件中读取数据库连接信息并建立连接
     */
    static {
        // PropertiesUtils.getProperty: 从配置文件(如application.properties)中读取配置项
        String driverName = PropertiesUtils.getProperty("db.driver.name");
        String url = PropertiesUtils.getProperty("db.url");
        String username = PropertiesUtils.getProperty("db.username");
        String password = PropertiesUtils.getProperty("db.password");
        try {
            // Class.forName: 通过反射机制动态加载数据库驱动类到JVM
            Class.forName(driverName);
            // DriverManager.getConnection: 创建数据库连接的工厂方法，需要URL、用户名和密码
            conn = DriverManager.getConnection(url, username, password);
        } catch (ClassNotFoundException | SQLException e) {
            logger.error("数据库连接失败",e);
        }
    }

    /**
     * 获取数据库中所有表的状态信息
     * 包括表名(name)和表注释(comment)
     */
    public static void getTAbleStatus(){
        // PreparedStatement: 预编译SQL语句对象，性能更好，可防止SQL注入
        PreparedStatement preparedStatement = null;
        // ResultSet: 查询结果集合，可以按行遍历，通过getXxx方法获取列值
        ResultSet resultSet = null;
        try {
            // 创建预编译SQL语句对象
            preparedStatement = conn.prepareStatement(SQL_SHOW_TABLE_STATUS);
            // executeQuery: 执行查询操作，返回ResultSet结果集
            resultSet = preparedStatement.executeQuery();
            // 遍历查询结果，每次调用next()移动到下一行
            while (resultSet.next()) {
                // getString: 从结果集中获取指定列的字符串值
                String TableName = resultSet.getString("name");
                String comment = resultSet.getString("comment");
                // 打印表名和表注释信息
                logger.info("TableName:{}, comment:{}", TableName, comment);
            }
        } catch (Exception e) {
            logger.error("读表失败",e);
        } finally {
            // 关闭资源，避免内存泄漏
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
            if(conn != null){
                try {
                    conn.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
