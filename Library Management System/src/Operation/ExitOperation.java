package Operation;

import Book.BookList;

public class ExitOperation implements IOPeration{
    public void work(BookList bookList)
    {
        System.out.println("退出系统");
        System.exit(0);
    }
}
