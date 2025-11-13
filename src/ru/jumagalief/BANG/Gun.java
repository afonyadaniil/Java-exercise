package ru.jumagalief.BANG;

public class Gun extends Weapon {
    protected final int maxBullets;

    public Gun(int bullets, int maxBullets){
        super(bullets);
        if (maxBullets < 0) throw new RuntimeException();
        this.maxBullets = maxBullets;
    }

    public void setBullets(int bullets){
        if(bullets <0) throw new IllegalArgumentException("Патронов больше 0");
        load(bullets);
    }
    public int getBullets(){
        return ammo();
    }

    public int reload(int countAmmo){
        if(countAmmo<0){
            throw new IllegalArgumentException("Количество патрон не может быть отрицательным.");
        }else{
            int currentAmmo = ammo();
            if(currentAmmo+countAmmo > maxBullets){
                int freeAmmo = maxBullets - currentAmmo;

                setBullets(maxBullets);
                return (countAmmo - (maxBullets - currentAmmo));
            }else{
                setBullets(countAmmo+currentAmmo );
                return (currentAmmo );
            }

        }
    }

    public int unload(){
        this.ammo = 0;
        return 0;
    }

    public boolean isLoad(){
        return ammo() == 0;

    }


    public void shoot(){
        if (ammo() != 0){
            getAmmo();
            System.out.println("BANG!!!!!!");
        }else {
            System.out.println("Klacc");
        }
    }

}
