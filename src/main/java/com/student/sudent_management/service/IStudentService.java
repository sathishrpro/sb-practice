package com.student.sudent_management.service;

import com.student.sudent_management.dto.CreateStudentRequestDTO;
import com.student.sudent_management.dto.StudentResponseDTO;
import com.student.sudent_management.dto.UpdateStudentRequestDTO;
import com.student.sudent_management.model.Student;

import java.util.List;

public interface IStudentService {
    StudentResponseDTO create(CreateStudentRequestDTO studentDTO);
    StudentResponseDTO getById(Long studentId);
    List<StudentResponseDTO> getAll();
    StudentResponseDTO update(UpdateStudentRequestDTO studentDTO, Long studentId);
    boolean delete(Long studentId);
}
