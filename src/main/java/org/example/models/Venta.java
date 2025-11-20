package org.example.models;

import java.time.LocalDateTime;

public class Venta {
    private int id;
    private Publicacion publicacion;
    private int cantidadVendida;
    private LocalDateTime fechaVenta;
    private float precioTotal;
    private Comprador comprador;
    public Venta(){

    }
    public Venta(int id, Publicacion publicacion, Comprador comprador, int cantidadVendida, LocalDateTime fechaVenta, float precioTotal) {
        this.comprador = comprador;
        this.id = id;
        this.publicacion = publicacion;
        this.cantidadVendida = cantidadVendida;
        this.fechaVenta = fechaVenta;
        this.precioTotal = precioTotal;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public Comprador getComprador() {
        return comprador;
    }
    public void setComprador(Comprador comprador) {
        this.comprador = comprador;
    }
    public Publicacion getPublicacion() {
        return publicacion;
    }
    public void setPublicacion(Publicacion publicacion) {
        this.publicacion = publicacion;
    }

    public int getCantidadVendida() {
        return cantidadVendida;
    }

    public void setCantidadVendida(int cantidadVendida) {
        this.cantidadVendida = cantidadVendida;
    }

    public LocalDateTime getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(LocalDateTime fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public float getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(float precioTotal) {
        this.precioTotal = precioTotal;
    }


}
