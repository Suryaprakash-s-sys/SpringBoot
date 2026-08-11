package com.example.StudentJPA.repository;

import com.example.StudentJPA.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer>
{


    void deleteByRno(int rno);

    Student getStudentByRno(int rno);
}
