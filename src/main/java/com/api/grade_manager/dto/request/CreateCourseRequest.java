package com.api.grade_manager.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class CreateCourseRequest {

    @NotBlank(message = "O nome da matéria não pode estar vazio!")
    private String name;

}
