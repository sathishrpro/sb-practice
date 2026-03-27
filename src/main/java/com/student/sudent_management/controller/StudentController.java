package com.student.sudent_management.controller;

import com.student.sudent_management.dto.CreateStudentRequestDTO;
import com.student.sudent_management.dto.StudentResponseDTO;
import com.student.sudent_management.dto.UpdateStudentRequestDTO;
import com.student.sudent_management.service.IStudentService;
import com.student.sudent_management.service.StudentServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("students")
public class StudentController {
    private final IStudentService studentService;

    public StudentController(IStudentService studentService)
    {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentResponseDTO> create(@RequestBody CreateStudentRequestDTO createStudentRequestDTO)
    {
        StudentResponseDTO dto = studentService.create(createStudentRequestDTO);
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> get()
    {
        List<StudentResponseDTO> dtoList = studentService.getAll();
        return ResponseEntity.ok(dtoList);
    }

    @PutMapping("/{studentId}")
    public ResponseEntity<StudentResponseDTO> update(@PathVariable Long studentId, @RequestBody UpdateStudentRequestDTO updateStudentRequestDTO)
    {
        StudentResponseDTO dto = studentService.update(updateStudentRequestDTO, studentId);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{studentId}")
    public ResponseEntity<String> delete(@PathVariable Long studentId)
    {
        boolean isDeleted = studentService.delete(studentId);
        if(isDeleted)  {
            return ResponseEntity.ok("Deleted successfully" );
        }
        return ResponseEntity.ok("Delete not successfully" );
    }

}
