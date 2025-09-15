package com.example.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "consulta")
public class Consulta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String diagnostico;
    private String presion;
    private double altura;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getPresion() {
        return presion;
    }

    public void setPresion(String presion) {
        this.presion = presion;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public String getEnfermedadbase() {
        return enfermedadbase;
    }

    public void setEnfermedadbase(String enfermedadbase) {
        this.enfermedadbase = enfermedadbase;
    }

    private double peso;
    private String notas;
    private String enfermedadbase;

    public Consulta() {}

    public Consulta(Long id, String diagnostico, String presion, double altura, double peso, String notas, String enfermedadbase) {
        this.id = id;
        this.diagnostico = diagnostico;
        this.presion = presion;
        this.altura = altura;
        this.peso = peso;
        this.notas = notas;
        this.enfermedadbase = enfermedadbase;
    }

    // Getters y setters

}

