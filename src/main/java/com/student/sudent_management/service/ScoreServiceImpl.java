package com.student.sudent_management.service;

import com.student.sudent_management.dto.CreateScoreRequestDTO;
import com.student.sudent_management.dto.ScoreResponseDTO;
import com.student.sudent_management.mapper.ScoreMapper;
import com.student.sudent_management.model.Score;
import com.student.sudent_management.model.Student;
import com.student.sudent_management.repository.ScoreRepository;
import com.student.sudent_management.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScoreServiceImpl implements IScoreService {
    private final ScoreRepository scoreRepository;
    private  final StudentRepository studentRepository;

    public ScoreServiceImpl(ScoreRepository scoreRepository, StudentRepository studentRepository)  {
        this.scoreRepository = scoreRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public ScoreResponseDTO create(CreateScoreRequestDTO createScoreRequestDTO, Long studentId)
    {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found"));

        Score score = ScoreMapper.toEntity(createScoreRequestDTO);
        score.setStudent(student);
        student.setScore(score);
        scoreRepository.save(score);
        return ScoreMapper.toDTO(score);
    }

    @Override
    public List<ScoreResponseDTO> getAll(Long studentId)
    {
        List<Score> scoreList = scoreRepository.findAllByStudentId(studentId);

        List<ScoreResponseDTO> scoreResponseDTOList = scoreList.stream().map(ScoreMapper::toDTO).toList();
        return scoreResponseDTOList;
    }

}
