package com.example.demo.mappers;

import com.example.demo.dtos.ConsultaDTO;
import com.example.demo.entities.Consulta;

public class ConsultaMapper {

    public static ConsultaDTO mapToDTO(Consulta consulta) {
        return new ConsultaDTO(
                consulta.getId(),
                consulta.getDiagnostico(),
                consulta.getPresion(),
                consulta.getAltura(),
                consulta.getPeso(),
                consulta.getNotas(),
                consulta.getEnfermedadbase()
        );
    }

    public static Consulta mapToEntity(ConsultaDTO dto) {
        Consulta consulta = new Consulta();
        consulta.setDiagnostico(dto.getDiagnostico());
        consulta.setPresion(dto.getPresion());
        consulta.setAltura(dto.getAltura());
        consulta.setPeso(dto.getPeso());
        consulta.setNotas(dto.getNotas());
        consulta.setEnfermedadbase(dto.getEnfermedadbase());
        return consulta;
    }
}
