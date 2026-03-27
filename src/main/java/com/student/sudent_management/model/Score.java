package com.student.sudent_management.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="student_scores")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Score {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long scoreId;

    @NotNull
    private double eng;

    @NotNull
    private double tam;

    @NotNull
    private double mat;

    @NotNull
    private double sci;

    @NotNull
    private double soc;

    private double total;

    @PrePersist
    @PreUpdate
    public void calculateTotal()  {
        this.total = eng + tam + mat + sci + soc;
    }

    @OneToOne
    @JoinColumn(name="student_id", unique = true)
    private Student student;
}
