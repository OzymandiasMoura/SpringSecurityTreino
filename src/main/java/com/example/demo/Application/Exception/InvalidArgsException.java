package com.example.demo.Application.Exception;

public class InvalidArgsException extends RuntimeException
{
    public InvalidArgsException(String message)
    {
        super(message);
    }
}
