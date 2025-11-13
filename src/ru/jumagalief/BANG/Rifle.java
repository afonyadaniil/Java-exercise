package ru.jumagalief.BANG;

public class Rifle extends Gun {
    int attackSpeed;

    public Rifle() {
        this(30);
    }

    public Rifle(int maxBullets) {
        this(maxBullets, maxBullets / 2);
    }

    public Rifle(int maxBullets, int attackSpeed) {
        super(maxBullets, maxBullets);
        if (maxBullets <= 0) {
            throw new IllegalArgumentException("Максимум патронов должен быть больше нуля");
        }
        if (attackSpeed <= 0) {
            throw new IllegalArgumentException("Скорострельность должна быть больше нуля");
        }
        this.attackSpeed = attackSpeed;
    }


    public void setAttackSpeed(int count){
        if(count <0){
            throw new IllegalArgumentException("Введите положительное число.");
        }
    }

    public void shoot(){
        int totalBullet;
        if(attackSpeed > ammo()){
            totalBullet = ammo();
        }else {
            totalBullet = attackSpeed;
        }

        for(int i = 0; i<attackSpeed;i++){
            super.shoot();
        }
        if (totalBullet == 0) {
            System.out.println("Klacc");
        }

    }

    public void shoot(int seconds){
        if (seconds <= 0) {
            throw new IllegalArgumentException("Время должно быть положительным");
        }
        int totalBullet;

        if(attackSpeed*seconds > ammo()){
            totalBullet = ammo();
        }else {
            totalBullet = attackSpeed*seconds;
        }

        for (int i = 0; i < totalBullet; i++) {
            super.shoot();
        }
        if (totalBullet == 0) {
            System.out.println("Klacc");
        }
    }
}
