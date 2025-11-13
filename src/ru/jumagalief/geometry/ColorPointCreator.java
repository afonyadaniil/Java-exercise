package ru.jumagalief.geometry;

public class ColorPointCreator{
    private String color;
    private Point point;

    public ColorPointCreator addColor(String color) {
        this.color = color;
        return this;
    }

    public ColorPointCreator addX(int x) {
        this.point.x = x;
        return this;
    }

    public ColorPointCreator addY(int y) {
        this.point.y = y;
        return this;
    }

    public ColorPointCreator addPoint(Point point){
        this.point = point;
        return this;
    }

    public PointDescription create(){
        PointDescription properties = new PointDescription();

        properties.addDesc(new Point2d(point));
        properties.addDesc(new Color(color));

        return properties;
    }
}
