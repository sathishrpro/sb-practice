package com.student.sudent_management.dto;

import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScoreResponseDTO {
    private Long scoreId;
    private Double eng;
    private Double tam;
    private Double mat;
    private Double sci;
    private Double soc;
    private Double total;
}
