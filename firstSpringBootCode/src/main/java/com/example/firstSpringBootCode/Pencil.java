package com.example.firstSpringBootCode;

import org.springframework.stereotype.Component;

@Component
public class Pencil implements  Writer
{
    public void write()
    {
        System.out.println("Written using Pencil");
    }
}
