package com.example.firstSpringApi.service;

import org.springframework.stereotype.Service;

@Service
public class HelloService
{
    public String greet()
    {
        return "Hello from First Api service Welcome";
    }
}
