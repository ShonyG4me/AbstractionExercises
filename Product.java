 abstract class Product {

    private String name;
    private double price;

    //con
    public Product() {
    }
    public Product (String name, double price){
        this.name = name;
        this.price = price;
    }

     //getter & sitter name
     public String getName() {
         return name;
     }
     public void setName(String name) {
         this.name = name;
     }

     //getter & sitter price
     public double getPrice() {
         return price;
     }
     public void setPrice(double price) {
         this.price = price;
     }

     //method getDiscount abstract
     abstract double getDiscount();
 }
