package com.example.bulider;

import com.example.bean.Constant;
import com.example.utils.DateUtils;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Date;

/**
 * 注释生成工具类
 * 负责为生成的Java代码添加标准格式的注释
 * 
 * @author 蔡博威
 * @date 2025-01-30
 */
public class BulidComment {
    /**
     * 生成类注释
     * 
     * @param bw 缓冲写入器
     * @param comment 类注释内容
     * @throws IOException 写入异常
     */
    public static void createClassComment(BufferedWriter bw, String comment) throws IOException {
        bw.write("/**");
        bw.newLine();
        bw.write(" "+"* @Description: "+ comment );
        bw.newLine();
        bw.write(" "+"*");
        bw.newLine();
        bw.write(" "+"* @author: "+ Constant.AUTHOR_COMMENT);
        bw.newLine();
        bw.write(" "+"* @date: "+ DateUtils.format(new Date(),DateUtils.YYYY_MM_DD));
        bw.newLine();
        bw.write(" "+"*/");
        bw.newLine();

    }
    /**
     * 生成字段注释
     * 
     * @param bw 缓冲写入器
     * @param fieldComment 字段注释内容
     * @throws IOException 写入异常
     */
    public static void createFieldComment(BufferedWriter bw, String fieldComment) throws IOException{
        bw.write("\t/**");
        bw.newLine();
        bw.write("\t * ");
        bw.write(fieldComment == null ? " " : fieldComment);
        bw.newLine();
        bw.write("\t */");
        bw.newLine();

    }
    public static void creatMethodComment() {

    }

}
