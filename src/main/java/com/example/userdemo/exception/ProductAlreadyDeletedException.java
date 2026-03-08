package com.example.userdemo.exception;

public class ProductAlreadyDeletedException extends RuntimeException{
    public ProductAlreadyDeletedException(String msg){
        super(msg);
    }
}
