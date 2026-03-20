package com.example.student_management.controller;

import com.example.student_management.dto.CreateStudentDTO;
import com.example.student_management.model.Student;
import com.example.student_management.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService)  {
        this.studentService = studentService;
    }

    @PostMapping
    public Student create(@RequestBody  CreateStudentDTO createStudentDTO)
    {
        Student student = this.studentService.add(createStudentDTO);
        return student;
    }


    @GetMapping
    public List<Student> get()
    {
        return this.studentService.get();
    }

}
