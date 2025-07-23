package com.example.bulider;

import java.io.BufferedWriter;
import java.io.IOException;

public class BulidComment {
    public static void creatClassComment(BufferedWriter bw, String comment) throws IOException {
        bw.write("/**");
        bw.newLine();
        bw.write(" "+"* @Description: "+ comment );
        bw.newLine();
        bw.write(" "+"* @Date:");
        bw.newLine();
        bw.write(" "+"*/");
        bw.newLine();

    }
    public static void creatFieldComment() {

    }
    public static void creatMethodComment() {

    }

}
