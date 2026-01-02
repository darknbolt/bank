package org.backend.exceptions;

public class DomainException extends RuntimeException{
    private final String code;

    public DomainException(String code) {
        this.code = code;
    }

    public String getCode() { return code; }
}
