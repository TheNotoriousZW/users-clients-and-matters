package com.users.userservice.exceptionHandling;



public class UserNotFoundException extends RuntimeException{
    private final String code;

    public UserNotFoundException(String message){
        super(message);
        this.code = "NOT_FOUND";
    }

    public UserNotFoundException(String message, String code){
        super(message);
        this.code = code;
    }

    public String getCode(){
        return code;
    }
}
