package ru.jumagalief.geometry;

public final class SubPoint extends Point {
    private int z;

    public SubPoint(int x, int y,int z) {
        super(x, y);
        this.z = z;
    }
    public String toString(){
        return ("(" + x + ";" + y + ";" + z + ")");
    }
}
