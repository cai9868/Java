package Operation;

import Book.BookList;

public class ShowOperation implements IOPeration{
    public void work(BookList bookList)
    {
        System.out.println("展示图书.....");
    }
}
