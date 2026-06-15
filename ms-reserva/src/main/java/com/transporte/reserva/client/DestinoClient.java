package com.transporte.reserva.client;

import lombok.Data;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-destino")
public interface DestinoClient {

    @GetMapping("/api/destinos/{codDest}")
    DestinoDto buscarPorCodigo(@PathVariable String codDest);

    @Data
    class DestinoDto {
        private String codDest;
        private String nombre;
        private String descripcion;
    }
}
