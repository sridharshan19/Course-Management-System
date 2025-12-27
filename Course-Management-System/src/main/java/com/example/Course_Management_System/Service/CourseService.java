package com.example.Course_Management_System.Service;

import com.example.Course_Management_System.Model.Course;
import com.example.Course_Management_System.Model.CourseRegister;
import com.example.Course_Management_System.Repository.CourseRegisterRepository;
import com.example.Course_Management_System.Repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {
    @Autowired
    CourseRegisterRepository courseRegisterRepository;
    @Autowired
    CourseRepository courseRepository;

    public List<Course> getAllcourse() {
        return courseRepository.findAll();
    }

    public List<CourseRegister> getAllEnrolledStudents() {
        return courseRegisterRepository.findAll();
    }

    public void registerCourse(String name, String emailId, String courseName) {
        CourseRegister courseRegister = new CourseRegister(name,emailId,courseName);
        courseRegisterRepository.save(courseRegister);
    }
}
