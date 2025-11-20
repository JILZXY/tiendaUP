package org.example.repositories;

import org.example.models.QuejaVenta;
import org.example.models.Venta;
import org.example.models.Usuario;
import org.example.config.ConfigDB;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RepositoryQuejaVenta {

    private RepositoryVenta repositoryVenta;
    private RepositoryUsuario repositoryUsuario;

    public RepositoryQuejaVenta() {
        this.repositoryVenta = new RepositoryVenta();
        this.repositoryUsuario = new RepositoryUsuario();
    }

    public void save(QuejaVenta queja) throws SQLException {
        String sql = "INSERT INTO QUEJA_VENTA (id_venta, id_emisor, descripcionQueja, fechaEmision, estadoQueja, tipoProblema) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, queja.getVenta().getId());
            stmt.setInt(2, queja.getEmisor().getId());
            stmt.setString(3, queja.getDescripcionQueja());

            stmt.setTimestamp(4, Timestamp.valueOf(queja.getFechaEmision() != null ? queja.getFechaEmision() : LocalDateTime.now()));

            stmt.setString(5, queja.getEstadoQueja());
            stmt.setString(6, queja.getTipoProblema());

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo registrar la queja de venta");
            }

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                queja.setId(rs.getInt(1));
            } else {
                throw new SQLException("No se pudo obtener el ID de la queja de venta");
            }
        }
    }

    public QuejaVenta getById(int id) throws SQLException {
        String sql = "SELECT * FROM QUEJA_VENTA WHERE id = ?";
        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapQuejaVenta(rs);
            }
            return null;
        }
    }

    public List<QuejaVenta> getAll() throws SQLException {
        List<QuejaVenta> quejas = new ArrayList<>();
        String sql = "SELECT * FROM QUEJA_VENTA";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                quejas.add(mapQuejaVenta(rs));
            }
            return quejas;
        }
    }

    public void update(QuejaVenta queja) throws SQLException {
        String sql = "UPDATE QUEJA_VENTA SET descripcionQueja = ?, estadoQueja = ?, tipoProblema = ? WHERE id = ?";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, queja.getDescripcionQueja());
            stmt.setString(2, queja.getEstadoQueja());
            stmt.setString(3, queja.getTipoProblema());
            stmt.setInt(4, queja.getId());

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo actualizar la queja de venta con ID: " + queja.getId());
            }
        }
    }

    private QuejaVenta mapQuejaVenta(ResultSet rs) throws SQLException {

        int id = rs.getInt("id");
        int idVenta = rs.getInt("id_venta");
        int idEmisor = rs.getInt("id_emisor");
        String descripcionQueja = rs.getString("descripcionQueja");
        String estadoQueja = rs.getString("estadoQueja");
        String tipoProblema = rs.getString("tipoProblema");

        Timestamp fechaEmisionTs = rs.getTimestamp("fechaEmision");
        LocalDateTime fechaEmision = (fechaEmisionTs != null) ? fechaEmisionTs.toLocalDateTime() : null;

        Venta venta = repositoryVenta.getById(idVenta);
        Usuario emisor = repositoryUsuario.getById(idEmisor);

        return new QuejaVenta(id, venta, emisor, descripcionQueja, fechaEmision, estadoQueja, tipoProblema);
    }
}
