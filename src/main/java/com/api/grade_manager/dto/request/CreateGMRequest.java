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
public class CreateGMRequest {

    @NotBlank(message = "O nome do gerenciador não pode estar vazio!")
    @Size(max = 24, message = "O nome do gerenciador não pode ultrapassar 24 caracteres!")
    private String name;

}
