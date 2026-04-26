package com.pearl.hein.springproj2.exceptions;

public class NoRecordFoundException extends Exception{
    private String message;
    public NoRecordFoundException(String message){
        super(message);
    }
}
