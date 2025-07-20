package com.example.bulider;

import com.example.bean.Constant;
import com.example.bean.TableInfo;

import java.io.File;
import java.io.IOException;

/**
 * PO（Persistent Object）实体类生成器
 * 负责根据数据库表信息生成对应的Java实体类文件
 */
public class BulidPo {
    
    /**
     * 生成PO实体类文件
     * 
     * @param tableInfo 表信息对象，包含表名、字段信息等
     * @throws IOException 文件操作异常
     */
    public static void execute(TableInfo tableInfo) throws IOException {
        // 创建目标目录
        File folder = new File(Constant.PATH_PO);
        if(!folder.exists()){
            folder.mkdirs();
        }
        
        // 使用beanName（处理后的类名）作为文件名，而不是原始表名
        // 例如：ProductInfo.java 而不是 tb_product_info.java
        File file = new File(folder, tableInfo.getBeanName() + ".java");
        file.createNewFile();
    }
}
