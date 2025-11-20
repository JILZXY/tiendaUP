package org.example.repositories;

import org.example.models.*;
import org.example.config.ConfigDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class RepositoryUsuario {

    private RepositoryPublicacion repositoryPublicacion;
    private RepositoryVenta repositoryVenta;

    public RepositoryUsuario() {
        this.repositoryPublicacion = new RepositoryPublicacion();
        this.repositoryVenta = new RepositoryVenta();
    }

    public void save(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO USUARIO (nombre, correo, contrasenia, fechaRegistro, rol, estadoCuenta) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getCorreo());
            stmt.setString(3, usuario.getContrasenia());
            stmt.setTimestamp(4, new Timestamp(usuario.getfechaRegistro().getTime()));
            stmt.setString(5, usuario.getRol());

            String estadoCuenta = (usuario.getEstadoCuenta() != null) ? usuario.getEstadoCuenta() : "ACTIVO";
            stmt.setString(6, estadoCuenta);

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo registrar el usuario");
            }

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                usuario.setId(rs.getInt(1));
            } else {
                throw new SQLException("No se pudo obtener el ID del usuario");
            }
        }
    }

    public Usuario getById(int id) throws SQLException {
        String sql = "SELECT * FROM USUARIO WHERE id = ?";
        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapUsuario(rs);
            }
            return null;
        }
    }

    public List<Usuario> mostrarTodos() throws SQLException {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM USUARIO";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                usuarios.add(mapUsuario(rs));
            }
            return usuarios;
        }
    }

    public void update(Usuario usuario) throws SQLException {
        String sql = "UPDATE USUARIO SET nombre = ?, correo = ?, contrasenia = ?, rol = ?, estadoCuenta = ? WHERE id = ?";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getCorreo());
            stmt.setString(3, usuario.getContrasenia());
            stmt.setString(4, usuario.getRol());
            stmt.setString(5, usuario.getEstadoCuenta());
            stmt.setInt(6, usuario.getId());

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo actualizar el usuario con ID: " + usuario.getId());
            }
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM USUARIO WHERE id = ?";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo eliminar el usuario con ID: " + id);
            }
        }
    }

    private Usuario mapUsuario(ResultSet rs) throws SQLException {

        int id = rs.getInt("id");
        String nombre = rs.getString("nombre");
        String correo = rs.getString("correo");
        String contrasenia = rs.getString("contrasenia");
        Date fechaRegistro = rs.getDate("fechaRegistro");
        String rol = rs.getString("rol");
        String estadoCuenta = rs.getString("estadoCuenta");

        switch (rol.toUpperCase()) {
            case "VENDEDOR":
                List<Publicacion> publicaciones = repositoryPublicacion.getMyPublication(id);
                List<QuejaUsuario> quejasRecibidas = new ArrayList<>();
                Membresia membresia = null;

                return new Vendedor(id, nombre, correo, contrasenia, rol, fechaRegistro,
                        publicaciones, quejasRecibidas, membresia);

            case "COMPRADOR":
                List<Venta> compras = repositoryVenta.getComprasByCompradorId(id);

                return new Comprador(id, nombre, correo, contrasenia, rol, fechaRegistro, compras);

            case "ADMINISTRADOR":
                return new Administrador(id, nombre, correo, contrasenia, rol, fechaRegistro);

            default:
                return new Usuario(id, nombre, correo, contrasenia, rol, fechaRegistro, estadoCuenta);
        }
    }
}
