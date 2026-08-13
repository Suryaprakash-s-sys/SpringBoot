import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-courses',
  standalone:true,
  imports: [],
  templateUrl: './courses.html',
  styleUrl: './courses.css',
})
export class Courses implements OnInit
{

  ngOnInit()
  {
    this.showCourses();
  }

  showCourses() {

  fetch("http://localhost:8080/courses")
    .then((response) => response.json())
    .then((courses) => {

      let dataTable = document.getElementById("coursetable");

      courses.forEach((course: any) => {

        let row =
          `<tr>
            <td>${course.courseId}</td>
            <td>${course.courseName}</td>
            <td>${course.trainer}</td>
            <td>${course.durationInWeeks}</td>
          </tr>`;

        dataTable!.innerHTML += row;
      });

    });
}

}
