package com.example.bulider;

import com.example.bean.Constant;
import com.example.bean.FieldInfo;
import com.example.bean.TableInfo;
import com.example.utils.StringUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Query查询参数类生成器
 * 负责根据数据库表信息生成对应的Java查询参数类文件
 * 
 * 主要功能：
 * 1. 生成查询参数类文件
 * 2. 为字符串类型字段添加模糊查询属性
 * 3. 为日期类型字段添加时间范围查询属性
 * 4. 生成getter/setter方法
 * 
 * @author 蔡博威
 * @date 2025-07-30
 */
public class BulidQuery {

    private static final Logger log = LoggerFactory.getLogger(BulidQuery.class);

    /**
     * 生成Query查询参数类文件
     * 
     * @param tableInfo 表信息对象，包含表名、字段信息等
     * @throws IOException 文件操作异常
     */
    public static void execute(TableInfo tableInfo) throws IOException {

        // 创建目标目录
        File folder = new File(Constant.PATH_QUERY);
        if(!folder.exists()){
            folder.mkdirs();
        }

        String className = tableInfo.getBeanName()+Constant.SUFFIX_BEAN_QUERY;
        // 使用beanName（处理后的类名）作为文件名，而不是原始表名
        // 例如：ProductInfoQuery.java 而不是 tb_product_info_query.java
        File queryFile = new File(folder, className + ".java");

        OutputStream out = null;
        OutputStreamWriter outw = null;
        BufferedWriter bw = null;
        try {
            out= new FileOutputStream(queryFile);
            outw = new OutputStreamWriter(out, "utf-8");
            bw = new BufferedWriter(outw);

            bw.write("package "+Constant.PACKAGE_QUERY+";");
            bw.newLine();
            bw.newLine();
            if(tableInfo.getHaveBigDecimal()){
                bw.write("import java.math.BigDecimal;");
                bw.newLine();
            }
            if(tableInfo.getHaveDate()||tableInfo.getHaveDateTime()){
                bw.write("import java.util.Date;");
                bw.newLine();
            }
            BulidComment.createClassComment(bw,tableInfo.getComment()+"查询对象");
            bw.write("public class " + className+ "{\n");

            List<FieldInfo> extendList = new ArrayList<>();
            for (FieldInfo fieldInfo: tableInfo.getFieldList())
            {
                BulidComment.createFieldComment(bw,fieldInfo.getComment());
                bw.write("\t"+"private "+fieldInfo.getJavaType()+" "+fieldInfo.getPropertyName() + ";");
                bw.newLine();
                bw.newLine();

                if(ArrayUtils.contains(Constant.SQL_STRING_TYPES,fieldInfo.getSqlType())){
                    String propertyName = fieldInfo.getPropertyName() + Constant.SUFFIX_BEAN_QUERY_FUZZY;
                    bw.write("\t"+"private "+fieldInfo.getJavaType()+" "+propertyName+ ";");
                    bw.newLine();
                    bw.newLine();

                    FieldInfo fuzzyFieldInfo = new FieldInfo();
                    fuzzyFieldInfo.setJavaType(fieldInfo.getJavaType());
                    fuzzyFieldInfo.setPropertyName(propertyName);
                    extendList.add(fuzzyFieldInfo);

                }
                if(ArrayUtils.contains(Constant.SQL_DATE_TIME_TYPES,fieldInfo.getSqlType())||ArrayUtils.contains(Constant.SQL_DATE_TYPES,fieldInfo.getSqlType())){
                    bw.write("\t"+"private String"+" "+fieldInfo.getPropertyName()+Constant.SUFFIX_BEAN_QUERY_TIME_START+ ";");
                    bw.newLine();
                    bw.newLine();

                    bw.write("\t"+"private String"+" "+fieldInfo.getPropertyName()+Constant.SUFFIX_BEAN_QUERY_TIME_END+ ";");
                    bw.newLine();
                    bw.newLine();

                    FieldInfo timeStartFieldInfo = new FieldInfo();
                    timeStartFieldInfo.setJavaType("String");
                    timeStartFieldInfo.setPropertyName(fieldInfo.getPropertyName()+Constant.SUFFIX_BEAN_QUERY_TIME_START);
                    extendList.add(timeStartFieldInfo);

                    FieldInfo timeEndFieldInfo = new FieldInfo();
                    timeEndFieldInfo.setJavaType("String");
                    timeEndFieldInfo.setPropertyName(fieldInfo.getPropertyName()+Constant.SUFFIX_BEAN_QUERY_TIME_END);
                    extendList.add(timeEndFieldInfo);
                }


            }
            List<FieldInfo> fieldInfoList = tableInfo.getFieldList();
            fieldInfoList.addAll(extendList);
            // 生成setter与getter方法
            for (FieldInfo fieldInfo: tableInfo.getFieldList())
            {
                String temField = StringUtils.upperCaseFirstLetter(fieldInfo.getPropertyName());
                bw.write("\tpublic void set"+ temField+"("+fieldInfo.getJavaType()+" "+fieldInfo.getPropertyName()+") {");
                bw.newLine();
                bw.write("\t\tthis."+fieldInfo.getPropertyName()+" = " + fieldInfo.getPropertyName()+";");
                bw.newLine();
                bw.write("\t}\n");
                bw.newLine();

                bw.write("\tpublic "+fieldInfo.getJavaType()+" get"+temField+"() {");
                bw.newLine();
                bw.write("\t\treturn this."+fieldInfo.getPropertyName()+";");
                bw.newLine();
                bw.write("\t}\n");
                bw.newLine();
            }
            bw.write("}");
            bw.flush();
        }catch(Exception e){
            log.error("创建po失败");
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
        queryFile.createNewFile();
    }
}
