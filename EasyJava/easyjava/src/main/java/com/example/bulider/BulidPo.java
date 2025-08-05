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

import static com.mysql.cj.conf.PropertyKey.logger;

/**
 * PO（Persistent Object）实体类生成器
 * 负责根据数据库表信息生成对应的Java实体类文件
 * 
 * 主要功能：
 * 1. 生成Java实体类文件
 * 2. 添加必要的import语句
 * 3. 生成字段、getter/setter方法
 * 4. 为日期类型字段添加格式化注解
 * 5. 生成toString方法
 * 
 * @author 蔡博威
 * @date 2025-01-30
 */
public class BulidPo {

    private static final Logger log = LoggerFactory.getLogger(BulidPo.class);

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
        File poFile = new File(folder, tableInfo.getBeanName() + ".java");

        OutputStream out = null;
        OutputStreamWriter outw = null;
        BufferedWriter bw = null;
        try {
            out= new FileOutputStream(poFile);
            outw = new OutputStreamWriter(out, "utf-8");
            bw = new BufferedWriter(outw);

            bw.write("package "+Constant.PACKAGE_PO+";");
            bw.newLine();
            bw.newLine();
            bw.write("import java.io.Serializable;");
            bw.newLine();
            bw.newLine();
            if(tableInfo.getHaveBigDecimal()){
                bw.write("import java.math.BigDecimal;");
                bw.newLine();
            }

            if(tableInfo.getHaveDate()||tableInfo.getHaveDateTime()){
                bw.write("import java.util.Date;");
                bw.newLine();
                bw.write(Constant.BEAN_DATE_FORMAT_CLASS+";");
                bw.newLine();
                bw.write(Constant.BEAN_DATE_UNFORMAT_CLASS+";");
                bw.newLine();

                bw.write("import "+Constant.PACKAGE_ENUM+".DateTimePatternEnum;");
                bw.newLine();
                bw.write("import "+Constant.PACKAGE_UTILS+".DateUtils;");
                bw.newLine();
            }
            // 检查是否需要忽略某些属性（用于JSON序列化）
            Boolean haveIgnoreBean = false;
            for (FieldInfo fieldInfo: tableInfo.getFieldList())
            {
                if(ArrayUtils.contains(Constant.IGNORE_BEAN_TOJSON_FILED.split(","),fieldInfo.getPropertyName())){
                    haveIgnoreBean = true;
                    break;
                }
            }
            if(haveIgnoreBean){
                bw.write(Constant.IGNORE_BEAN_TOJSON_CLASS+";");
                bw.newLine();
            }

            BulidComment.createClassComment(bw,tableInfo.getComment());
            bw.write("public class " + tableInfo.getBeanName() + " implements Serializable {\n");

            for (FieldInfo fieldInfo: tableInfo.getFieldList())
            {
                BulidComment.createFieldComment(bw,fieldInfo.getComment());
                if (ArrayUtils.contains(Constant.SQL_DATE_TIME_TYPES,fieldInfo.getSqlType()))
                {
                    bw.write("\t"+String.format(Constant.BEAN_DATE_FORMAT_EXPRESSION,DateUtils.YYYY_MM_DD_HH_MM_SS));
                    bw.newLine();
                    bw.write("\t"+String.format(Constant.BEAN_DATE_UNFORMAT_EXPRESSION,DateUtils.YYYY_MM_DD_HH_MM_SS));
                    bw.newLine();
                }
                if (ArrayUtils.contains(Constant.SQL_DATE_TYPES,fieldInfo.getSqlType()))
                {
                    bw.write("\t"+String.format(Constant.BEAN_DATE_FORMAT_EXPRESSION,DateUtils.YYYY_MM_DD));
                    bw.newLine();
                    bw.write("\t"+String.format(Constant.BEAN_DATE_UNFORMAT_EXPRESSION,DateUtils.YYYY_MM_DD));
                    bw.newLine();
                }
                if(ArrayUtils.contains(Constant.IGNORE_BEAN_TOJSON_FILED.split(","),fieldInfo.getPropertyName())){
                    bw.write("\t"+Constant.IGNORE_BEAN_TOJSON_EXPRESSION);
                    bw.newLine();
                }

                bw.write("\t"+"private "+fieldInfo.getJavaType()+" "+fieldInfo.getPropertyName() + ";");
                bw.newLine();
                bw.newLine();

            }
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
            // 重写toString方法
            StringBuffer toString = new StringBuffer();
            Integer index = 0;
            for (FieldInfo fieldInfo: tableInfo.getFieldList()){
                index++;
                String propertyName = fieldInfo.getPropertyName();
                if (ArrayUtils.contains(Constant.SQL_DATE_TIME_TYPES,fieldInfo.getSqlType())){
                    propertyName = "DateUtils.format("+ fieldInfo.getPropertyName()+",DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern())";
                }else if (ArrayUtils.contains(Constant.SQL_DATE_TYPES,fieldInfo.getSqlType())){
                    propertyName = "DateUtils.format("+ fieldInfo.getPropertyName()+",DateTimePatternEnum.YYYY_MM_DD.getPattern())";
                }
                toString.append(fieldInfo.getComment()+":\" + (" + propertyName + " == null ? \"空\" : " + fieldInfo.getPropertyName() + ")");
                if(index<tableInfo.getFieldList().size()){
                    toString.append(" + ").append("\",");
                }
            }
            String toStringStr = toString.toString();
            toStringStr = "\"" + toStringStr;
            bw.write("\t@Override");
            bw.newLine();
            bw.write("\tpublic String toString() {");
            bw.newLine();
            bw.write("\t\treturn "+ toStringStr +";");
            bw.newLine();
            bw.write("\t");
            bw.write("}");
            bw.newLine();


            bw.write("}");
            bw.flush();
        }catch(Exception e){
            log.error("创建PO实体类失败", e);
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
        poFile.createNewFile();
    }
}
