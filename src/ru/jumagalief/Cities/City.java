package ru.jumagalief.Cities;

import java.util.ArrayList;
import java.util.List;

public class City {
    protected String name;
    protected List<Path> paths;



    public City(String name) {
        this(name,new ArrayList<>());
    }

    public City(String name, List<Path> paths) {
        this.name = name;
        this.paths = new ArrayList<>();
    }
    public String getName(){
        return  name;
    }


    public String toString() {
        String line = "Город " + name + ": ";
        for (Path path : paths) {
            line += path.name.name + "-" + path.price + "; ";
        }
        return line;
    }
    public void addPath(City name, int price){
        for (Path path : paths) {
            if (path.getName() == name) {
                path.setPrice(price);
                return;
            }
        }
        paths.add(new Path(name, price));
    }
    public void removePath(City name) {
        for (int i = 0; i < paths.size(); i++) {
            if (paths.get(i).getName().equals(name)) {
                paths.remove(i);
                return;
            }
        }
    }

    public City minPath() {
        if (paths.isEmpty()) {
            return null;
        }

        Path minPath = paths.getFirst();


        for (Path path : paths) {
            if (path.price < minPath.price) {
                minPath = path;
            }
        }

        return minPath.name;
    }
}