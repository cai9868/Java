package Thread;

class counter{
    public int count;
    synchronized public void incream(){
        count++;
    }
//    synchronized public static void incream1(){
//
//    }
//    public static void incream2(){
//        synchronized (counter.class){
//
//        }
//    }


}
public class demo13 {
    public static void main(String[] args) throws InterruptedException {
        counter counter = new counter();
        Thread t1 = new Thread(()->{
            for(int i =0;i<5000;i++)
            {
                counter.incream();
            }
        }) ;
        Thread t2 = new Thread(()->{
            for(int i =0;i<5000;i++)
            {
                counter.incream();
            }
        }) ;
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(counter.count);


    }
}
