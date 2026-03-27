package com.student.sudent_management.mapper;

import com.student.sudent_management.dto.CreateScoreRequestDTO;
import com.student.sudent_management.dto.ScoreResponseDTO;
import com.student.sudent_management.model.Score;

public class ScoreMapper {
    public static ScoreResponseDTO toDTO(Score score)  {
        if(score == null) return null;

        return ScoreResponseDTO.builder()
                .scoreId(score.getScoreId())
                .eng(score.getEng())
                .tam(score.getTam())
                .mat(score.getMat())
                .sci(score.getSci())
                .soc(score.getSoc())
                .total(score.getTotal())
                .build();
    }

    public static Score toEntity(CreateScoreRequestDTO createScoreRequestDTO)
    {
        Score score = new Score();
        score.setEng(createScoreRequestDTO.getEng());
        score.setTam(createScoreRequestDTO.getTam());
        score.setMat(createScoreRequestDTO.getMat());
        score.setSci(createScoreRequestDTO.getSci());
        score.setSoc(createScoreRequestDTO.getSoc());
        score.setTotal(score.getTotal());

        return score;
    }
}
