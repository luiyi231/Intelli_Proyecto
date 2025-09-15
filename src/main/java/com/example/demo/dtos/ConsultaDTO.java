package com.example.demo.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ConsultaDTO {
    private Long id;
    private String diagnostico;
    private String presion;
    private double altura;
    private double peso;
    private String notas;
    private String enfermedadbase;
}
