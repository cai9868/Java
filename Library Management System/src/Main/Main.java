package Main;

import Book.BookList;
import Uesr.AdminUSer;
import Uesr.NormalUser;
import Uesr.User;

import java.util.Scanner;

public class Main {
    public static User login()
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入你的姓名：");
        String name = scanner.nextLine();

        System.out.println("请输入你的身份，1：管理员   2：普通用户");

        int choice = scanner.nextInt();//1   2

        //问题：如果是1 管理员对象，如果是2 普通用户对象
        if(choice == 1) {
            return new AdminUSer(name);
        }else {
            return new NormalUser(name);
        }
    }

    public static void main(String[] args) {
        BookList bookList = new BookList();
        User user = login();
        while (true) {
            int choice = user.menu();
            //user.doIoperation(choice, bookList);
            user.ioPerations[choice].work(bookList);
        }
    }


}
