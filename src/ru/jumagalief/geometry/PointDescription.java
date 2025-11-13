package ru.jumagalief.geometry;

import java.util.ArrayList;
import java.util.List;
public class PointDescription {
    private List<Property> listprop = new ArrayList<>();

    public PointDescription(Property... propirties){
        for(Property pr: propirties){
            listprop.add(pr);
        }
    }

    public void addDesc(Property... propirties){
        for(Property pr: propirties){
            listprop.add(pr);
        }

    }

    public void show(){
        for(int i = 0; i < listprop.size(); i++){
            System.out.println(listprop.get(i).toString());
        }

    }
}



class PointCreator{
    private final List<Property> listProperty = new ArrayList<>();

    public PointCreator addProperty(Property property) {
        listProperty.add(property);
        return this;
    }
    public PointDescription create(){
        PointDescription properties = new PointDescription();

        for(Property p: listProperty){
            properties.addDesc(p);
        }

        return properties;
    }

}

class Point2d extends Property {
    public Point2d(Point p){
        super("Point", p);
    }
}

abstract class Property {
    String name;
    Object obj;

    public Property(String name, Object obj){
        this.name = name;
        this.obj = obj;
    }

    @Override
    public String toString() {
        return name + " "+ obj;
    }
}


class Color extends Property {
    public Color(Object val){
        super("color",val);
    }
}