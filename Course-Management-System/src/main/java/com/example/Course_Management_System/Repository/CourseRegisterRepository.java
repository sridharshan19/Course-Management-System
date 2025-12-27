package com.example.Course_Management_System.Repository;

import com.example.Course_Management_System.Model.CourseRegister;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRegisterRepository extends JpaRepository<CourseRegister, Long> {
}

