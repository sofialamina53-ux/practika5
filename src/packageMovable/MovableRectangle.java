package packageMovable;

public class MovableRectangle implements Movable {
    // Верхняя левая точка прямоугольника
    private MovablePoint topLeft;

    // Нижняя правая точка прямоугольника
    private MovablePoint bottomRight;


    public MovableRectangle(int x1, int y1, int x2, int y2, int xSpeed, int ySpeed) {
        // Создаем две точки с одинаковой скоростью
        this.topLeft = new MovablePoint(x1, y1, xSpeed, ySpeed);
        this.bottomRight = new MovablePoint(x2, y2, xSpeed, ySpeed);
    }

    /**
     * Проверяет, что обе точки прямоугольника имеют одинаковую скорость
     * Это важно для сохранения формы прямоугольника при перемещении
     * @return true если скорости одинаковы, false в противном случае
     */
    public boolean hasSameSpeed() {
        return topLeft.getXSpeed() == bottomRight.getXSpeed() &&
                topLeft.getYSpeed() == bottomRight.getYSpeed();
    }

    /**
     * Перемещение прямоугольника вверх
     * Перед перемещением проверяется одинаковость скоростей точек
     */
    @Override
    public void moveUp() {
        if (hasSameSpeed()) {
            topLeft.moveUp();
            bottomRight.moveUp();
        } else {
            System.out.println("Error: Points have different speeds! Cannot move rectangle.");
        }
    }

    /**
     * Перемещение прямоугольника вниз
     * Перед перемещением проверяется одинаковость скоростей точек
     */
    @Override
    public void moveDown() {
        if (hasSameSpeed()) {
            topLeft.moveDown();
            bottomRight.moveDown();
        } else {
            System.out.println("Error: Points have different speeds! Cannot move rectangle.");
        }
    }

    /**
     * Перемещение прямоугольника влево
     * Перед перемещением проверяется одинаковость скоростей точек
     */
    @Override
    public void moveLeft() {
        if (hasSameSpeed()) {
            topLeft.moveLeft();
            bottomRight.moveLeft();
        } else {
            System.out.println("Error: Points have different speeds! Cannot move rectangle.");
        }
    }

    /**
     * Перемещение прямоугольника вправо
     * Перед перемещением проверяется одинаковость скоростей точек
     */
    @Override
    public void moveRight() {
        if (hasSameSpeed()) {
            topLeft.moveRight();
            bottomRight.moveRight();
        } else {
            System.out.println("Error: Points have different speeds! Cannot move rectangle.");
        }
    }

    /**
     * Представление прямоугольника в виде строки
     * @return строковое представление прямоугольника
     */
    @Override
    public String toString() {
        return "MovableRectangle with topLeft at (" + topLeft.getX() + ", " + topLeft.getY() +
                ") and bottomRight at (" + bottomRight.getX() + ", " + bottomRight.getY() +
                ") with speed (" + topLeft.getXSpeed() + ", " + topLeft.getYSpeed() + ")" +
                "\nSame speed: " + hasSameSpeed();
    }

    // Геттеры для доступа к точкам прямоугольника

    /**
     * @return верхняя левая точка прямоугольника
     */
    public MovablePoint getTopLeft() {
        return topLeft;
    }

    /**
     * @return нижняя правая точка прямоугольника
     */
    public MovablePoint getBottomRight() {
        return bottomRight;
    }
}
