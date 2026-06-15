package com.transporte.programacion.controller;

import com.transporte.programacion.model.Programacion;
import com.transporte.programacion.repository.ProgramacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/programaciones")
@RequiredArgsConstructor
public class ProgramacionController {

    private final ProgramacionRepository repository;

    @GetMapping
    public ResponseEntity<List<Programacion>> listar() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{idProg}")
    public ResponseEntity<Programacion> buscarPorId(@PathVariable Integer idProg) {
        return repository.findById(idProg)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Programacion> guardar(@RequestBody Programacion programacion) {
        return ResponseEntity.ok(repository.save(programacion));
    }
}
