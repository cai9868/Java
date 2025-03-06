package Book;

public class BookList {
    private Book[] books = new Book[10];
    private int usesize;//有效的书本个数

    public BookList() {
        this.books[0] = new Book("三国演义","罗贯中",10,"小说");
        this.books[1] = new Book("西游记","吴承恩",59,"小说");
        this.books[2] = new Book("红楼梦","曹雪芹",16,"小说");

        this.usesize = 3;
    }
    public int getUsesize() {
        return usesize;
    }
    public void setUsesize(int usesize) {
        this.usesize = usesize;
    }
    public Book getBook(int pos) {
        return books[pos];
    }

    public void setBook(int pos,Book book) {
        this.books[pos] = book;
    }
    public Book[] getBooks() {
        return books;
    }






}
