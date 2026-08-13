package com.example.Course.Registration.System.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Data
@AllArgsConstructor
public class Course
{
    @Id
    private int courseId;
    private String courseName;
    private String trainer;
    private int durationInWeeks;

    public Course() {

    }
}
