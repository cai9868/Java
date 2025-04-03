import java.util.Scanner;

public class demo1 {
    public static void main1(String[] args) {
        Scanner scanner =  new Scanner(System.in);

        System.out.println("你叫什么名字");
        String name = scanner.nextLine();

        System.out.println("你多大了");
        int age  = scanner.nextInt();

        System.out.println("名字是:"+name+"年龄是:"+"age");


    }

    public static void main2(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("你想要总共存储多少退休金？");
        double goal = scanner.nextDouble();

        System.out.println("你打算一年存储多少钱?");
        double payment =scanner.nextDouble();

        System.out.println("输入每年的利率：");
        double interestRate = scanner.nextDouble();

        double balance = 0;
        int years = 0;
        while(balance<goal)
        {
            balance += payment;
            double inter = balance * interestRate/100;
            balance +=inter;
            years++;
        }
        System.out.println("总共需要"+years+"年");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("你想要总共存储多少退休金？");
        double goal = scanner.nextDouble();

        System.out.println("你打算一年存储多少钱?");
        double payment =scanner.nextDouble();

        System.out.println("输入每年的利率：");
        double interestRate = scanner.nextDouble();

        double balance = 0;
        int years = 0;
        String input;
        do {
            balance += payment;
            double inter = balance * interestRate/100;
            balance +=inter;
            years++;
            System.out.println("在"+years+"后你将有"+balance+"元");
            System.out.println("是否准备退休（Y/N）");
            input = scanner.next();

        }while(input.equals("N"));



    }
}
