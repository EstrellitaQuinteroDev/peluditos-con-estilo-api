package com.peluditos_api.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "bandanas")
public class Bandana {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_bandana")
    private Integer idBandana;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(name = "id_estilo")
    private Integer idEstilo;

    @Column(name = "id_material")
    private Integer idMaterial;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precio;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "stock")
    private Integer stock;

    @Column(name = "imagen", length = 255)
    private String imagenUrl;

    @Column(name = "stockXS")
    private Integer stockXS;

    @Column(name = "stockS")
    private Integer stockS;

    @Column(name = "stockM")
    private Integer stockM;

    @Column(name = "stockL")
    private Integer stockL;

    @Column(name = "stockXL")
    private Integer stockXL;

    // Constructor vacío obligatorio
    public Bandana() {
    }

    // Constructor con parámetros
    public Bandana(String nombre, Integer idEstilo, Integer idMaterial, BigDecimal precio, String descripcion,
                   Integer stock, String imagenUrl, Integer stockXS, Integer stockS, Integer stockM, 
                   Integer stockL, Integer stockXL) {
        this.nombre = nombre;
        this.idEstilo = idEstilo;
        this.idMaterial = idMaterial;
        this.precio = precio;
        this.descripcion = descripcion;
        this.stock = stock;
        this.imagenUrl = imagenUrl;
        this.stockXS = stockXS;
        this.stockS = stockS;
        this.stockM = stockM;
        this.stockL = stockL;
        this.stockXL = stockXL;
    }

    // Getters y Setters
    public Integer getIdBandana() {
        return idBandana;
    }

    public void setIdBandana(Integer idBandana) {
        this.idBandana = idBandana;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getIdEstilo() {
        return idEstilo;
    }

    public void setIdEstilo(Integer idEstilo) {
        this.idEstilo = idEstilo;
    }

    public Integer getIdMaterial() {
        return idMaterial;
    }

    public void setIdMaterial(Integer idMaterial) {
        this.idMaterial = idMaterial;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public Integer getStockXS() {
        return stockXS;
    }

    public void setStockXS(Integer stockXS) {
        this.stockXS = stockXS;
    }

    public Integer getStockS() {
        return stockS;
    }

    public void setStockS(Integer stockS) {
        this.stockS = stockS;
    }

    public Integer getStockM() {
        return stockM;
    }

    public void setStockM(Integer stockM) {
        this.stockM = stockM;
    }

    public Integer getStockL() {
        return stockL;
    }

    public void setStockL(Integer stockL) {
        this.stockL = stockL;
    }

    public Integer getStockXL() {
        return stockXL;
    }

    public void setStockXL(Integer stockXL) {
        this.stockXL = stockXL;
    }
}
