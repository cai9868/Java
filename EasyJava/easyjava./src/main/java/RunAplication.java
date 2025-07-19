import com.example.bean.TableInfo;
import com.example.bulider.BulidTable;

import java.util.List;

public class RunAplication {
    public static void main(String[] args) {
        List<TableInfo> tableInfoList = BulidTable.getTAbleStatus();
    }
}
