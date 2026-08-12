package com.example.StudentJPA.service;

import com.example.StudentJPA.model.Student;
import com.example.StudentJPA.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository repo;

    public List<Student> getAllStudents()
    {
        return repo.findAll();
    }

    public String addStudent(Student student)
    {
        repo.save(student);
        return "Student Added Successfully";
    }

    public Student getStudentByRno(int rno)
    {
        return repo.findById(rno).orElse(new Student());
    }

    public String updateStudent(Student student)
    {
        repo.save(student);
        return "Student updated Successfully";
    }

    public String deleteStudent(int rno)
    {
        repo.deleteById(rno);
        return "Student is Deleted";
    }


    public List<Student> findByDept(String Dept)
    {
        return repo.findByDept(Dept);

    }

    public List<Student> findByNameAndDept(String name, String dept)
    {
        return repo.findByNameAndDept(name,dept);
    }
}
