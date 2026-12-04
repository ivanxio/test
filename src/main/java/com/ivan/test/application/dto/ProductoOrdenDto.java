package com.ivan.test.application.dto;

public class ProductoOrdenDto {

    private String codigo;

    private String descripcion;

    private Double precio;

    public ProductoOrdenDto(String codigo, String descripcion, Double precio) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Double getPrecio() {
        return precio;
    }
}
