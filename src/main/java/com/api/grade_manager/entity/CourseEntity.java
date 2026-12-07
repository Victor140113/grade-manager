package com.api.grade_manager.entity;

import com.api.grade_manager.enums.CourseSituation;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "course")
public class CourseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "course", cascade = CascadeType.REMOVE)
    private List<GradeEntity> grades = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private CourseSituation situation;

    @ManyToOne
    private PeriodEntity period;

}
