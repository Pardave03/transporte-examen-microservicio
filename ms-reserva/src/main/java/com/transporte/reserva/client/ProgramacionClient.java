package com.transporte.reserva.client;

import lombok.Data;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-programacion")
public interface ProgramacionClient {

    @GetMapping("/api/programaciones/{idProg}")
    ProgramacionDto buscarPorId(@PathVariable Integer idProg);

    @Data
    class ProgramacionDto {
        private Integer idProg;
        private String descripcion;
        private String origen;
    }
}
