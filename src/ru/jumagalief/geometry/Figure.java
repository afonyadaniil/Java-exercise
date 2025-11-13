package ru.jumagalief.geometry;

abstract class Figure {
    public abstract double getArea();

    public static double totalArea(Figure... figures) {
        double total = 0;
        for (Figure figure : figures) {
            total += figure.getArea();
        }
        return total;
    }
}

class Rectangle extends Figure {
    private double width, height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }
}

class Kvadrat extends Figure {
    private Rectangle rectangle;

    public Kvadrat(double side) {
        this.rectangle = new Rectangle(side, side);
    }

    @Override
    public double getArea() {
        return rectangle.getArea();
    }
}


class Circle extends Figure {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}


class Triangle extends Figure {
    private double first_side, second_side, third_side;

    public Triangle(double first_side,double second_side,double third_side) {
        this.first_side = first_side;
        this.second_side = second_side;
        this.third_side = third_side;
    }

    @Override
    public double getArea() {
        double halfp = (first_side + second_side + third_side) / 2.0;
        return Math.sqrt(halfp * (halfp - first_side) * (halfp - second_side) * (halfp - third_side));

    }
}


