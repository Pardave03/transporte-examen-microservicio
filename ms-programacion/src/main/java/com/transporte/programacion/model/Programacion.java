package com.transporte.programacion.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "programacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Programacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prog")
    private Integer idProg;

    @Column(nullable = false)
    private String descripcion;

    private String origen;
    private String destino;
}
