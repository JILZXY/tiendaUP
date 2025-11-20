package org.example.models;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Comprador extends Usuario{
    private List<Venta> compras = new ArrayList<>();

    public Comprador() {

    }
    public Comprador(int id, String nombre, String correo, String contrasenia, String rol, Date fechaRegistro, List<Venta> compras) {
        super(id, nombre, correo, contrasenia, rol, fechaRegistro);
        this.compras = compras;
    }
    public List<Venta> getCompras() {
        return compras;
    }
    public void agregarCompras(Venta compra) {
        this.compras.add(compra);
    }
}
