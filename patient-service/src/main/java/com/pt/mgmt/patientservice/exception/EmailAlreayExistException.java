package com.pt.mgmt.patientservice.exception;

public class EmailAlreayExistException extends RuntimeException{
    public EmailAlreayExistException(String message) {
        super(message);
    }
}
