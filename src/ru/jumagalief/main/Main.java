package ru.jumagalief.main;
import ru.jumagalief.exceptions.*;
import ru.jumagalief.Cities.City;
import ru.jumagalief.Human.Human;
import ru.jumagalief.Human.Name;
import ru.jumagalief.animals.Cat;
import ru.jumagalief.animals.Meowable;
import ru.jumagalief.animals.Student;
import ru.jumagalief.employees.Otdel;
import ru.jumagalief.employees.Sotrudnik;
import ru.jumagalief.geometry.*;
import ru.jumagalief.other.Drobi;
import java.math.BigInteger;
import java.util.ArrayList;

import static java.lang.Integer.*;
import static java.lang.Math.*;
import ru.jumagalief.geometry.Point;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        Point one = new Point(12, 3);
        Point two = new Point(23, 8);

        Point point3 = new Point(5, 10);
        Point point4 = new Point(25, 10);

        Line line = new Line(one, two);
        Line line2 = new Line(point3, point4);
        Line line3 = new Line(one, point4);

        Line line33 = new Line(new Point(one.getX(), one.getY()), new Point(point4.getX(), point4.getY()));



        System.out.println(line.distance());


        Name name1 = new Name("Чудов", null, null);
        Name name2 = new Name("Чудов", "Петр", null);
        Name name3 = new Name(null, "Борис", null);

        Human human1 = new Human(name1);
        Human human2 = new Human(name2,human1);
        Human human3 = new Human(name3,human2);

        Human hh = human2.getFather();

        System.out.println(hh);



        BreakLine breakLine = new BreakLine(one, two);
        breakLine.addPoint(point3,point4);


        System.out.println(breakLine.distance());

        Student student = new Student("Вася",2,4,3,2,3);
        Student student1 = new Student("Петя");


        System.out.println(student.isFive());


        City A = new City("A", new ArrayList<>());
        City B = new City("B", new ArrayList<>());
        City C = new City("C", new ArrayList<>());
        City D = new City("D", new ArrayList<>());
        City E = new City("E", new ArrayList<>());
        City F = new City("F", new ArrayList<>());



        A.addPath(B, 5);
        A.addPath(D, 6);
        A.addPath(F, 1);

        B.addPath(A, 5);
        B.addPath(C, 3);

        C.addPath(B, 3);
        C.addPath(D, 4);

        D.addPath(C, 4);
        D.addPath(E, 2);
        D.addPath(A, 6);

        E.addPath(F, 2);

        F.addPath(B, 1);

        A.addPath(B,6);


        System.out.println(A);



        Otdel it = new Otdel("IT");
        Otdel mark = new Otdel("Marketing");

        Sotrudnik sotrudnik1 = new Sotrudnik("Козлов", it);
        Sotrudnik sotrudnik2 = new Sotrudnik("Петров", it);
        Sotrudnik sotrudnik3 = new Sotrudnik("Сидоров", it);


        Cat bars = new Cat("bars");

        bars.meow(3);

        Square square = new Square(5,3,23);

        BreakLine breakLine1 = square.breakLineSquare();

        System.out.println(breakLine1.distance());


        Point point15 = new Point(15,25);




        Drobi drob1 = new Drobi(4,5);
        Drobi drob2 = new Drobi(3,10);

        System.out.println(drob1.sum(drob2));

        Drobi drob = new Drobi(5,-10);


        SubBreakLine sb = new SubBreakLine(one,two,point3,point4);
        System.out.println(getLinkedBreakline(line,sb));

        PointDescription p2 = new ColorPointCreator().addColor("Green").addPoint(new Point(0,0)).addX(3).addY(4).create();

        p2.show();

        System.out.println(plus(7,new Drobi(11,3),3.21,new BigInteger("12345678912345678912")));


        if (args.length == 2){
            double result = powString(args[0],args[1]);
            System.out.println("Возведение в степень: "+ result);
        }

        java.awt.Point awtPoint = new java.awt.Point(3,4);
        Point myPoint = new Point(3,4);

        System.out.println(awtPoint);
        System.out.println(myPoint);

    }

    public static double powString(String x, String y){
        double num1 = parseInt(x);
        double num2 = parseInt(y);
        return pow(num1,num2);
    }

    public static double plus(Number... numbers){
        double count = 0.0;
        for (Number number : numbers) {
            count += number.doubleValue();
        }
        return count;
    }

    public static void meowanie(Meowable... meowables){
        for (Meowable mw: meowables){
            mw.meow();
        }
    }

    public static double sumLen(Lengthable... sumLengths){
        double total = 0;
        for (Lengthable sumLength : sumLengths) {
            total += sumLength.distance();
        }
        return total;
    }

    public static BreakLine getLinkedBreakline(Breakable... breakables){
        BreakLine breakLine = new BreakLine();
        for(Breakable br: breakables){
            for(int i = 0; i< br.getBreakLine().size();i++){
                breakLine.addPoint(br.getBreakLine().getPoints(i));
            }
        }
        return breakLine;
    }
    public void ex1() {
        Connection connection = new Connection("ermakov.edu");
        
        try {
            for (int i = 0; i < 10; i++) {
                try {
                    String data = connection.getData();
                    System.out.println(data);
                } catch (ConnectionFailedException e) {
                    System.out.println(e.getMessage());
                }
            }
        } finally {
            connection.close();
        }
    }
    public static List<Double> firstDivide(List<String> strings){
        List<Double> num = new ArrayList<>();
        List<Double> results = new ArrayList<>();
        for (String str : strings) {
            try {
                double number = Double.parseDouble(str);
                numbers.add(number);
            } catch (NumberFormatException e) {
               continue
                            }
        }
        double firstNumber = numbers.get(0);

        for (int i = 1; i < numbers.size(); i++) {
            double divisor = numbers.get(i);
            if (divisor == 0) {
                                continue;
            }
            results.add(firstNumber / divisor);
        }

        return results;
    }
    
    public static void ex3() {
        List<String> constructorArgs;
        List<String> addArgs;

        try {
            List<Student> students = convert(constructorArgs, addArgs);
            printStudents(students);
        } catch (InvalidGradeException e) {
            try {
                List<Student> students = convert(constructorArgs, new ArrayList<>());
                printStudents(students);
            } catch (InvalidGradeException ex) {
                System.out.println("студента " + ex.getMessage() + " создать невозможно");
            }
        }
    }
    public static void convert(List<String> constructorArgs, List<String> addArgs){
        return; 
    }
}



