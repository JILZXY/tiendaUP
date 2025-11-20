package org.example.models;

import java.time.LocalDateTime;
import java.util.List;

public class Comprador extends Usuario{
    private List<Venta> compras;

    public Comprador() {

    }
    public List<Venta> getCompras() {
        return compras;
    }
    public void agregarCompras(Venta compra) {
        this.compras.add(compra);
    }
}
