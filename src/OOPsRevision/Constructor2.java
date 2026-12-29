package OOPsRevision;

class  Book{
    private  String authorName;
    private  String bookName;
    private  double price;

    public Book(String authorName, String bookName, double price) {
        this();
        System.out.println("param constructor");
        this.authorName = authorName;
        this.bookName = bookName;
        this.price = price;
    }

    public Book() {
        System.out.println("Zero param Constructor");
    }

    public String getAuthorName() {
        return authorName;
    }

    public double getPrice() {
        return price;
    }

    public String getBookName() {
        return bookName;
    }
}

public class Constructor2 {
    static void main(String[] args) {
        Book book1 = new Book("Navin Reddy","Java",399.9);
        System.out.println(book1.getAuthorName());
        System.out.println(book1.getBookName());
        System.out.println(book1.getPrice());

    }
}
