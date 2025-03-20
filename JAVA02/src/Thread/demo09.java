package Thread;

public class demo09 {
    public static void main(String[] args) {
        Thread t = new Thread(()->{
           for(int i = 0;i<5;i++)
            {
                System.out.println("线程工作中");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);

                }
            }
        });
        t.start();
        System.out.println("join 等待开始");
        //让主线程来等待t线程结束
        //一直等到t线程执行完成了，join才会解除阻塞，才能继续执行

        try {
            t.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("join 等待结束");

    }
}
