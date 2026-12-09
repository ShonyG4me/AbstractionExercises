//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println(" ---------Movable 1-----------");
        Movable m1 = new MovablePoint(1, 1, 1, 1);
        m1.moveUp();
        m1.moveDown();
        m1.moveRigh();
        m1.moveLeft();

        System.out.println(" ---------Movable 2-----------");
        Movable m2 = new MovablePoint(2, 2, 2, 2);
        m2.moveUp();
        m2.moveDown();
        m2.moveRigh();
        m2.moveLeft();

        System.out.println(" ---------Movable 3-----------");
        Movable m3 = new MovablePoint(3,3,3,3);
        m3.moveUp();
        m3.moveDown();
        m3.moveRigh();
        m3.moveLeft();

        System.out.println(" ---------Movable 4-----------");
        Movable m4 = new MovablePoint(4,4,4,4);
        m4.moveUp();
        m4.moveDown();
        m4.moveRigh();
        m4.moveLeft();

    }
}