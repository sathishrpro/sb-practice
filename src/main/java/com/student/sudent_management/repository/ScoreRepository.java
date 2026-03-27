package com.student.sudent_management.repository;

import com.student.sudent_management.model.Score;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScoreRepository extends JpaRepository<Score, Long> {
    public List<Score> findAllByStudentId(Long studentId);
}
