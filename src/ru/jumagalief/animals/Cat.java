package ru.jumagalief.animals;

public class Cat implements Meowable{
    String name;

    public Cat(String name) {
        this.name = name;
    }

    public String toString() {
        return ("Кот: " + name);
    }

    public void meow() {
        System.out.println(name + ": meow");

    }

    public void meow(int n) {
        String line = name + ": ";

        for (int i = 0; i < n-1; i++){
            line += "meow-";
        }
        line += "meow!";
        System.out.println(line);
    }
}
