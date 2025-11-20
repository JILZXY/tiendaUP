package org.example.models;

import java.time.LocalDateTime;

public class Venta {
    private int id;
    private Publicacion publicacion;
    private int cantidadVendida;
    private LocalDateTime fechaVenta;
    private float precioTotal;

    public Venta(){

    }
    public Venta(int id, Publicacion publicacion){
        this.id = id;
        this.publicacion = publicacion;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public Publicacion getPublicacion() {
        return publicacion;
    }
    public void setPublicacion(Publicacion publicacion) {
        this.publicacion = publicacion;
    }
}
