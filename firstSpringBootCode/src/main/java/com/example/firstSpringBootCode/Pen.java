package com.example.firstSpringBootCode;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class Pen implements Writer
{

    public void write()
    {
        System.out.println("Written using pen");
    }

}
