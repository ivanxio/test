package com.ivan.test.infraestructure.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "sucursal") 
public class SucursalEntity {


    @Id 
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long sucursalId;

    private String nombre;

    @OneToMany(mappedBy = "sucursal")
    private List<OrdenEntity> ordenes = new ArrayList<>();

    public SucursalEntity(){
        
    }

    public Long getSucursalId() {
        return sucursalId;
    }

    public void setSucursalId(Long sucursalId) {
        this.sucursalId = sucursalId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<OrdenEntity> getOrdenes() {
        return ordenes;
    }
}
