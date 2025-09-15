package com.example.demo.servicessimpls;

import com.example.demo.dtos.ConsultaDTO;
import com.example.demo.entities.Consulta;
import com.example.demo.mappers.ConsultaMapper;
import com.example.demo.repositories.ConsultaRepository;
import com.example.demo.services.ConsultaService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ConsultaServiceImpl implements ConsultaService {

    private final ConsultaRepository consultaRepository;

    @Override
    public ConsultaDTO createConsulta(ConsultaDTO dto) {
        Consulta consulta = ConsultaMapper.mapToEntity(dto);
        Consulta saved = consultaRepository.save(consulta);
        return ConsultaMapper.mapToDTO(saved);
    }

    @Override
    public ConsultaDTO updateConsulta(Long id, ConsultaDTO dto) {
        Consulta consulta = consultaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consulta no encontrada con id " + id));
        consulta.setDiagnostico(dto.getDiagnostico());
        consulta.setPresion(dto.getPresion());
        consulta.setAltura(dto.getAltura());
        consulta.setPeso(dto.getPeso());
        consulta.setNotas(dto.getNotas());
        consulta.setEnfermedadbase(dto.getEnfermedadbase());
        Consulta updated = consultaRepository.save(consulta);
        return ConsultaMapper.mapToDTO(updated);
    }

    @Override
    public String deleteConsulta(Long id) {
        Consulta consulta = consultaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consulta no encontrada con id " + id));
        consultaRepository.delete(consulta);
        return "Consulta con id " + id + " eliminada correctamente";
    }

    @Override
    public List<ConsultaDTO> findAll() {
        return consultaRepository.findAll()
                .stream()
                .map(ConsultaMapper::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ConsultaDTO findById(Long id) {
        Consulta consulta = consultaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consulta no encontrada con id " + id));
        return ConsultaMapper.mapToDTO(consulta);
    }
}
