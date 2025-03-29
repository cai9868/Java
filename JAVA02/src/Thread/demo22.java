package Thread;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

class MythreadPool{
    //任务队列
    private BlockingQueue<Runnable> queue = new ArrayBlockingQueue<>(10);
    //把任务添加到队列中
    public void submit(Runnable runnable) throws InterruptedException {
        queue.put(runnable);
    }
    public MythreadPool(int n){
        //创建出n个线程，执行上述队列中的任务
        for (int i =0;i<n;i++){
            Thread t = new Thread(()->{
                while(true){
                    try {
                        Runnable runnable = queue.take();
                        runnable.run();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }


            });
            t.start();
        }

    }
}
public class demo22 {
    public static void main(String[] args) throws InterruptedException {
        MythreadPool mythreadPool = new MythreadPool(4);
        for (int i = 0;i<8;i++)
        {
            int finalI = i;
            mythreadPool.submit(new Runnable() {
                @Override
                public void run() {
                    System.out.println("执行任务：" + finalI);
                }
            });
        }
    }
}