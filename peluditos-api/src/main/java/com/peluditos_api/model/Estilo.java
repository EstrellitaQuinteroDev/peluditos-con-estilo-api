package com.peluditos_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "estilos")
public class Estilo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estilo")
    private Integer idEstilo;

    @Column(name = "nombre_estilo", nullable = false, length = 50, unique = true)
    private String nombreEstilo;

    // Constructor vacío obligatorio para JPA
    public Estilo() {
    }

    // Constructor con parámetros
    public Estilo(String nombreEstilo) {
        this.nombreEstilo = nombreEstilo;
    }

    // Getters y Setters
    public Integer getIdEstilo() {
        return idEstilo;
    }

    public void setIdEstilo(Integer idEstilo) {
        this.idEstilo = idEstilo;
    }

    public String getNombreEstilo() {
        return nombreEstilo;
    }

    public void setNombreEstilo(String nombreEstilo) {
        this.nombreEstilo = nombreEstilo;
    }
}