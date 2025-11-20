package org.example.repositories;

import org.example.models.Comprador;
import org.example.models.Publicacion;
import org.example.models.Venta;
import org.example.config.ConfigDB;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RepositoryVenta {

    private RepositoryPublicacion repositoryPublicacion;
    private RepositoryUsuario repositoryUsuario;

    public RepositoryVenta() {
        this.repositoryPublicacion = new RepositoryPublicacion();
        this.repositoryUsuario = new RepositoryUsuario();
    }

    public void save(Venta venta) throws SQLException {
        String sql = "INSERT INTO VENTA (id_publicacion, id_comprador, cantidadVendida, precioTotal) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, venta.getPublicacion().getId_publicacion());
            stmt.setInt(2, venta.getComprador().getId());
            stmt.setInt(3, venta.getCantidadVendida());
            stmt.setFloat(4, venta.getPrecioTotal());

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo registrar la venta");
            }

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                venta.setId(rs.getInt(1));
            } else {
                throw new SQLException("No se pudo obtener el ID de la venta");
            }
        }
    }

    public Venta getById(int id) throws SQLException {
        String sql = "SELECT * FROM VENTA WHERE id = ?";
        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapVenta(rs);
            }
            return null;
        }
    }

    public List<Venta> getComprasByCompradorId(int compradorId) throws SQLException {
        List<Venta> ventas = new ArrayList<>();
        String sql = "SELECT * FROM VENTA WHERE id_comprador = ?";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, compradorId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ventas.add(mapVenta(rs));
            }
            return ventas;
        }
    }

    private Venta mapVenta(ResultSet rs) throws SQLException {

        int id = rs.getInt("id");
        int idPublicacion = rs.getInt("id_publicacion");
        int idComprador = rs.getInt("id_comprador");
        int cantidadVendida = rs.getInt("cantidadVendida");
        float precioTotal = rs.getFloat("precioTotal");

        Timestamp fechaVentaTs = rs.getTimestamp("fechaVenta");
        LocalDateTime fechaVenta = (fechaVentaTs != null) ? fechaVentaTs.toLocalDateTime() : null;

        Publicacion publicacion = repositoryPublicacion.getPublicationById(idPublicacion);

        Comprador comprador = (Comprador) repositoryUsuario.getById(idComprador);

        return new Venta(id, publicacion, comprador, cantidadVendida, fechaVenta, precioTotal);
    }
}