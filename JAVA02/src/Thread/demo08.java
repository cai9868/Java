package Thread;

public class demo08 {

    public static void main(String[] args) {
        Thread t = new Thread(()->{
            //Thread.currentThread()获取当前线程的实例，也就是Thread t，
            //isInterrupted()这个标志位就可以判定线程是否结束
            while(!Thread.currentThread().isInterrupted())
            {
                System.out.println("线程工作中");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    //1.假装没听见，循环正常执行
                    e.printStackTrace();
                    //2.线程立即结束
                    break;
                    //3.做一些其他工作，完成之后再继续
                    //其他工作代码放到这里
                    //break;

                }

            }
        });
        t.start();
        try {
            Thread.sleep(4100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        t.interrupt();


    }
}
