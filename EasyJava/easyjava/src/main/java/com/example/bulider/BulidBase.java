package com.example.bulider;

import com.example.bean.Constant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 基础工具类生成器
 * 负责生成项目中需要的基础工具类和枚举类
 * 
 * 主要功能：
 * 1. 生成日期格式枚举类（DateTimePatternEnum）
 * 2. 生成日期工具类（DateUtils）
 * 
 * @author 蔡博威
 * @date 2025-07-30
 */
public class BulidBase {

    /**
     * 日志记录器
     */
    private static final Logger logger = LoggerFactory.getLogger(BulidBase.class);

    /**
     * 执行基础类生成
     * 生成DateTimePatternEnum和DateUtils两个基础类
     * 
     * @throws IOException 文件操作异常
     */
    public static void execute() throws IOException {
        List<String> headInfo = new ArrayList<>();
        //生成date枚举
        headInfo.add("package "+Constant.PACKAGE_ENUM+";");
        build(headInfo,"DateTimePatternEnum",Constant.PATH_ENUM);

        headInfo.clear();
        headInfo.add("package "+Constant.PACKAGE_UTILS+";");
        build(headInfo,"DateUtils", Constant.PATH_UTILS);

        headInfo.clear();
        headInfo.add("package "+Constant.PACKAGE_MAPPER+";");
        build(headInfo,"BaseMapper", Constant.PATH_MAPPER);

    }
    /**
     * 构建基础类文件
     * 
     * @param headInfo 头部信息（包声明等）
     * @param fileName 文件名
     * @param outputPath 输出路径
     * @throws IOException 文件操作异常
     */
    private static void build(List<String> headInfo, String fileName, String outputPath) throws IOException {
        File folder = new File(outputPath);
        if(!folder.exists()){
            folder.mkdirs();
        }
        File file = new File(outputPath,fileName+".java");

        OutputStream outputStream = null;
        OutputStreamWriter outputStreamWriter = null;
        BufferedWriter bufferedWriter = null;

        InputStream inputStream = null;
        InputStreamReader inputStreamReader = null;
        BufferedReader bufferedReader = null;

        try {
            outputStream = new FileOutputStream(file);
            outputStreamWriter = new OutputStreamWriter(outputStream,"UTF-8");
            bufferedWriter = new BufferedWriter(outputStreamWriter);

            String templatePath = BulidBase.class.getClassLoader().getResource("template/" + fileName +".txt").getPath();
            inputStream = new FileInputStream(templatePath);
            inputStreamReader = new InputStreamReader(inputStream,"UTF-8");
            bufferedReader = new BufferedReader(inputStreamReader);

            for (String line : headInfo) {
                bufferedWriter.write(line);
                bufferedWriter.newLine();
                if(line.contains("package")){
                    bufferedWriter.newLine();
                }
            }

            String lineInfo = null;
            while ((lineInfo = bufferedReader.readLine()) != null) {
                bufferedWriter.write(lineInfo);
                bufferedWriter.newLine();

            }
            bufferedWriter.flush();


        }catch (Exception e){
            logger.error("生成基础类失败，文件名：{}", fileName, e);
        }finally {
            if(bufferedReader != null){
                bufferedReader.close();
            }
            if(inputStreamReader != null){
                inputStreamReader.close();
            }
            if(inputStream != null){
                inputStream.close();
            }
            if(bufferedWriter != null){
                bufferedWriter.close();
            }
            if(outputStreamWriter != null){
                outputStreamWriter.close();
            }
            if(outputStream != null){
                outputStream.close();
            }
        }
    }
}
