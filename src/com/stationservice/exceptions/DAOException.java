package com.stationservice.exceptions;

/**
 * Exception personnalisée pour les opérations DAO
 */
public class DAOException extends Exception {
    
    public DAOException(String message) {
        super(message);
    }
    
    public DAOException(String message, Throwable cause) {
        super(message, cause);
    }
}