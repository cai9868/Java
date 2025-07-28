package com.example;

import com.example.bean.TableInfo;
import com.example.bulider.BulidBase;
import com.example.bulider.BulidPo;
import com.example.bulider.BulidQuery;
import com.example.bulider.BulidTable;

import java.io.IOException;
import java.util.List;

public class RunAplication {
    public static void main(String[] args) throws IOException {
        List<TableInfo> tableInfoList = BulidTable.getTAbleStatus();

        BulidBase.execute();

        for (TableInfo tableInfo : tableInfoList) {
            BulidPo.execute(tableInfo);
            BulidQuery.execute(tableInfo);
        }
    }
}
