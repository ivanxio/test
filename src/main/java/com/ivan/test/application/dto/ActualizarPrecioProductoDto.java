package com.ivan.test.application.dto;

public class ActualizarPrecioProductoDto {

    private String codigo;

    private Double precio;

    public ActualizarPrecioProductoDto(String codigo, Double precio) {
        this.codigo = codigo;
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }
    
    public Double getPrecio() {
        return precio;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

}
