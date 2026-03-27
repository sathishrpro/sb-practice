package com.student.sudent_management.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateStudentRequestDTO {
    private String email;
    private String name;
    private String standard;
    private String section;
}
