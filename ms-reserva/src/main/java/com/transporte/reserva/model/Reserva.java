package com.transporte.reserva.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "reserva")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reserva {

    @Id
    @Column(name = "nro_reser", length = 8)
    private String nroReser;

    @Column(name = "fecha_reser")
    private LocalDate fechaReser;

    @Column(name = "hora_reser")
    private LocalTime horaReser;

    @Column(name = "cod_cli", length = 5)
    private String codCli;

    @Column(name = "id_prog")
    private Integer idProg;

    @Column(name = "cod_dest", length = 4)
    private String codDest;
}
