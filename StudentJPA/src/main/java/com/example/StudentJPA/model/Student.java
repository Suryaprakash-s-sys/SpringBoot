package com.example.StudentJPA.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Data
public class Student
{
    @Id
    private int rno;
    private String name;
    private String dept;

    public Student(int rno, String name, String dept) {
        this.rno = rno;
        this.name = name;
        this.dept = dept;
    }

    public Student() {

    }
}
