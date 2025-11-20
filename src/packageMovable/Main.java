package packageMovable;

public class Main {
    public static void main(String[] args) {
        MovablePoint point = new MovablePoint(0, 0, 1, 1);
        System.out.println(point);
        point.moveRight();
        point.moveDown();
        System.out.println("After moving: " + point);

        MovableCircle circle = new MovableCircle(5, 5, 2, 2, 10);
        System.out.println(circle);
        circle.moveLeft();
        circle.moveUp();
        System.out.println("After moving: " + circle);
    }
}
