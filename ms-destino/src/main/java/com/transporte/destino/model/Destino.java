package com.transporte.destino.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "destino")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Destino {

    @Id
    @Column(name = "cod_dest", length = 4)
    private String codDest;

    @Column(nullable = false)
    private String nombre;

    private String descripcion;
}
