package com.example.student_management.mapper;

import com.example.student_management.dto.CreateStudentDTO;
import com.example.student_management.model.Student;

public class StudentMapper {

    public static Student fromCreateStudentDTOToStudent(CreateStudentDTO createStudentDTO)  {
        Student student = new Student();
        student.setName(createStudentDTO.name);
        student.setStandard(createStudentDTO.standard);
        student.setCity(createStudentDTO.city);
        student.setSection(createStudentDTO.section);
        return  student;
    }
}
