package ru.jumagalief.Human;

public class Name {
    private String familia;
    private String name;
    private String fathername;

    public Name(String name){
        this(null,name);
    }


    public Name(String familia,String name){
        this(familia,name,null);
    }

    public Name(String familia,String name,String fathername){

        if (familia != null && !familia.isEmpty() || name != null && !name.isEmpty() || fathername != null && !fathername.isEmpty()){
            this.familia = familia;
            this.name = name;
            this.fathername = fathername;
        }else{
            throw new IllegalArgumentException("Заполните хотя бы одно поле");
        }


    }

    public String getFamilia(){
        return familia;
    }
    public String getName(){
        return name;
    }
    public String getFathername(){
        return fathername;
    }

    public void setName(String name){
        this.name = name;
    }

    public String toString(){
        String fio = "";
        if(familia != null && familia != "" ){
            fio += familia + " ";
        }
        if(name != null && name != ""){
            fio += name + " ";

        }
        if(fathername != null && fathername != ""){
            fio += fathername + " ";
        }

        return fio;
    }



}
