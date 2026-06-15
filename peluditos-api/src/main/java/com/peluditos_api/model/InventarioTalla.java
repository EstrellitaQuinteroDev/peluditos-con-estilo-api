package com.peluditos_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "inventario_tallas")
public class InventarioTalla {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_inventario")
    private Integer idInventario;

    @Column(name = "id_bandana")
    private Integer idBandana;

    @Column(name = "talla", nullable = false, length = 5)
    private String talla;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad = 0;

    // Constructor vacío obligatorio para JPA
    public InventarioTalla() {
    }

    // Constructor con parámetros
    public InventarioTalla(Integer idBandana, String talla, Integer cantidad) {
        this.idBandana = idBandana;
        this.talla = talla;
        this.cantidad = cantidad;
    }

    // Getters y Setters
    public Integer getIdInventario() {
        return idInventario;
    }

    public void setIdInventario(Integer idInventario) {
        this.idInventario = idInventario;
    }

    public Integer getIdBandana() {
        return idBandana;
    }

    public void setIdBandana(Integer idBandana) {
        this.idBandana = idBandana;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
}