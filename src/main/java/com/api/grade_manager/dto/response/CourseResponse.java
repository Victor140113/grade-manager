package com.api.grade_manager.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@Getter
@Setter
public class CourseResponse {

    private Long id;
    private String name;
    private List<GradeResponse> gradeResponses;
    private Long semesterId;
    private BigDecimal avg;

}
