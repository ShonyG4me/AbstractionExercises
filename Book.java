public class Book extends Product {

    private String author;
    public final double bookDiscount ; ; //price * 0.15

    //con
    public Book() {
        this.bookDiscount = 0;
    }
    public Book(String author, String name,double price) {
        super(name, price);
        this.author =author;
        this.bookDiscount = price * 0.15;
    }

    //getter & sitter author
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }

    //override getDiscount
    @Override
    double getDiscount() {
        return getPrice() - bookDiscount ;

    }
}
