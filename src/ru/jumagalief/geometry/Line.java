package ru.jumagalief.geometry;

public class Line implements Lengthable, Breakable {
    private Point start;
    private Point end;

    public Line(Point start, Point end) {
        this.start = new Point(start.x,start.y);
        this.end = new Point(end.x,end.y);
    }
    public Line(int x1, int y1, int x2, int y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }
    public BreakLine getBreakLine(){
        return new BreakLine(start,end);
    }
    public Point getStart(){
        return new Point(start.x,start.y);
    }
    public Point getEnd(){
        return new Point(end.x, end.y);
    }
    public void setStart(Point p){
        this.start = new Point(p.x, p.y);
    }
    public void setEnd(Point p){
        this.end = new Point(p.x, p.y);
    }



    public String toString() {
        return ("Линия от {" + start.x + ";" + start.y + "} до {" + end.x + ";" + end.y + "}");
    }

    public double distance(){
        return Math.sqrt(Math.pow(end.x - start.x, 2) + Math.pow(end.y - start.y, 2));
    }


}
