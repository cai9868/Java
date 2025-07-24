package com.example.bulider;

import com.example.bean.Constant;
import com.example.utils.DateUtils;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Date;

public class BulidComment {
    public static void creatClassComment(BufferedWriter bw, String comment) throws IOException {
        bw.write("/**");
        bw.newLine();
        bw.write(" "+"* @Description: "+ comment );
        bw.newLine();
        bw.write(" "+"*");
        bw.newLine();
        bw.write(" "+"* @auther: "+ Constant.AUTHER_COMMENT);
        bw.newLine();
        bw.write(" "+"* @date: "+ DateUtils.format(new Date(),DateUtils.YYYY_MM_DD));
        bw.newLine();
        bw.write(" "+"*/");
        bw.newLine();

    }
    public static void creatFieldComment(BufferedWriter bw,String fieldcomment) throws IOException{
        bw.write("\t/**");
        bw.newLine();
        bw.write("\t * ");
        bw.write(fieldcomment == null?" ":fieldcomment );
        bw.newLine();
        bw.write("\t */");
        bw.newLine();

    }
    public static void creatMethodComment() {

    }

}
