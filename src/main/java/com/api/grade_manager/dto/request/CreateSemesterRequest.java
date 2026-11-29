package com.api.grade_manager.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreateSemesterRequest {

    @NotBlank(message = "O nome do semestre não pode estar vazio!")
    @Size(max = 24, message = "O nome não pode ultrapassar 24 caracteres!")
    private String name;

}