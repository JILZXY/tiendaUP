package org.example.models;

import java.util.List;

public class Vendedor extends Usuario{
    private List<Publicacion> publicacion;

    public List<Publicacion> getPublicacion() {
        return publicacion;
    }

    public void agregarPublicacion(Publicacion publicacion){
        this.publicacion.add(publicacion);
    }
}
