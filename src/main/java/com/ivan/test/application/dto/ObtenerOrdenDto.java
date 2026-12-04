package com.ivan.test.application.dto;

import java.time.LocalDate;
import java.util.List;

public class ObtenerOrdenDto {

      private Long ordenId;

    private LocalDate fecha;

    private Double total;

    private String nombre;

    private String sucursal;

    private List<ProductoOrdenDto> productos;

    public ObtenerOrdenDto(Long ordenId, String nombre, LocalDate fecha, String sucursal, Double total,
            List<ProductoOrdenDto> productos) {
        this.ordenId = ordenId;
        this.nombre = nombre;
        this.sucursal = sucursal;
        this.productos = productos;
        this.fecha = fecha;
        this.total = total;
    }

    public Long getOrdenId() {
        return ordenId;
    }

    public void setOrdenId(Long ordenId) {
        this.ordenId = ordenId;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSucursal() {
        return sucursal;
    }

    public void setSucursal(String sucursal) {
        this.sucursal = sucursal;
    }

    public List<ProductoOrdenDto> getProductos() {
        return productos;
    }

    public void setProductos(List<ProductoOrdenDto> productos) {
        this.productos = productos;
    }

    @Override
    public String toString() {
        return "Orden{" +
                "ordenId=" + ordenId +
                ", fecha=" + fecha +
                ", total=" + total +
                '}';
    }
    
}
