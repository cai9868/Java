package thread;

class Mythread extends Thread{
    public void run()
    {
        while(true)
        {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("hello thraed");
        }
    }
}
public class demo01 {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Mythread();
        t.start();
        while(true)
        {
            Thread.sleep(1000);
            System.out.println("hello main");
        }
    }

}
