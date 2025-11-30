package com.insea.esim_backend.exceptions;

public class RessourceIntrouvableException extends RuntimeException{
    public RessourceIntrouvableException(String message) {
        super(message);
    }
}
