package com.example.Course_Management_System.Controller;

import com.example.Course_Management_System.Model.Course;
import com.example.Course_Management_System.Model.CourseRegister;
import com.example.Course_Management_System.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin("http://localhost:5173/")
@RestController
public class CourseController {

    @Autowired
    CourseService courseService;

    @GetMapping("/courses")
    public List<Course>getAllCourse(){
        return courseService.getAllcourse();
    }

    @GetMapping("/courses/enroll")
    public List<CourseRegister>getAllEnrolledStudents(){
        return courseService.getAllEnrolledStudents();
    }

    @PostMapping("/courses/register")
    public String registerCourse(@RequestBody CourseRegister enrollment){
        courseService.registerCourse(enrollment.getName(),enrollment.getEmailId(),enrollment.getCourseName());
        return "Hi " + enrollment.getName() + ", course registered successfully!";
    }
}
