package com.example.Course.Registration.System.controller;

import com.example.Course.Registration.System.model.Course;
import com.example.Course.Registration.System.model.CourseRegistry;
import com.example.Course.Registration.System.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:4200")
public class CourseController
{
    @Autowired
    CourseService service;

    @GetMapping("courses")
    public List<Course> availableCourses()
    {
        return service.availableCourses();
    }

    @GetMapping("courses/enrolled")
    public List<CourseRegistry> enrolledStudents()
    {
        return service.enrolledStudents();
    }

    @PostMapping("courses/register")
        public String register(@RequestParam("name") String name,@RequestParam("emailId") String emailId,@RequestParam("courseName") String courseName)
    {
        service.register(name,emailId,courseName);
        return "Congratulations !" + name + " you are Successfully registered " + courseName;
    }
}
