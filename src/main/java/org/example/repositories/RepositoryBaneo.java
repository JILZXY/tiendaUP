package org.example.repositories;

import org.example.models.Baneo;
import org.example.models.Administrador;
import org.example.models.Usuario;
import org.example.config.ConfigDB;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RepositoryBaneo {

    private RepositoryUsuario repositoryUsuario;

    public RepositoryBaneo() {
        this.repositoryUsuario = new RepositoryUsuario();
    }

    public void save(Baneo baneo) throws SQLException {
        String sql = "INSERT INTO BANEO (id_usuarioBaneado, id_administrador, motivo, fechaInicio, fechaFin, estado) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, baneo.getUsuarioBaneado().getId());
            stmt.setInt(2, baneo.getAdministrador().getId());
            stmt.setString(3, baneo.getMotivo());

            stmt.setTimestamp(4, baneo.getFechaInicio() != null ? Timestamp.valueOf(baneo.getFechaInicio()) : null);
            stmt.setTimestamp(5, baneo.getFechaFin() != null ? Timestamp.valueOf(baneo.getFechaFin()) : null);

            stmt.setString(6, baneo.getEstado());

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo registrar el baneo");
            }

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                baneo.setId(rs.getInt(1));
            } else {
                throw new SQLException("No se pudo obtener el ID del baneo");
            }
        }
    }

    public Baneo getById(int id) throws SQLException {
        String sql = "SELECT * FROM BANEO WHERE id = ?";
        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapBaneo(rs);
            }
            return null;
        }
    }

    public List<Baneo> getActiveBans() throws SQLException {
        List<Baneo> baneos = new ArrayList<>();
        String sql = "SELECT * FROM BANEO WHERE estado = 'ACTIVO'";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                baneos.add(mapBaneo(rs));
            }
            return baneos;
        }
    }

    public List<Baneo> getByUserId(int userId) throws SQLException {
        List<Baneo> baneos = new ArrayList<>();
        String sql = "SELECT * FROM BANEO WHERE id_usuarioBaneado = ?";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                baneos.add(mapBaneo(rs));
            }
            return baneos;
        }
    }

    public void update(Baneo baneo) throws SQLException {
        String sql = "UPDATE BANEO SET motivo = ?, fechaFin = ?, estado = ? WHERE id = ?";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, baneo.getMotivo());
            stmt.setTimestamp(2, baneo.getFechaFin() != null ? Timestamp.valueOf(baneo.getFechaFin()) : null);
            stmt.setString(3, baneo.getEstado());
            stmt.setInt(4, baneo.getId());

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo actualizar el baneo con ID: " + baneo.getId());
            }
        }
    }

    private Baneo mapBaneo(ResultSet rs) throws SQLException {

        int id = rs.getInt("id");
        int idUsuarioBaneado = rs.getInt("id_usuarioBaneado");
        int idAdministrador = rs.getInt("id_administrador");
        String motivo = rs.getString("motivo");
        String estado = rs.getString("estado");

        Timestamp fechaInicioTs = rs.getTimestamp("fechaInicio");
        Timestamp fechaFinTs = rs.getTimestamp("fechaFin");

        LocalDateTime fechaInicio = (fechaInicioTs != null) ? fechaInicioTs.toLocalDateTime() : null;
        LocalDateTime fechaFin = (fechaFinTs != null) ? fechaFinTs.toLocalDateTime() : null;

        Usuario usuarioBaneado = repositoryUsuario.getById(idUsuarioBaneado);
        Administrador administrador = (Administrador) repositoryUsuario.getById(idAdministrador);

        return new Baneo(id, usuarioBaneado, administrador, motivo, fechaInicio, fechaFin, estado);
    }
}