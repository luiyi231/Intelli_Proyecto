package com.example.demo.controllers;

import com.example.demo.dtos.ConsultaDTO;
import com.example.demo.services.ConsultaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/consultas")
public class ConsultaController {

    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<ConsultaDTO> create(@RequestBody ConsultaDTO dto) {
        return new ResponseEntity<>(consultaService.createConsulta(dto), HttpStatus.CREATED);
    }

    // READ All
    @GetMapping
    public ResponseEntity<List<ConsultaDTO>> getAll() {
        return ResponseEntity.ok(consultaService.findAll());
    }

    // READ One
    @GetMapping("/{id}")
    public ResponseEntity<ConsultaDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(consultaService.findById(id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ConsultaDTO> update(@PathVariable Long id, @RequestBody ConsultaDTO dto) {
        return ResponseEntity.ok(consultaService.updateConsulta(id, dto));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return ResponseEntity.ok(consultaService.deleteConsulta(id));
    }
}
