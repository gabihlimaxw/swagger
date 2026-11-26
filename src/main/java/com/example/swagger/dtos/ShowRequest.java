package com.example.swagger.dtos;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShowRequest {

    @NotBlank(message = "O nome do show é obrigatório")
    private String nome;

    @NotNull(message = "A data do show é obrigatória")
    @FutureOrPresent(message = "A data não pode estar no passado")
    private LocalDate data;

    @NotBlank(message = "O local do show é obrigatório")
    private String local;

    @NotNull(message = "O valor do ingresso é obrigatório")
    @DecimalMin(value = "0.01", message = "O ingresso deve custar mais que zero")
    private BigDecimal valorIngresso;
}
