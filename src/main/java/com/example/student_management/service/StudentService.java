package com.example.student_management.service;

import com.example.student_management.dto.CreateStudentDTO;
import com.example.student_management.mapper.StudentMapper;
import com.example.student_management.model.Student;
import com.example.student_management.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository)  {
        this.studentRepository = studentRepository;
    }

    public Student add(CreateStudentDTO studentDTO)  {
        return this.studentRepository.save(StudentMapper.fromCreateStudentDTOToStudent(studentDTO));
    }

    public List<Student> get()
    {
        return this.studentRepository.findAll();
    }

}
