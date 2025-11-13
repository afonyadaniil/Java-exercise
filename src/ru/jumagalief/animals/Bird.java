package ru.jumagalief.animals;

import java.util.Random;

abstract class Bird {
    public abstract void sing();

    public static void songBirds(Bird... birds){
        for(Bird bird:birds){
            bird.sing();
        }
    }
}


class Sparrow extends Bird{
    @Override
    public void sing() {
        System.out.println("Чирик!");
    }
}

class Cuckoo extends Bird{
    Random random = new Random();
    @Override
    public void sing() {
        int count = random.nextInt(10);
        for (int i = 0; i < count; i++) {
            System.out.println("ку-ку");
        }
    }
}

class Parrot extends Bird{
    private String songText;
    Random random = new Random();

    public Parrot(String songText){
        this.songText = songText;
    }

    public void sing(){
        int count = random.nextInt(songText.length());
        String result = "";

        for (int i = 0; i < count; i++) {
            result += songText.charAt(i);
        }

        System.out.println(result);
    }
}
