package com.example.firstSpringBootCode;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Sketch implements Writer
{
    public void write()
    {
        System.out.println("Written using sketch");
    }
}
