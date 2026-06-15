package com.transporte.reserva.client;

import lombok.Data;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-cliente")
public interface ClienteClient {

    @GetMapping("/api/clientes/{codCli}")
    ClienteDto buscarPorCodigo(@PathVariable String codCli);

    @Data
    class ClienteDto {
        private String codCli;
        private String nombre;
        private String apellido;
        private String email;
    }
}
