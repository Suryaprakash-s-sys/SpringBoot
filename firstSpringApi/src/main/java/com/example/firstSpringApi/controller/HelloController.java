package com.example.firstSpringApi.controller;

import com.example.firstSpringApi.service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController
{

    @Autowired
    public HelloService service;

    @GetMapping("/")
    public String greet()
    {
        return service.greet();
    }
}
