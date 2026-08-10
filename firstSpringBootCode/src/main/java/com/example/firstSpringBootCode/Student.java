package com.example.firstSpringBootCode;

import org.springframework.stereotype.Component;

@Component
public class Student
{
    int rno;
    public void show()
    {
        System.out.println(rno);
    }
}
