package com.example.Course_Management_System.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class CourseRegister {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    private String name;
    private String emailId;
    private String courseName;

    public CourseRegister(String name,String emailId,String courseName){
        this.name = name;
        this.emailId=emailId;
        this.courseName=courseName;
    }
}
