package ru.jumagalief.Human;

public class Human {
        private Name name;
        private final Human father;
        private int height;

        public Human getFather(){
            return father;
        }



        public Human(String name){
            this(new Name(name));
        }

        public Human(Name name){
            this(name,null);
        }

        public Human(String name,Human father){
            this(new Name(name), father);
        }

        public Human(Name name, Human father){
            this(name, father,0);
        }

        public Human(Name name, Human father, int height){
            this.name = name;
            this.father = father;
            this.height = height;



        }


        public String toString() {
            String line = "";

            String familia = getFamilia();
            if (familia != null) {
                line += familia + " ";
            }

            Name name = getName();
            if (name != null && name.getName() != null) {
                line += name.getName() + " ";
            }


            String fatherName = getFatherName();

            if (fatherName != null ) {

                line += fatherName + " ";
            } else if (father != null && father.name.getName() != null ) {

                line += father.name.getName() + "ович ";
            }

            return line;
        }


        public Name getName(){
            return name;
        }

        public String getFatherName(){
            return name.getFathername();
        }

        public String getFamilia(){
            if(this.name.getFamilia() != null){
                return name.getFamilia();
            }else if (this.father != null){
                return this.father.getFamilia();
            }

            return null;
        }

    }
