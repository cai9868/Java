package com.example.bulider;

import com.example.bean.Constant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BulidBase {

    private static Logger logger = LoggerFactory.getLogger(BulidBase.class);

    public static void execute() throws IOException {
        List<String> headInfo = new ArrayList<>();
        //生成date枚举
        headInfo.add("package "+Constant.PACKAGE_ENUM+";");
        bulid(headInfo,"DateTimePatternEnum",Constant.PATH_ENUM);

        headInfo.clear();
        headInfo.add("package "+Constant.PACKAGE_UTILS+";");
        bulid(headInfo,"DateUtils", Constant.PATH_UTILS);

    }
    private static void bulid(List<String> headInfo ,String fileName, String outPutPath) throws IOException {
        File folder = new File(outPutPath);
        if(!folder.exists()){
            folder.mkdirs();
        }
        File file = new File(outPutPath,fileName+".java");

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
            logger.error("生成基础类失败，{}",fileName,e);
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
