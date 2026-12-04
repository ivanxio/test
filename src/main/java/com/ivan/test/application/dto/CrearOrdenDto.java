package com.ivan.test.application.dto;

public class CrearOrdenDto {
    
    private Long ordenId;

    private String codigo;

    private String nombre;

    private Double total;

    public CrearOrdenDto(Long ordenId, String codigo, String nombre, Double total) {
        this.ordenId = ordenId;
        this.codigo = codigo;
        this.nombre = nombre;
        this.total = total;
    }

    public Long getOrdenId() {
        return ordenId;
    }

    public void setOrdenId(Long ordenId) {
        this.ordenId = ordenId;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }
}
