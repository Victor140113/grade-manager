package com.api.grade_manager.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
@Setter
public class GradeUpdateResponse {

    private Long id;
    private String description;
    private BigDecimal value;
    private Long gradeId;

}
