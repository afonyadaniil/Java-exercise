package ru.jumagalief.exceptions;

public class NetworkConnectionLostException extends Exception {
    
    public NetworkConnectionLostException() {
        super();
    }

    public NetworkConnectionLostException(String message) {
        super(message);
    }

    public NetworkConnectionLostException(Throwable cause) {
        super(cause);
    }

    public NetworkConnectionLostException(String message, Throwable cause) {
        super(message, cause);
    }
}