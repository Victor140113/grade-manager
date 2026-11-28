package com.api.grade_manager.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class GradeUpdateResponse {

    private Long id;
    private String description;
    private Double value;
    private Long gradeId;

}
