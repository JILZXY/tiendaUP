package org.example.models;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Vendedor extends Usuario{
    private List<Publicacion> publicacion = new ArrayList<>();
    private List<QuejaUsuario> quejasRecibidas = new ArrayList<>();
    private Membresia membresia;
    public Vendedor() {

    }

    public Vendedor(int id, String nombre, String correo, String contrasenia, String rol, Date fechaRegistro, List<Publicacion> publicacion, List<QuejaUsuario> quejasRecibidas, Membresia membresia) {
        super(id, nombre, correo, contrasenia, rol, fechaRegistro);
        this.publicacion = publicacion;
        this.quejasRecibidas = quejasRecibidas;
        this.membresia = membresia;
    }

    public List<Publicacion> getPublicacion() {
        return publicacion;
    }

    public void agregarPublicacion(Publicacion publicacion){
        this.publicacion.add(publicacion);
    }

    public List<QuejaUsuario> getQuejasRecibidas() {
        return quejasRecibidas;
    }

    public Membresia getMembresia() {
        return membresia;
    }

    public void setMembresia(Membresia membresia) {
        this.membresia = membresia;
    }
}
