package org.example.repositories;

import org.example.models.Membresia;
import org.example.config.ConfigDB;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RepositoryMembresia {

    public void save(Membresia membresia, int vendedorId) throws SQLException {
        String sql = "INSERT INTO MEMBRESIA (nombre, descripcion, costoMensual, fechaInicio, fechaExpiracion, estado, id_vendedor) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, membresia.getNombre());
            stmt.setString(2, membresia.getDescripcion());
            stmt.setFloat(3, membresia.getCostoMensual());

            stmt.setTimestamp(4, membresia.getFechaInicio() != null ? Timestamp.valueOf(membresia.getFechaInicio()) : null);
            stmt.setTimestamp(5, membresia.getFechaExpiracion() != null ? Timestamp.valueOf(membresia.getFechaExpiracion()) : null);

            stmt.setString(6, membresia.getEstado());
            stmt.setInt(7, vendedorId);

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo registrar la membresía");
            }

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                membresia.setId(rs.getInt(1));
            } else {
                throw new SQLException("No se pudo obtener el ID de la membresía");
            }
        }
    }

    public Membresia getById(int id) throws SQLException {
        String sql = "SELECT * FROM MEMBRESIA WHERE id = ?";
        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapMembresia(rs);
            }
            return null;
        }
    }

    public Membresia getByVendedorId(int vendedorId) throws SQLException {
        String sql = "SELECT * FROM MEMBRESIA WHERE id_vendedor = ? AND estado = 'ACTIVA'";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, vendedorId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapMembresia(rs);
            }
            return null;
        }
    }

    public void update(Membresia membresia) throws SQLException {
        String sql = "UPDATE MEMBRESIA SET nombre = ?, descripcion = ?, costoMensual = ?, fechaInicio = ?, fechaExpiracion = ?, estado = ? WHERE id = ?";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, membresia.getNombre());
            stmt.setString(2, membresia.getDescripcion());
            stmt.setFloat(3, membresia.getCostoMensual());
            stmt.setTimestamp(4, membresia.getFechaInicio() != null ? Timestamp.valueOf(membresia.getFechaInicio()) : null);
            stmt.setTimestamp(5, membresia.getFechaExpiracion() != null ? Timestamp.valueOf(membresia.getFechaExpiracion()) : null);
            stmt.setString(6, membresia.getEstado());
            stmt.setInt(7, membresia.getId());

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo actualizar la membresía con ID: " + membresia.getId());
            }
        }
    }

    private Membresia mapMembresia(ResultSet rs) throws SQLException {

        int id = rs.getInt("id");
        String nombre = rs.getString("nombre");
        String descripcion = rs.getString("descripcion");
        float costoMensual = rs.getFloat("costoMensual");
        String estado = rs.getString("estado");

        Timestamp fechaInicioTs = rs.getTimestamp("fechaInicio");
        Timestamp fechaExpiracionTs = rs.getTimestamp("fechaExpiracion");

        LocalDateTime fechaInicio = (fechaInicioTs != null) ? fechaInicioTs.toLocalDateTime() : null;
        LocalDateTime fechaExpiracion = (fechaExpiracionTs != null) ? fechaExpiracionTs.toLocalDateTime() : null;

        return new Membresia(id, nombre, descripcion, costoMensual, fechaInicio, fechaExpiracion, estado);
    }
}
