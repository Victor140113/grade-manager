package com.api.grade_manager.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@Getter
@Setter
public class GradeResponse {

    private Long id;
    private BigDecimal value;
    private Integer position;
    private List<GradeUpdateResponse> gradeUpdates;

}
