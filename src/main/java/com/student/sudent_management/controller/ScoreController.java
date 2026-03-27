package com.student.sudent_management.controller;

import com.student.sudent_management.dto.CreateScoreRequestDTO;
import com.student.sudent_management.dto.ScoreResponseDTO;
import com.student.sudent_management.service.IScoreService;
import com.student.sudent_management.service.ScoreServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("students/{studentId}/scores")
public class ScoreController {
    private final IScoreService scoreService;

    public ScoreController(IScoreService scoreService)
    {
        this.scoreService = scoreService;
    }

    @PostMapping
    public ResponseEntity<ScoreResponseDTO> create(@PathVariable Long studentId, @Valid @RequestBody CreateScoreRequestDTO createScoreRequestDTO)
    {
        ScoreResponseDTO scoreResponseDTO = scoreService.create(createScoreRequestDTO, studentId );
        return ResponseEntity.ok(scoreResponseDTO);
    }

    @GetMapping
    public ResponseEntity<List<ScoreResponseDTO>> get(@PathVariable Long studentId)
    {
        List<ScoreResponseDTO> scoreResponseDTOList = scoreService.getAll(studentId);
        return ResponseEntity.ok(scoreResponseDTOList);
    }
}
