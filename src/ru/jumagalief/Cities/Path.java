package ru.jumagalief.Cities;

public class Path {
    City name;
    int price;

    public Path(City name, int price){
        this.name = name;
        this.price = price;
    }
    public City getName() {
        return name;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public int getPrice(){
        return price;
    }
    public String toString() {
        return name.getName() + " - " + price;
    }
}
