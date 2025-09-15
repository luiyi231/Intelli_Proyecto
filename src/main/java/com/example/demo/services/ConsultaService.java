package com.example.demo.services;

import com.example.demo.dtos.ConsultaDTO;
import java.util.List;

public interface ConsultaService {
    ConsultaDTO createConsulta(ConsultaDTO dto);
    ConsultaDTO updateConsulta(Long id, ConsultaDTO dto);
    String deleteConsulta(Long id);
    List<ConsultaDTO> findAll();
    ConsultaDTO findById(Long id);
}
