package com.example.StudentJPA.controller;

import com.example.StudentJPA.model.Student;
import com.example.StudentJPA.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController
{
    @Autowired
    StudentService service;

    @GetMapping("students")
    public List<Student> getAllStudents()
    {
        return service.getAllStudents();
    }

    @GetMapping("students/{rno}")
    public Student getStudentByRno(@PathVariable("rno") int rno)
    {
        return service.getStudentByRno(rno);
    }

    @PostMapping("students")
    public String addStudent(@RequestBody Student student)
    {
        return service.addStudent(student);

    }

    @PutMapping("students")
    public String updateStudent(@RequestBody Student student)
    {
        return service.updateStudent(student);

    }

    @DeleteMapping("students/{rno}")
    public String deleteStudent(@PathVariable("rno") int rno)
    {
        return service.deleteStudent(rno);
    }


}
