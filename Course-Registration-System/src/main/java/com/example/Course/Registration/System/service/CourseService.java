package com.example.Course.Registration.System.service;

import com.example.Course.Registration.System.model.Course;
import com.example.Course.Registration.System.model.CourseRegistry;
import com.example.Course.Registration.System.repository.CourseRegistryRepository;
import com.example.Course.Registration.System.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService
{
    @Autowired
    CourseRepository repo;

    @Autowired
    CourseRegistryRepository repo1;

    public List<Course> availableCourses()
    {
        return repo.findAll();
    }

    public List<CourseRegistry> enrolledStudents()
    {
        return repo1.findAll();
    }

    public void register(String name, String emailId, String courseName)
    {
        CourseRegistry courseRegistry=new CourseRegistry(name,emailId,courseName);
        repo1.save(courseRegistry);
    }
}
