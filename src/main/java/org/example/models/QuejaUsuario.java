package org.example.models;

import java.time.LocalDateTime;

public class QuejaUsuario {
    private int id;
    private Usuario emisor;
    private Usuario receptor;
    private String descripcionQueja;
    private LocalDateTime fechaEmision;
    private String estadoQueja;
    private String motivoQueja;

    public QuejaUsuario() {}

    public QuejaUsuario(int id, Usuario emisor, Usuario receptor, String descripcionQueja, LocalDateTime fechaEmision, String estadoQueja, String motivoQueja) {
        this.id = id;
        this.emisor = emisor;
        this.receptor = receptor;
        this.descripcionQueja = descripcionQueja;
        this.fechaEmision = fechaEmision;
        this.estadoQueja = estadoQueja;
        this.motivoQueja = motivoQueja;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Usuario getEmisor() { return emisor; }
    public void setEmisor(Usuario emisor) { this.emisor = emisor; }

    public Usuario getReceptor() { return receptor; }
    public void setReceptor(Usuario receptor) { this.receptor = receptor; }

    public String getDescripcionQueja() { return descripcionQueja; }
    public void setDescripcionQueja(String descripcionQueja) { this.descripcionQueja = descripcionQueja; }

    public LocalDateTime getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDateTime fechaEmision) { this.fechaEmision = fechaEmision; }

    public String getEstadoQueja() { return estadoQueja; }
    public void setEstadoQueja(String estadoQueja) { this.estadoQueja = estadoQueja; }

    public String getMotivoQueja() { return motivoQueja; }
    public void setMotivoQueja(String motivoQueja) { this.motivoQueja = motivoQueja; }
}
