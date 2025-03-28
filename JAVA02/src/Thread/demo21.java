package Thread;

import java.util.Comparator;
import java.util.PriorityQueue;

//通过这个类，描述了一个任务
class MytimerTast implements Comparable<MytimerTast>
{
    //要执行的任务
    private Runnable runnable;
    //执行任务的时间
    private  long time;
    //delay是schedule方法传入的“相对时间”,但是是绝对时间戳
    public MytimerTast(Runnable runnable ,long delay){
        this.runnable = runnable;
        this.time = System.currentTimeMillis()+delay;
    }

    @Override
    public int compareTo(MytimerTast o) {
        return (int) (this.time-o.time);
    }

    public long getTime() {
        return time;
    }
    public Runnable getRunnable(){
        return runnable;
}
}
//定时器
class MyTimer{
    //使用一个数据结构，保存要安排的内容
    private PriorityQueue< MytimerTast> queue =new PriorityQueue<>();
    private Object locker = new Object();

    public void schedule(Runnable runnable,long delay){
        synchronized (locker){
            queue.offer(new MytimerTast(runnable,delay));
            locker.notify();
        }


    }
    //扫描线程
    public MyTimer(){
        Thread t = new Thread(()->{
            //不停的扫描队首元素，看是否到达时间
            while(true)
            {
                synchronized (locker) {
                    while (queue.isEmpty()) {
                        try {
                            locker.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }

                    }
                    MytimerTast task = queue.peek();
                    //比较当前的队首元素是否可以执行了
                    long curtime = System.currentTimeMillis();
                    if(curtime>=task.getTime()){
                        //当前时间已经达到了任务时间，可以执行任务了
                        task.getRunnable().run();
                        //任务执行完了就可以在队列里删除了
                        queue.poll();


                    }
                    else{
                        //当前时间没达到了任务时间，不可以执行任务
                        //所以等到下一个任务时间就可以了
                        try {
                            locker.wait(task.getTime()-curtime);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }

                    }

                }

            }


        });
        t.start();
    }
}
public class demo21 {
    public static void main(String[] args) {
        MyTimer myTimer =new MyTimer();
        myTimer.schedule(new Runnable() {
            @Override
            public void run() {
                System.out.println("3000");
            }
        },3000);
        myTimer.schedule(new Runnable() {
            @Override
            public void run() {
                System.out.println("2000");
            }
        },2000);
        myTimer.schedule(new Runnable() {
            @Override
            public void run() {
                System.out.println("1000");
            }
        },1000);

    }
}
