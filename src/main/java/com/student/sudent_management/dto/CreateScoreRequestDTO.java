package com.student.sudent_management.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateScoreRequestDTO {
    @NotNull
    @Min(0)
    @Max(100)
    private Double eng;

    @NotNull
    @Min(0)
    @Max(100)
    private Double tam;

    @NotNull
    @Min(0)
    @Max(100)
    private Double mat;

    @NotNull
    @Min(0)
    @Max(100)
    private Double sci;

    @NotNull
    @Min(0)
    @Max(100)
    private Double soc;
}
