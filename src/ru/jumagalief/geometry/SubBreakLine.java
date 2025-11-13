package ru.jumagalief.geometry;

public class SubBreakLine extends BreakLine {
    public Point getPoints(int i){
        if(i == super.size()){
            return getPoints(0);
        }

        return super.getPoints(i);
    }

    public int size(){
        return super.size() + 1;
    }


    public SubBreakLine(Point... points){
        super(points);
    }




}
