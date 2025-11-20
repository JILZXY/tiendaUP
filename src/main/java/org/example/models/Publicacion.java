package org.example.models;

import java.time.LocalDateTime;

public class Publicacion {
    private int id_publicacion;
    private String titulo_publicacion;
    private String descripcion_publicacion;
    private String foto_publicacion;
    private LocalDateTime fecha_publicacion;
    private LocalDateTime fecha_expiracion;
    private String estado_publicacion;
    private int calificacion;
    private int id_vendedor;
    private float precio_producto;
    private String categoria_producto;
    private int existencia_producto;

    public Publicacion() {
    }

    public Publicacion(int id_publicacion, String titulo_publicacion, String descripcion_publicacion, String foto_publicacion, LocalDateTime fecha_publicacion, LocalDateTime fecha_expiracion, String estado_publicacion, int calificacion, int id_vendedor, float precio_producto, String categoria_producto, int existencia_producto) {
        this.id_publicacion = id_publicacion;
        this.titulo_publicacion = titulo_publicacion;
        this.descripcion_publicacion = descripcion_publicacion;
        this.foto_publicacion = foto_publicacion;
        this.fecha_publicacion = fecha_publicacion;
        this.fecha_expiracion = fecha_expiracion;
        this.estado_publicacion = estado_publicacion;
        this.calificacion = calificacion;
        this.id_vendedor = id_vendedor;
        this.precio_producto = precio_producto;
        this.categoria_producto = categoria_producto;
        this.existencia_producto = existencia_producto;
    }

    public int getId_publicacion() {
        return id_publicacion;
    }

    public void setId_publicacion(int id_publicacion) {
        this.id_publicacion = id_publicacion;
    }

    public String getTitulo_publicacion() {
        return titulo_publicacion;
    }

    public void setTitulo_publicacion(String titulo_publicacion) {
        this.titulo_publicacion = titulo_publicacion;
    }

    public String getDescripcion_publicacion() {
        return descripcion_publicacion;
    }

    public void setDescripcion_publicacion(String descripcion_publicacion) {
        this.descripcion_publicacion = descripcion_publicacion;
    }

    public String getFoto_publicacion() {
        return foto_publicacion;
    }

    public void setFoto_publicacion(String foto_publicacion) {
        this.foto_publicacion = foto_publicacion;
    }

    public LocalDateTime getFecha_publicacion() {
        return fecha_publicacion;
    }

    public void setFecha_publicacion(LocalDateTime fecha_publicacion) {
        this.fecha_publicacion = fecha_publicacion;
    }

    public LocalDateTime getFecha_expiracion() {
        return fecha_expiracion;
    }

    public void setFecha_expiracion(LocalDateTime fecha_expiracion) {
        this.fecha_expiracion = fecha_expiracion;
    }

    public String getEstado_publicacion() {
        return estado_publicacion;
    }

    public void setEstado_publicacion(String estado_publicacion) {
        this.estado_publicacion = estado_publicacion;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(int calificacion) {
        this.calificacion = calificacion;
    }

    public int getId_vendedor() {
        return id_vendedor;
    }

    public void setId_vendedor(int id_vendedor) {
        this.id_vendedor = id_vendedor;
    }

    public float getPrecio_producto() {
        return precio_producto;
    }

    public void setPrecio_producto(float precio_producto) {
        this.precio_producto = precio_producto;
    }

    public String getCategoria_producto() {
        return categoria_producto;
    }

    public void setCategoria_producto(String categoria_producto) {
        this.categoria_producto = categoria_producto;
    }

    public int getExistencia_producto() {
        return existencia_producto;
    }

    public void setExistencia_producto(int existencia_producto) {
        this.existencia_producto = existencia_producto;
    }
}
