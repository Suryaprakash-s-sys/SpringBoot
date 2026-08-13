import { Routes } from '@angular/router';
import { Home } from './home/home';
import { Courses } from './courses/courses';
import { Register } from './register/register';
import { Students } from './students/students';

export const routes: Routes = [
  {
    path: '',
    component: Home
  },
  {
    path: 'courses',
    component: Courses
  },
  {
    path:'register',
    component:Register
  },
  {
    path:"students",
    component:Students
  }
];