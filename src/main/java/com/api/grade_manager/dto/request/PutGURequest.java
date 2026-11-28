package com.api.grade_manager.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class PutGURequest {

    private String description;
    private Double value;

}
