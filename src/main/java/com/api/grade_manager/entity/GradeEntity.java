package com.api.grade_manager.entity;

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
@Table(name = "grade")
public class GradeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double value;
    private Integer position;

    @OneToMany(mappedBy = "grade", cascade = CascadeType.REMOVE)
    private List<GradeUpdateEntity> updates = new ArrayList<>();

    @ManyToOne
    private CourseEntity course;

    public GradeEntity(Double value, Integer position) {
            this.value = value;
            this.position = position;
    }

    public void addValue(GradeUpdateEntity update){

        if(this.value == null) this.value = 0.0;

        this.value += update.getValue();
    }

    public void subtractValue(GradeUpdateEntity update){
        this.value -= update.getValue();
    }

}
