package com.codepred.codepred_todo.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String error) {
        super(error);
    }
}