package com.java.kg.employees.exception;


import lombok.Getter;

@Getter
public class EmployeeException extends RuntimeException{
    private final String code;
    private final String message;

    public EmployeeException(String code, String message){
        super(message);
        this.code = code;
        this.message = message;
    }
}
