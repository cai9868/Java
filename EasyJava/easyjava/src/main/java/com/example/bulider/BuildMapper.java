package com.example.bulider;

import com.example.bean.Constant;
import com.example.bean.FieldInfo;
import com.example.bean.TableInfo;
import com.example.utils.DateUtils;
import com.example.utils.StringUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.util.List;
import java.util.Map;

public class BuildMapper {
    private static final Logger log = LoggerFactory.getLogger(BuildMapper.class);

    /**
     * 生成MyBatis Mapper接口文件
     * 根据数据库表信息生成对应的Mapper接口，用于数据库操作
     * 
     * 主要功能：
     * 1. 创建Mapper接口文件
     * 2. 根据表的索引信息生成查询方法名
     * 3. 生成基础的CRUD方法
     * 
     * @param tableInfo 表信息对象，包含表名、字段信息、索引信息等
     * @throws IOException 文件操作异常
     */
    public static void execute(TableInfo tableInfo) throws IOException {

        // 创建目标目录
        File folder = new File(Constant.PATH_MAPPER);
        if(!folder.exists()){
            folder.mkdirs();
        }

        // 使用beanName（处理后的类名）作为文件名，而不是原始表名
        // 例如：ProductInfo.java 而不是 tb_product_info.java
        String className = tableInfo.getBeanName()+Constant.SUFFIX_MAPPER;
        File mapperFile = new File(folder, className+".java");

        OutputStream out = null;
        OutputStreamWriter outw = null;
        BufferedWriter bw = null;
        try {
            out= new FileOutputStream(mapperFile);
            outw = new OutputStreamWriter(out, "utf-8");
            bw = new BufferedWriter(outw);

            bw.write("package "+Constant.PACKAGE_MAPPER+";");
            bw.newLine();
            bw.newLine();



            BulidComment.createClassComment(bw,tableInfo.getComment()+"Mapper");
            bw.write("public interface " + className + "<T, P> extends BaseMapper {\n");

            // 从TableInfo对象中获取表的索引信息映射表
            // TableInfo.keyIndexMap 是一个 Map<String, List<FieldInfo>> 类型：
            // - key: 数据库索引名称（如 "PRIMARY", "idx_user_name", "uk_email"）
            // - value: 该索引包含的字段列表（List<FieldInfo>）
            // 
            // 实际例子：
            // 假设数据库表结构如下：
            // CREATE TABLE user (
            //   id INT PRIMARY KEY AUTO_INCREMENT,           -- 主键索引
            //   user_name VARCHAR(50),                       -- 普通字段
            //   name VARCHAR(50),                            -- 普通字段
            //   email VARCHAR(100) UNIQUE,                   -- 唯一索引
            //   INDEX idx_user_name (user_name, name)        -- 复合索引
            // );
            //
            // 那么 keyIndexMap 的内容就是：
            // "PRIMARY" -> [FieldInfo{fieldName="id", propertyName="id", ...}]
            // "uk_email" -> [FieldInfo{fieldName="email", propertyName="email", ...}]
            // "idx_user_name" -> [FieldInfo{fieldName="user_name", propertyName="userName", ...}, 
            //                     FieldInfo{fieldName="name", propertyName="name", ...}]
            Map<String, List<FieldInfo>> keyIndexMap = tableInfo.getKeyIndexMap();
            
            // 用于构建MyBatis查询方法名的字符串构建器
            // 根据索引字段生成类似 "findByUserNameAndName" 这样的方法名
            // 例如：
            // - 主键索引 -> "findById"
            // - 唯一索引 -> "findByEmail"  
            // - 复合索引 -> "findByUserNameAndName"
            StringBuilder methodName = new StringBuilder();
            
            // 遍历TableInfo中的所有索引信息
            // Map.Entry<String, List<FieldInfo>> 表示一个键值对：
            // - entry.getKey(): 获取索引名称（String类型）
            // - entry.getValue(): 获取该索引包含的字段列表（List<FieldInfo>类型）
            //
            // 循环过程示例：
            // 第一次循环：entry.getKey() = "PRIMARY", entry.getValue() = [id字段的FieldInfo对象]
            // 第二次循环：entry.getKey() = "uk_email", entry.getValue() = [email字段的FieldInfo对象]  
            // 第三次循环：entry.getKey() = "idx_user_name", entry.getValue() = [userName字段的FieldInfo对象, name字段的FieldInfo对象]
            for (Map.Entry<String, List<FieldInfo>> entry : keyIndexMap.entrySet()) {
                // 获取当前索引包含的字段列表（List<FieldInfo>类型）
                // 每个FieldInfo对象包含字段的详细信息：
                // - fieldName: 数据库字段名（如 "user_name"）
                // - propertyName: Java属性名（如 "userName"，驼峰命名）
                // - sqlType: 数据库类型（如 "varchar"）
                // - javaType: Java类型（如 "String"）
                // - comment: 字段注释
                // - isAutoIncrement: 是否自增
                //
                // 例如：如果索引是 "idx_user_name"，这里就是：
                // [FieldInfo{fieldName="user_name", propertyName="userName", ...}, 
                //  FieldInfo{fieldName="name", propertyName="name", ...}]
                List<FieldInfo> fieldList = entry.getValue();
                
                // 字段计数器，用于判断是否是最后一个字段
                // 用于在多个字段之间添加 "And" 连接符
                Integer index = 0;
                
                // 遍历当前索引的所有字段，构建MyBatis查询方法名
                // 例如：对于索引 "idx_user_name"，会遍历两个FieldInfo对象：
                // 第一个：FieldInfo{fieldName="user_name", propertyName="userName", ...}
                // 第二个：FieldInfo{fieldName="name", propertyName="name", ...}
                for (FieldInfo fieldInfo : fieldList) {
                    // 将字段的Java属性名添加到方法名中
                    // 注意：这里使用的是 propertyName（驼峰命名），不是 fieldName（下划线命名）
                    // 例如：第一次循环添加 "userName"，第二次循环添加 "name"
                    // 最终生成：userNameAndName
                    methodName.append(fieldInfo.getPropertyName());
                    
                    // 如果不是最后一个字段，添加 "And" 连接符
                    // 例如：userNameAndName（在userName和name之间加And）
                    if (index < fieldList.size() - 1) {  // 修正：应该是 size()-1
                        methodName.append("And");
                    }
                    
                    // 计数器递增，准备处理下一个字段
                    index++;
                }
            }
            
            // 总结：这段代码的完整流程
            // 1. 从TableInfo中获取数据库表的所有索引信息（keyIndexMap）
            // 2. 遍历每个索引，获取该索引包含的字段列表
            // 3. 遍历每个字段，使用其Java属性名（propertyName）构建方法名
            // 4. 在多个字段之间添加"And"连接符
            // 
            // 最终生成的方法名示例：
            // - 主键索引：findById
            // - 唯一索引：findByEmail  
            // - 复合索引：findByUserNameAndName
            // 
            // 这些方法名将用于生成MyBatis的查询方法，实现根据索引字段进行高效查询





            bw.write("}");
            bw.flush();
        }catch(Exception e){
            log.error("创建mapper失败", e);
        }finally {
            if (bw != null) {
                try {
                    bw.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (outw != null) {
                try {
                    outw.close();
                }catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (out != null) {
                try {
                    out.close();
                }catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        mapperFile.createNewFile();
    }
}
