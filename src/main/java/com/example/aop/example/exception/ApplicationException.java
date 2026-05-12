package com.example.aop.example.exception;


import com.example.aop.example.annotation.Throw;

@Throw
public class ApplicationException extends RuntimeException{

    public ApplicationException(String message) {
        super(message);
    }

    public ApplicationException(Throwable cause) {
        super(cause);
    }
}
