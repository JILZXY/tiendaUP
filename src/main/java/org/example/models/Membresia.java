package org.example.models;

import java.time.LocalDateTime;

public class Membresia {
    private int id;
    private String nombre;
    private String descripcion;
    private float costoMensual;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaExpiracion;
    private String estado;

    public Membresia() {}

    public Membresia(int id, String nombre, String descripcion, float costoMensual, LocalDateTime fechaInicio, LocalDateTime fechaExpiracion, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.costoMensual = costoMensual;
        this.fechaInicio = fechaInicio;
        this.fechaExpiracion = fechaExpiracion;
        this.estado = estado;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public float getCostoMensual() { return costoMensual; }
    public void setCostoMensual(float costoMensual) { this.costoMensual = costoMensual; }

    public LocalDateTime getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDateTime fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDateTime getFechaExpiracion() { return fechaExpiracion; }
    public void setFechaExpiracion(LocalDateTime fechaExpiracion) { this.fechaExpiracion = fechaExpiracion; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
