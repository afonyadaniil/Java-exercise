package ru.jumagalief.exceptions;

public class ResourceClosedException extends RuntimeException {
    
    public ResourceClosedException() {
        super("Попытка использования закрытого ресурса");
    }
}