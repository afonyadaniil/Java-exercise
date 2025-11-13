package ru.jumagalief.employees;

public class Sotrudnik {
    String name;
    Otdel otdel;



    public Sotrudnik(String name, Otdel otdel  ){
        this.name = name;
        this.otdel = otdel;
        otdel.addSotrudnik(this);
    }

    public Sotrudnik(String name){
        this.name = name;
    }



    public String toString(){
        if (otdel.boss== this){
            return name + " начальник отдела " + otdel.name;
        } else if (otdel.boss != null) {
            return name + " работает в отделе " + otdel.name + " начальник которого " + otdel.boss.name;
        }else {
            return name + " работает в отделе " + otdel.name + " начальник не указан";
        }
    }


}

