package com.example.bulider;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;

public class BulidBase {
    private static Logger logger = LoggerFactory.getLogger(BulidBase.class);
    public static void execute() {

    }
    private static void bulid(String fileName,String outPutPath) {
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

        }catch (Exception e){
            logger.error("");
        }
    }
}
