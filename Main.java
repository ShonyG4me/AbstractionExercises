//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        //Book
        System.out.println("------------ Books Discounts! ---------");
        Product book1 = new Book("Mel Robbins","Let them theory",89);
        System.out.println("' " + book1.getName() + " book ' price after discount is " + book1.getDiscount()+ " SR " );

        Product book2 = new Book("James Clear", "Atomic Habits",89);
        System.out.println("' " +book2.getName() + " book ' price after discount is " + book2.getDiscount()+ " SR " );

        Product book3 = new Book("Shane Parrish", "Clear Thinking", 79);
        System.out.println("' " +book3.getName() + " book ' price after discount is " + book3.getDiscount()+ " SR " );

        //Movie
        System.out.println(" ");
        System.out.println("------------ Movies Discounts! ---------");
        Product movie1 = new Movie("Mohammed","Next Future",35);
        System.out.println("' " + movie1.getName() + " movie ' ticket price after discount is " + movie1.getDiscount() + " SR " );

        Product movie2 = new Movie("Ahmed","The Dream",45);
        System.out.println("' " + movie2.getName() + " movie ' ticket price after discount is " + movie2.getDiscount()+ " SR " );

        Product movie3 = new Movie("Ali", "The Small House", 60);
        System.out.println("' " +movie3.getName() + " movie ' ticket price after discount is " + movie3.getDiscount()+ " SR " );

    }
}