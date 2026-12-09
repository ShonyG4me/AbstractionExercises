public class Movie extends Product{

    private String director;
    public final double movieDiscount ; //price * 0.50

    //con
    public Movie() {
        this.movieDiscount = 0;
    }
    public Movie(String director, String name, double price) {

        super(name, price);
        this.director = director;
        this.movieDiscount = price * 0.50;
    }

    //getter & sitter director
    public String getDirector() {
        return director;
    }
    public void setDirector(String director) {
        this.director = director;
    }

    //override getDiscount
    @Override
    double getDiscount() {
        return  getPrice() - movieDiscount ;
    }
}
