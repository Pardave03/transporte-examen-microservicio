package com.transporte.reserva.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservaResponseDto {
    private String nroReser;
    private LocalDate fechaReser;
    private LocalTime horaReser;
    private String codCli;
    private String nombreCliente;
    private Integer idProg;
    private String descripcionProgramacion;
    private String codDest;
    private String nombreDestino;
}
