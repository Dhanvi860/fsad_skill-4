package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.example.model.Student;

@Configuration
public class AppConfig {

    @Bean
    public Student student() {

        Student student = new Student(102, "Dhanvi", "Java", 3);

        student.setCourse("Spring Boot");
        student.setYear(2);

        return student;
    }
}