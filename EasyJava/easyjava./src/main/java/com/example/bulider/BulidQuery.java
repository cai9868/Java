package com.example.bulider;

import com.example.bean.Constant;
import com.example.bean.FieldInfo;
import com.example.bean.TableInfo;
import com.example.utils.StringUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;

/**
 * PO（Persistent Object）实体类生成器
 * 负责根据数据库表信息生成对应的Java实体类文件
 */
public class BulidQuery {

    private static final Logger log = LoggerFactory.getLogger(BulidQuery.class);

    /**
     * 生成PO实体类文件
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
        // 例如：ProductInfo.java 而不是 tb_product_info.java
        File pofile = new File(folder, className + ".java");

        OutputStream out = null;
        OutputStreamWriter outw = null;
        BufferedWriter bw = null;
        try {
            out= new FileOutputStream(pofile);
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
            BulidComment.creatClassComment(bw,tableInfo.getComment());
            bw.write("public class " + className+ "{\n");
            for (FieldInfo fieldInfo: tableInfo.getFieldList())
            {
                BulidComment.creatFieldComment(bw,fieldInfo.getComment());
                bw.write("\t"+"private "+fieldInfo.getJavaType()+" "+fieldInfo.getPropertyName() + ";");
                bw.newLine();
                bw.newLine();

                if(ArrayUtils.contains(Constant.SQL_STRING_TYPES,fieldInfo.getSqlType())){
                    bw.write("\t"+"private "+fieldInfo.getJavaType()+" "+fieldInfo.getPropertyName()+Constant.SUFFIX_BEAN_QUERY_FUZZY+ ";");
                    bw.newLine();
                    bw.newLine();
                }
                if(ArrayUtils.contains(Constant.SQL_DATE_TIME_TYPES,fieldInfo.getSqlType())||ArrayUtils.contains(Constant.SQL_DATE_TYPES,fieldInfo.getSqlType())){
                    bw.write("\t"+"private String"+" "+fieldInfo.getPropertyName()+Constant.SUFFIX_BEAN_QUERY_TIME_START+ ";");
                    bw.newLine();
                    bw.newLine();

                    bw.write("\t"+"private String"+" "+fieldInfo.getPropertyName()+Constant.SUFFIX_BEAN_QUERY_TIME_END+ ";");
                    bw.newLine();
                    bw.newLine();
                }

            }
            //set与get方法
            for (FieldInfo fieldInfo: tableInfo.getFieldList())
            {
                String temField = StringUtils.uperCaseFirstLetter(fieldInfo.getPropertyName());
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
        pofile.createNewFile();
    }
}
