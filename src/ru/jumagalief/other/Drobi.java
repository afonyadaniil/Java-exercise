package ru.jumagalief.other;

public class Drobi extends Number implements Cloneable{
    private final int topNumber;
    private final int botNumber;


    public Drobi(int topNumber, int botNumber) {
        if (botNumber == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю.");
        }

        if (botNumber < 0) {
            topNumber = -topNumber;
            botNumber = -botNumber;
        }


        int nod = nod(Math.abs(topNumber), Math.abs(botNumber));
        this.topNumber = topNumber / nod;
        this.botNumber = botNumber / nod;

    }


    public Drobi() {
        this(0, 1);
    }

    public boolean equals(Object object) {
        if (!(object instanceof Drobi)) return false;
        Drobi drobi = (Drobi) object;
        return topNumber == drobi.topNumber && botNumber == drobi.botNumber;
    }

    public int hashCode() {
        return java.util.Objects.hash(super.hashCode(), topNumber, botNumber);
    }

    @Override
    public Drobi clone(){
        return new Drobi(topNumber,botNumber);
    }

    @Override
    public int intValue() {
        return topNumber / botNumber;
    }

    @Override
    public long longValue() {
        return topNumber / botNumber;
    }

    @Override
    public float floatValue() {
        return (float) topNumber / botNumber;
    }

    @Override
    public double doubleValue() {
        return (double) topNumber / botNumber;
    }


    private int nod(int first, int second) {
        while (second != 0) {
            int temp = second;
            second = first % second;
            first = temp;
        }
        return first;
    }


    public Drobi mult(Drobi drobi2) {
        int newTop = this.topNumber * drobi2.topNumber;
        int newBot = this.botNumber * drobi2.botNumber;
        return new Drobi(newTop, newBot);
    }


    public Drobi div(Drobi drobi2) {
        if (drobi2.topNumber == 0) {
            throw new IllegalArgumentException("Нельзя делить на ноль.");
        }
        int newTop = this.topNumber * drobi2.botNumber;
        int newBot = this.botNumber * drobi2.topNumber;
        return new Drobi(newTop, newBot);
    }


    public Drobi sum(Drobi drobi2) {
        int newBot = this.botNumber * drobi2.botNumber;
        int newTop = this.topNumber * drobi2.botNumber + drobi2.topNumber * this.botNumber;
        return new Drobi(newTop, newBot);
    }


    public Drobi minus(Drobi drobi2) {
        int newBot = this.botNumber * drobi2.botNumber;
        int newTop = this.topNumber * drobi2.botNumber - drobi2.topNumber * this.botNumber;
        return new Drobi(newTop, newBot);
    }


    public String toString() {
        return topNumber + "/" + botNumber;
    }
}