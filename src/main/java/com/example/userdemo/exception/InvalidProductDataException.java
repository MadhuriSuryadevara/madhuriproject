package com.example.userdemo.exception;

public class InvalidProductDataException extends RuntimeException{

    public InvalidProductDataException(String msg){
        super(msg);
    }
}
