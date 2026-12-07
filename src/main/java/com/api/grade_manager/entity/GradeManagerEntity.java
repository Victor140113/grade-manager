package com.api.grade_manager.entity;

import com.api.grade_manager.enums.PeriodType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "grade_manager")
public class GradeManagerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private PeriodType periodType = PeriodType.BIMESTER;

    private BigDecimal passingAverage;

    private BigDecimal objectiveAverage;

    private Integer minGradeScale;

    private Integer maxGradeScale;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @OneToMany(mappedBy = "gm", cascade = CascadeType.REMOVE)
    private List<PeriodEntity> periods = new ArrayList<>();

}