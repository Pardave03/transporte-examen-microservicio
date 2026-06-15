package com.transporte.reserva.service;

import com.transporte.reserva.client.ClienteClient;
import com.transporte.reserva.client.DestinoClient;
import com.transporte.reserva.client.ProgramacionClient;
import com.transporte.reserva.dto.ReservaRequestDto;
import com.transporte.reserva.dto.ReservaResponseDto;
import com.transporte.reserva.model.Reserva;
import com.transporte.reserva.repository.ReservaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReservaService {

    private final ReservaRepository repository;
    private final ClienteClient clienteClient;
    private final ProgramacionClient programacionClient;
    private final DestinoClient destinoClient;

    public List<ReservaResponseDto> listar() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public ReservaResponseDto buscarPorId(String nroReser) {
        Reserva reserva = repository.findById(nroReser)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada: " + nroReser));
        return toResponse(reserva);
    }

    public ReservaResponseDto guardar(ReservaRequestDto dto) {
        if (repository.existsById(dto.getNroReser())) {
            throw new RuntimeException("Ya existe una reserva con el número: " + dto.getNroReser());
        }
        Reserva reserva = toEntity(dto);
        return toResponse(repository.save(reserva));
    }

    public ReservaResponseDto actualizar(String nroReser, ReservaRequestDto dto) {
        repository.findById(nroReser)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada: " + nroReser));
        Reserva reserva = toEntity(dto);
        reserva.setNroReser(nroReser);
        return toResponse(repository.save(reserva));
    }

    public void eliminar(String nroReser) {
        repository.deleteById(nroReser);
    }

    private ReservaResponseDto toResponse(Reserva r) {
        ReservaResponseDto dto = new ReservaResponseDto();
        dto.setNroReser(r.getNroReser());
        dto.setFechaReser(r.getFechaReser());
        dto.setHoraReser(r.getHoraReser());
        dto.setCodCli(r.getCodCli());
        dto.setIdProg(r.getIdProg());
        dto.setCodDest(r.getCodDest());

        try {
            ClienteClient.ClienteDto cliente = clienteClient.buscarPorCodigo(r.getCodCli());
            dto.setNombreCliente(cliente.getNombre() + " " + cliente.getApellido());
        } catch (Exception e) {
            dto.setNombreCliente("Cliente no disponible");
        }

        try {
            ProgramacionClient.ProgramacionDto prog = programacionClient.buscarPorId(r.getIdProg());
            dto.setDescripcionProgramacion(prog.getDescripcion());
        } catch (Exception e) {
            dto.setDescripcionProgramacion("Programación no disponible");
        }

        try {
            DestinoClient.DestinoDto destino = destinoClient.buscarPorCodigo(r.getCodDest());
            dto.setNombreDestino(destino.getNombre());
        } catch (Exception e) {
            dto.setNombreDestino("Destino no disponible");
        }

        return dto;
    }

    private Reserva toEntity(ReservaRequestDto dto) {
        Reserva r = new Reserva();
        r.setNroReser(dto.getNroReser());
        r.setFechaReser(dto.getFechaReser());
        r.setHoraReser(dto.getHoraReser());
        r.setCodCli(dto.getCodCli());
        r.setIdProg(dto.getIdProg());
        r.setCodDest(dto.getCodDest());
        return r;
    }
}
