package ru.jumagalief.animals;

import ru.jumagalief.exceptions.InvalidGradeException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Student {
    private String name;
    private List<Integer> marks;
    private Rule rule;

    public Student(String name ,Integer... marks){
        this(name,new Rulefree(),marks);
    }
    public Student(String name,Rule rule ,Integer... marks){
        this.name = name;
        this.marks = new ArrayList<>();
        this.rule = rule;
        addMark(marks);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Student student)) return false;
        return Objects.equals(name, student.name) && (student.markAVG() == markAVG());
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, markAVG());
    }

    public void addMark(Integer... marks){

        for(int mark: marks){
            if(rule.check(mark)){
                this.marks.add(mark);
            }
            else{
                throw new InvalidGradeException("Оценка не по правилу.");
            }
        }
    }

    public List<Integer> getMarks(){
        return new ArrayList<>(marks);
    }

    public String toString(){
        return (name + ":" + marks);
    }


    public double markAVG(){
        double avg = 0;
        double count = 0;
        if (marks != null){
            for (Integer mark : marks){
                avg += mark;
                count++;
            }
        }
        if(count != 0){
            avg /= count;
        }else{
            avg = 0;
        }

        return avg;
    }

    public boolean isFive(){
        if(this.marks == null || this.marks.isEmpty()){
            return false;
        }
        for(int mark: this.marks){
            if(!rule.isGenius(mark)){
                return false;
            }
        }
        return true;
    }

}

