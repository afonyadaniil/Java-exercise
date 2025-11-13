package ru.jumagalief.geometry;

public class Square {
    Point topLeft;
    private int side;

    public Square(Point topLeft, int side) {
        this.topLeft = topLeft;
        setSide(side);
    }

    public Square(int x, int y, int side) {
        this.topLeft = new Point(x, y);
        setSide(side);
    }


    public void setSide(int side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Длина стороны квадрата должна быть положительным числом.");
        }
        this.side = side;
    }


    public int getSide() {
        return side;
    }
    public String toString() {
        return "Квадрат в точке " + topLeft+ " со стороной " + side;
    }


    public BreakLine breakLineSquare(){
        Point topRight = new Point(topLeft.x + side, topLeft.y);
        Point bottomRight = new Point(topLeft.x + side, topLeft.y + side);
        Point bottomLeft = new Point(topLeft.x, topLeft.y + side);

        return new SubBreakLine(topLeft, topRight, bottomRight, bottomLeft);
    }



}
