package ru.jumagalief.employees;

import java.util.ArrayList;
import java.util.List;

public class Otdel {
    String name;
    Sotrudnik boss;
    List<Sotrudnik> sotrudniks;


    public Otdel(String name, Sotrudnik boss) {
        this.name = name;
        this.boss = boss;
        this.sotrudniks = new ArrayList<>();
    }

    public Otdel(String name) {
        this.name = name;
        this.sotrudniks = new ArrayList<>();
    }



    public void addSotrudnik(Sotrudnik sotrudnik)
    {
        if ( sotrudniks.contains(sotrudnik) )
        {
            throw new IllegalArgumentException("Уже есть.");
        }

        sotrudniks.add(sotrudnik);
        sotrudnik.setOtdel(this);
    }




}
