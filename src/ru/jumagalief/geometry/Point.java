package ru.jumagalief.geometry;


public sealed class Point permits SubPoint {
    int x;
    int y;

    public boolean equals(Object obj){
        if (!(obj instanceof Point)) return false;
        Point p = (Point) obj;
        return x == p.x && y == p.y;

    }
    public int hashCode(){
        return java.util.Objects.hash(super.hashCode(), x, y);
    }

    public String toString(){
        return ("(" + x + ";" + y + ")");
    }

    public int getY() {
        return y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Point(int x, int y){
        this.x = x;
        this.y = y;
    }
}

