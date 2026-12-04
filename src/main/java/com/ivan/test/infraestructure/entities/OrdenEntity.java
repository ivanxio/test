package com.ivan.test.infraestructure.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "orden") 
public class OrdenEntity {
    @Id 
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long ordenId;

    private String nombre;

    private LocalDate fecha;

    private Double total;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sucursal_id")
    private SucursalEntity sucursal;

    @OneToMany(mappedBy = "orden", cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    private List<ProductoEntity> productos = new ArrayList<>();

    public OrdenEntity() {
        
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

    public SucursalEntity getSucursal() {
        return sucursal;
    }

    public void setSucursal(SucursalEntity sucursal) {
        this.sucursal = sucursal;
    }

    public List<ProductoEntity> getProductos() {
        return productos;
    }

    public void agregarProducto(ProductoEntity producto) {
        productos.add(producto);
        producto.setOrden(this);
    }
}
