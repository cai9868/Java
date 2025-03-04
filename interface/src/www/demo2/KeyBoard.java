package www.demo2;

public class KeyBoard implements USB {
    @Override
    public void closeDevice() {
        System.out.println("关闭键盘");
    }

    @Override
    public void openDevice() {
        System.out.println("打卡键盘");
    }
    public void InPut()
    {
        System.out.println("键盘库库输入");
    }
}
