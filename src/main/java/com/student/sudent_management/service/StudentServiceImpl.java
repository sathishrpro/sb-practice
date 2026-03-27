package com.student.sudent_management.service;

import com.student.sudent_management.dto.CreateStudentRequestDTO;
import com.student.sudent_management.dto.StudentResponseDTO;
import com.student.sudent_management.dto.UpdateStudentRequestDTO;
import com.student.sudent_management.mapper.StudentMapper;
import com.student.sudent_management.model.Student;
import com.student.sudent_management.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements IStudentService{
    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }

    public StudentResponseDTO create(CreateStudentRequestDTO studentDTO) {
        Student student = studentRepository.save(StudentMapper.toEntity(studentDTO));
        return StudentMapper.toDTO(student);
    }

    public StudentResponseDTO getById(Long studentId) {
//        Optional<Student> student = studentRepository.findById(studentId);
//        return StudentMapper.toDTO(student);

        return null;
    }

    public List<StudentResponseDTO> getAll() {
        List<Student> students = studentRepository.findAll();
        return  students.stream().map(StudentMapper::toDTO).toList();

    }

    public StudentResponseDTO update(UpdateStudentRequestDTO studentDTO, Long studentId) {
        Optional<Student> optionalStudent = studentRepository.findById(studentId);
        if(optionalStudent.isEmpty()) return  null;

        Student student = optionalStudent.get();

        if(studentDTO.getName() != null)  {
            student.setName(studentDTO.getName());
        }

        if(studentDTO.getSection() != null)  {
            student.setSection(studentDTO.getSection());
        }

        if(studentDTO.getEmail() != null)  {
            student.setEmail(studentDTO.getEmail());
        }

        if(studentDTO.getStandard() != null)  {
            student.setStandard(studentDTO.getStandard());
        }

        Student updatedStudent = studentRepository.save(student);

        return StudentMapper.toDTO(updatedStudent);
    }

    public boolean delete(Long studentId) {
        studentRepository.deleteById(studentId);
        return true;
    }
}
