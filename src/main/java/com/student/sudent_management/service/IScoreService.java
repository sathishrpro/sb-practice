package com.student.sudent_management.service;

import com.student.sudent_management.dto.CreateScoreRequestDTO;
import com.student.sudent_management.dto.ScoreResponseDTO;

import java.util.List;

public interface IScoreService {
    ScoreResponseDTO create(CreateScoreRequestDTO createScoreRequestDTO, Long studentId);
    List<ScoreResponseDTO> getAll(Long studentId);
}
