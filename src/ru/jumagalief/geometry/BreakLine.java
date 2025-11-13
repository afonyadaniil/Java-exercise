package ru.jumagalief.geometry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BreakLine implements Lengthable, Breakable {
    private List<Point> points ;

    public int size(){
        return points.size();
    }

    public BreakLine(Point... points){
        this.points = new ArrayList<>();
        Collections.addAll(this.points, points);
    }

    public void addPoint(Point... points){
        for (Point point : points) {
            this.points.add(point);
        }

    }
    public Point getPoints(int i){
        return points.get(i);
    }
    public BreakLine getBreakLine(){
        return this;
    }

    public double distance(){

        double length = 0;
        for (int i = 0; i < size() - 1; i++) {
            Line line = new Line(getPoints(i),getPoints(i+1));
            length += line.distance();
        }
        return length;



    }

    public String toString(){
        String line = "";
        for (Point point: points){
            line += ("(" + point.x + ";" + point.y + ")");
        }
        return line;
    }


}
