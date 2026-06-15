package com.transporte.destino.controller;

import com.transporte.destino.model.Destino;
import com.transporte.destino.repository.DestinoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/destinos")
@RequiredArgsConstructor
public class DestinoController {

    private final DestinoRepository repository;

    @GetMapping
    public ResponseEntity<List<Destino>> listar() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{codDest}")
    public ResponseEntity<Destino> buscarPorId(@PathVariable String codDest) {
        return repository.findById(codDest)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Destino> guardar(@RequestBody Destino destino) {
        return ResponseEntity.ok(repository.save(destino));
    }
}
