package com.example.StudentJPA.repository;

import com.example.StudentJPA.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer>
{

    List<Student> findByDept(String Dept);

    void deleteByRno(int rno);

    Student getStudentByRno(int rno);

    @Query(nativeQuery = true, value = "Select * from Student where name=:name and dept =:dept")
    List<Student> findByNameAndDept(@Param("name") String name,@Param("dept") String dept);

}
