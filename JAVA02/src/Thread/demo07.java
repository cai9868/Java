package Thread;

public class demo07 {
    private static boolean isquit = false;

    public static void main(String[] args) {
        Thread t = new Thread(()->{
            while(!isquit)
            {
                System.out.println("线程工作中");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            System.out.println("线程工作完毕");
        });
        t.start();
        try {
            Thread.sleep(4500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        isquit = true;
        //1.需要手动创建变量
        //2.当线程内部在sleep的时候，主线程修改变量，新线程内部不能及时响应
    }
}
