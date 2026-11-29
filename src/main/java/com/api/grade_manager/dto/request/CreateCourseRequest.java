package com.api.grade_manager.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class CreateCourseRequest {

    @NotBlank(message = "O nome da matéria não pode estar vazio!")
    @Size(max = 64, message = "O nome não pode ultrapassar 64 caracteres!")
    private String name;

}
