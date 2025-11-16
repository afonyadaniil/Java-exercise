package ru.jumagalief.exceptions;

public class InvalidGradeException extends RuntimeException {
    public InvalidGradeException() {
        super();
    }

    public InvalidGradeException(String studentName) {
        super("Недопустимая оценка для студента: " + studentName);
    }
}
