package org.example;

public class Student {

    private int age;
    private int roll;
    private Writer writer;

    public Student(int age, int roll, Writer writer) {
        this.age = age;
        this.roll = roll;
        this.writer = writer;
    }

    public Student()
    {

    }

    public void writeExam()
    {
        writer.write();
    }
}