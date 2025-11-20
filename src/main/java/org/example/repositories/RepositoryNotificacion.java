package org.example.repositories;

import org.example.models.Notificacion;
import org.example.models.Usuario;
import org.example.config.ConfigDB;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RepositoryNotificacion {

    private RepositoryUsuario repositoryUsuario;

    public RepositoryNotificacion() {
        this.repositoryUsuario = new RepositoryUsuario();
    }

    public void save(Notificacion notificacion) throws SQLException {
        String sql = "INSERT INTO NOTIFICACION (id_usuario, mensaje, fechaEnvio, leida, tipo) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, notificacion.getUsuario().getId());
            stmt.setString(2, notificacion.getMensaje());

            stmt.setTimestamp(3, notificacion.getFechaEnvio() != null ? Timestamp.valueOf(notificacion.getFechaEnvio()) : Timestamp.valueOf(LocalDateTime.now()));

            stmt.setBoolean(4, notificacion.isLeida());
            stmt.setString(5, notificacion.getTipo());

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo registrar la notificación");
            }

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                notificacion.setId(rs.getInt(1));
            } else {
                throw new SQLException("No se pudo obtener el ID de la notificación");
            }
        }
    }

    public Notificacion getById(int id) throws SQLException {
        String sql = "SELECT * FROM NOTIFICACION WHERE id = ?";
        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapNotificacion(rs);
            }
            return null;
        }
    }

    public List<Notificacion> getByUserId(int userId) throws SQLException {
        List<Notificacion> notificaciones = new ArrayList<>();
        String sql = "SELECT * FROM NOTIFICACION WHERE id_usuario = ? ORDER BY fechaEnvio DESC";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                notificaciones.add(mapNotificacion(rs));
            }
            return notificaciones;
        }
    }

    public void updateLeida(int id, boolean leida) throws SQLException {
        String sql = "UPDATE NOTIFICACION SET leida = ? WHERE id = ?";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setBoolean(1, leida);
            stmt.setInt(2, id);

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo actualizar el estado de la notificación con ID: " + id);
            }
        }
    }

    private Notificacion mapNotificacion(ResultSet rs) throws SQLException {

        int id = rs.getInt("id");
        int idUsuario = rs.getInt("id_usuario");
        String mensaje = rs.getString("mensaje");
        boolean leida = rs.getBoolean("leida");
        String tipo = rs.getString("tipo");

        Timestamp fechaEnvioTs = rs.getTimestamp("fechaEnvio");

        LocalDateTime fechaEnvio = (fechaEnvioTs != null) ? fechaEnvioTs.toLocalDateTime() : null;

        Usuario usuario = repositoryUsuario.getById(idUsuario);

        return new Notificacion(id, usuario, mensaje, fechaEnvio, leida, tipo);
    }
}