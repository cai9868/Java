package Operation;

import Book.Book;
import Book.BookList;

import java.util.Scanner;

public class DelOperation implements IOPeration{
    public void work(BookList bookList)
    {

        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入你删除的书名：");
        String name = scanner.nextLine();
        int currentSize = bookList.getUsesize();
        int pos = -1;
        int i =0;
        for(;i<currentSize;i++)
        {
            Book book = bookList.getBook(i);
            if(book.getName().equals(name))
            {
                pos = i;
                break;
            }
        }
        if(i==currentSize)
        {
            System.out.println("没有你要删除的书");
            return;
        }

        for (int j = pos;j<currentSize -1;j++)
        {
            Book book = bookList.getBook(j+1);
            bookList.setBook(j,book);

        }
        bookList.setBook(currentSize-1,null);
        bookList.setUsesize(currentSize-1);
        System.out.println("删除成功");
    }
}
