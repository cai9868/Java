package Operation;

import Book.Book;
import Book.BookList;

import java.util.Scanner;

public class BorrowOperation implements IOPeration{
    public void work(BookList bookList)
    {


        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入你借阅的书名：");
        String name = scanner.nextLine();
        int currentSize = bookList.getUsesize();

        for (int i = 0; i < currentSize; i++) {
            Book book = bookList.getBook(i);
            if (book.getName().equals(name)) {
                book.setBorrowed(true);
                System.out.println("借阅成功");
                return;
            }
        }
        System.out.println("您借阅的这本书不存在");
    }
}
