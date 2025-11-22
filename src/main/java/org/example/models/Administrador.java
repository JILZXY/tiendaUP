package org.example.models;

import java.util.Date;

public class Administrador extends Usuario {
    public Administrador() {
    }
    public Administrador(int id, String nombre, String correo, String contrasenia, String rol, Date fechaRegistro, String estadoCuenta) {
        super(id, nombre, correo, contrasenia, rol, fechaRegistro, estadoCuenta);
    }
}