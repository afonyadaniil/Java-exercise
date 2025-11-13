package ru.jumagalief.BANG;

public class Banger {
    private String name;
    private Weapon weapon;

    public Banger(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public Weapon getGun(){
        return weapon;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setGun(Weapon gun){
        this.weapon = gun;
    }

    public void Bang(){
        if(weapon == null){
            System.out.println("Не могу стрелять");
            return;
        }
        weapon.shoot();
    }
}
