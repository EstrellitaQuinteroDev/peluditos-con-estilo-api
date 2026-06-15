package com.peluditos_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "materiales")
public class Material {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_material")
    private Integer idMaterial;

    @Column(name = "nombre_material", nullable = false, length = 50, unique = true)
    private String nombreMaterial;

    // Constructor vacío obligatorio para JPA
    public Material() {
    }

    // Constructor con parámetros
    public Material(String nombreMaterial) {
        this.nombreMaterial = nombreMaterial;
    }

    // Getters y Setters
    public Integer getIdMaterial() {
        return idMaterial;
    }

    public void setIdMaterial(Integer idMaterial) {
        this.idMaterial = idMaterial;
    }

    public String getNombreMaterial() {
        return nombreMaterial;
    }

    public void setNombreMaterial(String nombreMaterial) {
        this.nombreMaterial = nombreMaterial;
    }
}