package ru.jumagalief.other;

public class House {
    private final int floors;


    public House(int floors){

        if(floors <=0){
            throw new IllegalArgumentException("Этажей должно быть больше 0");
        }else{
            this.floors = floors;
        }
    }


    public String toString() {
        if (floors == 1) {
            return "дом с " + floors + " этажом";
        } else {
            return "дом с " + floors + " этажами";
        }
    }


}
