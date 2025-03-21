package Thread;

import java.util.Scanner;

public class demo15 {
    public volatile static int a = 0;
    public static void main(String[] args) {
        Thread t1 =new Thread(()->{
           while(a==0){


           }
        });
        t1.start();
        Thread t2 = new Thread(()->{
            System.out.println("请输入a的值");
            Scanner scanner = new Scanner(System.in);
            a = scanner.nextInt();

        });
        t2.start();
    }
}
