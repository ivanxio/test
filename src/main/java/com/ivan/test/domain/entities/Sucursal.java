package com.ivan.test.domain.entities;

public class Sucursal {

    private Long sucursalId;

    private String nombre;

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

    @Override
    public String toString() {
        return "Sucursal{" +
                "sucursalId=" + sucursalId +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
