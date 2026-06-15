package com.transporte.reserva.controller;

import com.transporte.reserva.dto.ReservaRequestDto;
import com.transporte.reserva.dto.ReservaResponseDto;
import com.transporte.reserva.service.ReservaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")
@RequiredArgsConstructor
public class ReservaController {

    private final ReservaService service;

    @GetMapping
    public ResponseEntity<List<ReservaResponseDto>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{nroReser}")
    public ResponseEntity<ReservaResponseDto> buscarPorId(@PathVariable String nroReser) {
        return ResponseEntity.ok(service.buscarPorId(nroReser));
    }

    @PostMapping
    public ResponseEntity<ReservaResponseDto> guardar(@RequestBody ReservaRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(dto));
    }

    @PutMapping("/{nroReser}")
    public ResponseEntity<ReservaResponseDto> actualizar(
            @PathVariable String nroReser, @RequestBody ReservaRequestDto dto) {
        return ResponseEntity.ok(service.actualizar(nroReser, dto));
    }

    @DeleteMapping("/{nroReser}")
    public ResponseEntity<Void> eliminar(@PathVariable String nroReser) {
        service.eliminar(nroReser);
        return ResponseEntity.noContent().build();
    }
}
