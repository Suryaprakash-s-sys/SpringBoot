package com.example.StudentCRUD.service;

import com.example.StudentCRUD.model.Student;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class StudentService {


    List<Student> Students=new ArrayList<>(Arrays.asList(
            new Student(1,"Surya","ECE"),
            new Student(2,"Krishna","ECE")
    ));

    public List<Student> getStudents()
    {
        return Students;
    }

    public Student getStudentByRno(int rno)
    {
        int index=0;
        for(int i=0;i<Students.size();i++)
        {
            if(Students.get(i).getRno()==rno)
                index=i;


        }

        return Students.get(index);
    }

    public void addStudent(Student student)
    {
            Students.add(student);
    }

    public String updateStudent(Student student)
    {
        int index=0;
        boolean found=false;
        for(int i=0;i<Students.size();i++)
        {
            if(Students.get(i).getRno()==student.getRno())
            {
                found=true;
                index=i;
                break;
            }
        }

        if(found)
        {
            Students.set(index,student);
            return "Student Updated Successfully";
        }
        else
        {
            return "Student data not found";
        }
    }

    public String deleteStudent(int rno)
    {
        int index=0;
        boolean found=false;
        for(int i=0;i<Students.size();i++)
        {
            if(Students.get(i).getRno()==rno)
            {
                index=i;
                found=true;
                break;
            }
        }

        if(found)
        {
            Students.remove(index);
            return "Student Removed Successfully";
        }
        else
        {
            return "Student data not Found";
        }
    }
}
