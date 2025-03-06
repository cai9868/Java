package Operation;

import Book.Book;
import Book.BookList;

import java.util.Scanner;

public class FindOperation implements IOPeration{
    public void work(BookList bookList)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入你查找的书名：");
        String name = scanner.nextLine();
        int currentSize = bookList.getUsesize();

        for (int i = 0; i < currentSize; i++) {
            Book book = bookList.getBook(i);
            if (book.getName().equals(name)) {
                System.out.println("找到了这本书：");
                System.out.println(book);
                return;
            }
        }
        System.out.println("没有找到这本书");
    }
}
