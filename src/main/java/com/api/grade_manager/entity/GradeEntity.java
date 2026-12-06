package com.api.grade_manager.entity;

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
@Table(name = "grade")
public class GradeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal value;
    private Integer position;

    @OneToMany(mappedBy = "grade", cascade = CascadeType.REMOVE)
    private List<GradeUpdateEntity> updates = new ArrayList<>();

    @ManyToOne
    private CourseEntity course;

    public GradeEntity(BigDecimal value, Integer position) {
            this.value = value;
            this.position = position;
    }

    public void addValue(GradeUpdateEntity update){

        if(this.value == null) this.value = BigDecimal.ZERO;

        this.value = this.value.add(update.getValue());
    }

    public void subtractValue(GradeUpdateEntity update){
        this.value = this.value.subtract(update.getValue());
    }

}
