package Book;

public class Book {
    private String name;//书名
    private String author;
    private int price;
    private String type;
    private boolean isBorrowed;

    public Book(String name,String author,int price,String type) {
        this.name = name;
        this.author= author;
        this.price =price;
        this.type = type;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public int getPrice() {
        return price;
    }

    public String getType() {
        return type;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    @Override
    public String toString() {
        return "Book{" +
                "name='" + name + '\'' +
                ", author='" + author + '\'' +
                ", price=" + price +
                ", type='" + type + '\'' +
                ((isBorrowed==true) ? "已经被借阅":"未被借阅 ") +
                '}';
    }
}
