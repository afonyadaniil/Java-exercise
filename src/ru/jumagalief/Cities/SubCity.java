package ru.jumagalief.Cities;

import java.util.List;

public class SubCity extends City{
    public SubCity(String name){
        super(name);
    }

    @Override
    public void addPath(City name, int price) {
        for (Path path : this.paths) {
            if (path.getName() == name) {
                path.setPrice(price);
                return;
            }
        }

        super.addPath(name, price);

        name.addPath(this,price);

    }


    public List<Path> getPaths() {
        return super.paths;
    }


}
