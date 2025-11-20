package org.example.models;

import java.time.LocalDateTime;

public class QuejaVenta {
    private int id;
    private Venta venta;
    private Usuario emisor;
    private String descripcionQueja;
    private LocalDateTime fechaEmision;
    private String estadoQueja;
    private String tipoProblema;

    public QuejaVenta() {}

    public QuejaVenta(int id, Venta venta, Usuario emisor, String descripcionQueja, LocalDateTime fechaEmision, String estadoQueja, String tipoProblema) {
        this.id = id;
        this.venta = venta;
        this.emisor = emisor;
        this.descripcionQueja = descripcionQueja;
        this.fechaEmision = fechaEmision;
        this.estadoQueja = estadoQueja;
        this.tipoProblema = tipoProblema;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Venta getVenta() { return venta; }
    public void setVenta(Venta venta) { this.venta = venta; }

    public Usuario getEmisor() { return emisor; }
    public void setEmisor(Usuario emisor) { this.emisor = emisor; }

    public String getDescripcionQueja() { return descripcionQueja; }
    public void setDescripcionQueja(String descripcionQueja) { this.descripcionQueja = descripcionQueja; }

    public LocalDateTime getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDateTime fechaEmision) { this.fechaEmision = fechaEmision; }

    public String getEstadoQueja() { return estadoQueja; }
    public void setEstadoQueja(String estadoQueja) { this.estadoQueja = estadoQueja; }

    public String getTipoProblema() { return tipoProblema; }
    public void setTipoProblema(String tipoProblema) { this.tipoProblema = tipoProblema; }
}
