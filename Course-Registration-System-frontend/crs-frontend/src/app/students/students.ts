import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-students',
  imports: [],
  templateUrl: './students.html',
  styleUrl: './students.css',
})
export class Students implements OnInit
{
  ngOnInit(): void {
    this.showStudents();
  }
  showStudents()
  {
    fetch("http://localhost:8080/courses/enrolled")
    .then((response)=>response.json())
    .then((students)=>
      
    {
      let dataTable=document.getElementById("enrolledStds");

      students.forEach((student : any)=>
      {
        let row=
        `
        <td>${student.name}</td>
        <td>${student.emailId}</td>
        <td>${student.courseName}</td>
        `
        dataTable!.innerHTML+=row;
        
      })

      

    })
  }
}
