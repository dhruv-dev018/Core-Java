package OOPsRevision;


class  Book1{

    private  String authorName;
    private  String bookName;
    private  double price;

    public Book1(String authorName, String bookName, double price) {

        System.out.println("param constructor");
        this.authorName = authorName;
        this.bookName = bookName;
        this.price = price;
    }

    public Book1(String authorName) {
        this();
        System.out.println("1 Param Constructor");
        this.authorName = authorName;
    }

    public Book1() {
        this("John","C++",999.9);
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

public class Constructor3 {
    static void main(String[] args) {

        Book1 book1 = new Book1("Navin Reddy");
        System.out.println(book1.getAuthorName());
        System.out.println(book1.getBookName());
        System.out.println(book1.getPrice());

    }
}
