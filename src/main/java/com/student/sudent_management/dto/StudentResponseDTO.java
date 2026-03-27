package com.student.sudent_management.dto;

import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponseDTO {
    private Long id;
    private String email;
    private String name;
    private String standard;
    private String section;
}
