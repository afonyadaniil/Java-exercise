package ru.jumagalief.animals;

public abstract class Rule {
    public abstract boolean check(int i);
    public abstract boolean isGenius(int mark);
}


class Rule2to5 extends Rule{

    @Override
    public boolean check(int i) {
        return i >= 2 && i <= 5;
    }

    @Override
    public boolean isGenius(int mark) {
        return mark == 5;
    }
}

class Rulefree extends Rule{

    @Override
    public boolean check(int i) {
        return true;
    }

    @Override
    public boolean isGenius(int mark) {
        return true;
    }
}
