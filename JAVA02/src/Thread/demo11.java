package Thread;

public class demo11 {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(()->{
           while(true)
           {

           }
        });
        //在调用start 之前获取状态，此时就是NE
        System.out.println(t.getState());

        t.start();
        for (int i =0;i<5;i++)
        {
            System.out.println(t.getState());
            Thread.sleep(1000);
        }
        t.join();
        //在线程执行结束之后，获取线程的状态，此时就是TERMINATED
        System.out.println(t.getState());
    }
}
