package com.student.sudent_management.mapper;

import com.student.sudent_management.dto.CreateStudentRequestDTO;
import com.student.sudent_management.dto.StudentResponseDTO;
import com.student.sudent_management.dto.UpdateStudentRequestDTO;
import com.student.sudent_management.model.Student;

public class StudentMapper {

    private static boolean isValidFiled(String value)  {
        return value != null && !value.isBlank() && !"undefined".equalsIgnoreCase(value);
    }

    public static Student toEntity(CreateStudentRequestDTO dto)  {
        if(dto == null) return null;

        Student student = new Student();
        student.setEmail(dto.getEmail());
        student.setName(dto.getName());
        student.setSection(dto.getSection());
        student.setStandard(dto.getStandard());
        return student;
    }

    public static void updateEntity(Student student, UpdateStudentRequestDTO dto)  {
        if(student == null || dto == null) return;
        if(isValidFiled(dto.getEmail()))  student.setEmail(dto.getEmail());
        if(isValidFiled(dto.getName())) student.setName(dto.getName());
        if(isValidFiled(dto.getStandard())) student.setStandard(dto.getStandard());
        if(isValidFiled(dto.getSection())) student.setSection(dto.getSection());
    }

    public static StudentResponseDTO toDTO(Student student)  {
        if(student == null) return null;

        return StudentResponseDTO.builder()
                .id(student.getId())
                .email(student.getEmail())
                .name(student.getName())
                .standard(student.getStandard())
                .section(student.getSection())
                .build();
    }
}
