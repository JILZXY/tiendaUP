package org.example.repositories;

import org.example.models.QuejaUsuario;
import org.example.models.Usuario;
import org.example.config.ConfigDB;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RepositoryQuejaUsuario {

    private RepositoryUsuario repositoryUsuario;

    public RepositoryQuejaUsuario() {
        this.repositoryUsuario = new RepositoryUsuario();
    }

    public void save(QuejaUsuario queja) throws SQLException {
        String sql = "INSERT INTO QUEJA_USUARIO (id_emisor, id_receptor, descripcionQueja, fechaEmision, estadoQueja, motivoQueja) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, queja.getEmisor().getId());
            stmt.setInt(2, queja.getReceptor().getId());
            stmt.setString(3, queja.getDescripcionQueja());

            stmt.setTimestamp(4, Timestamp.valueOf(queja.getFechaEmision() != null ? queja.getFechaEmision() : LocalDateTime.now()));

            stmt.setString(5, queja.getEstadoQueja());
            stmt.setString(6, queja.getMotivoQueja());

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo registrar la queja de usuario");
            }

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                queja.setId(rs.getInt(1));
            } else {
                throw new SQLException("No se pudo obtener el ID de la queja de usuario");
            }
        }
    }

    public QuejaUsuario getById(int id) throws SQLException {
        String sql = "SELECT * FROM QUEJA_USUARIO WHERE id = ?";
        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapQuejaUsuario(rs);
            }
            return null;
        }
    }

    public List<QuejaUsuario> getAll() throws SQLException {
        List<QuejaUsuario> quejas = new ArrayList<>();
        String sql = "SELECT * FROM QUEJA_USUARIO";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                quejas.add(mapQuejaUsuario(rs));
            }
            return quejas;
        }
    }

    public List<QuejaUsuario> getByReceptorId(int receptorId) throws SQLException {
        List<QuejaUsuario> quejas = new ArrayList<>();
        String sql = "SELECT * FROM QUEJA_USUARIO WHERE id_receptor = ?";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, receptorId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                quejas.add(mapQuejaUsuario(rs));
            }
            return quejas;
        }
    }

    private QuejaUsuario mapQuejaUsuario(ResultSet rs) throws SQLException {

        int id = rs.getInt("id");
        int idEmisor = rs.getInt("id_emisor");
        int idReceptor = rs.getInt("id_receptor");
        String descripcionQueja = rs.getString("descripcionQueja");
        String estadoQueja = rs.getString("estadoQueja");
        String motivoQueja = rs.getString("motivoQueja");

        Timestamp fechaEmisionTs = rs.getTimestamp("fechaEmision");
        LocalDateTime fechaEmision = (fechaEmisionTs != null) ? fechaEmisionTs.toLocalDateTime() : null;

        Usuario emisor = repositoryUsuario.getById(idEmisor);
        Usuario receptor = repositoryUsuario.getById(idReceptor);

        return new QuejaUsuario(id, emisor, receptor, descripcionQueja, fechaEmision, estadoQueja, motivoQueja);
    }
}
