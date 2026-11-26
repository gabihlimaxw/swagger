package com.example.swagger.dtos;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShowResponse {

    private Long id;
    private String nome;
    private LocalDate data;
    private String local;
    private BigDecimal valorIngresso;
}
