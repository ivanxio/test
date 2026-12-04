package com.ivan.test.domain.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Orden {

    private Long ordenId;

    private String nombre;

    private LocalDate fecha;

    private Double total;

    private Sucursal sucursal;

    private List<Producto> productos = new ArrayList<>();

    public Orden() {
    }

    public Orden(String nombre, Double total) {
        this.nombre = nombre;
        this.total = total;
    }

    public Long getOrdenId() {
        return ordenId;
    }

    public void setOrdenId(Long ordenId) {
        this.ordenId = ordenId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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

    public Sucursal getSucursal() {
        return sucursal;
    }

    public void setSucursal(Sucursal sucursal) {
        this.sucursal = sucursal;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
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
