package com.api.grade_manager.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
public class GradeResponse {

    private Long id;
    private Double value;
    private Integer bim;
    private List<GradeUpdateResponse> gradeUpdates;

}
