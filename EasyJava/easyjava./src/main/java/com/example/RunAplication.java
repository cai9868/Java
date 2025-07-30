package com.example;

import com.example.bean.TableInfo;
import com.example.bulider.BulidBase;
import com.example.bulider.BulidPo;
import com.example.bulider.BulidQuery;
import com.example.bulider.BulidTable;

import java.io.IOException;
import java.util.List;

/**
 * 代码生成器主程序入口
 * 负责协调各个构建器，完成从数据库表到Java代码的自动生成
 * 
 * 主要功能：
 * 1. 获取数据库中所有表的信息
 * 2. 生成基础工具类和枚举类
 * 3. 为每个表生成对应的PO实体类和Query查询参数类
 * 
 * @author 蔡博威
 * @date 2025-01-30
 */
public class RunAplication {
    
    /**
     * 程序主入口
     * 执行代码生成的完整流程
     * 
     * @param args 命令行参数（暂未使用）
     * @throws IOException 文件操作异常
     */
    public static void main(String[] args) throws IOException {
        // 获取数据库中所有表的状态信息
        List<TableInfo> tableInfoList = BulidTable.getTableStatus();

        // 生成基础工具类和枚举类
        BulidBase.execute();

        // 为每个表生成对应的PO实体类和Query查询参数类
        for (TableInfo tableInfo : tableInfoList) {
            BulidPo.execute(tableInfo);
            BulidQuery.execute(tableInfo);
        }
    }
}
