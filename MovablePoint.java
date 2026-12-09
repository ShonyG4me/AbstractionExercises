public class MovablePoint implements Movable {

    private int x;
    private int y;
    private int xSpeed;
    private int ySpeed;

    //con
    public MovablePoint(int x, int y, int xSpeed, int ySpeed) {
        this.x = x;
        this.y = y;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    //override methods
    public void moveUp(){
        System.out.println(y += ySpeed );
    };
    public void moveDown(){
        System.out.println(y -= ySpeed );
    };
    public void moveLeft(){
        System.out.println(x -= xSpeed );
    };
    public void moveRigh(){
        System.out.println(x += xSpeed );
    };
}
