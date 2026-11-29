package com.api.grade_manager.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreateGURequest {

    @Size(max = 64, message = "O tamanho da descrição não pode ultrapassar 64 caracteres!")
    private String description;

    @NotNull(message = "A nota não pode estar vazia!")
    @PositiveOrZero(message = "O valor da nota deve ser maior ou igual a 0!")
    private Double value;

}
