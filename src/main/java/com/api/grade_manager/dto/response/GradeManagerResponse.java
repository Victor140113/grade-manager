package com.api.grade_manager.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class GradeManagerResponse {

    private String name;
    private Long id;
    private Integer semesterQuantity;

}
