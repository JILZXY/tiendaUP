package org.example.models;

import java.time.LocalDateTime;

public class Baneo {
    private int id;
    private Usuario usuarioBaneado;
    private Administrador administrador;
    private String motivo;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private String estado;

    public Baneo() {}

    public Baneo(int id, Usuario usuarioBaneado, Administrador administrador, String motivo, LocalDateTime fechaInicio, LocalDateTime fechaFin, String estado) {
        this.id = id;
        this.usuarioBaneado = usuarioBaneado;
        this.administrador = administrador;
        this.motivo = motivo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
    }

    // Getters y Setters

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Usuario getUsuarioBaneado() { return usuarioBaneado; }
    public void setUsuarioBaneado(Usuario usuarioBaneado) { this.usuarioBaneado = usuarioBaneado; }

    public Administrador getAdministrador() { return administrador; }
    public void setAdministrador(Administrador administrador) { this.administrador = administrador; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public LocalDateTime getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDateTime fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDateTime getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDateTime fechaFin) { this.fechaFin = fechaFin; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
