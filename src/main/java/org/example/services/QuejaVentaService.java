package org.example.services;

import org.example.models.QuejaVenta;
import org.example.models.Venta;
import org.example.models.Usuario;
import org.example.models.Administrador;
import org.example.repositories.RepositoryQuejaVenta;
import org.example.repositories.RepositoryVenta;
import org.example.repositories.RepositoryUsuario;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class QuejaVentaService {

    private final RepositoryQuejaVenta repositoryQuejaVenta;
    private final RepositoryVenta repositoryVenta;
    private final RepositoryUsuario repositoryUsuario;

    public QuejaVentaService(RepositoryQuejaVenta repositoryQuejaVenta, RepositoryVenta repositoryVenta, RepositoryUsuario repositoryUsuario) {
        this.repositoryQuejaVenta = repositoryQuejaVenta;
        this.repositoryVenta = repositoryVenta;
        this.repositoryUsuario = repositoryUsuario;
    }

    public void registrarQuejaVenta(QuejaVenta queja) throws Exception {

        if (queja == null || queja.getVenta() == null || queja.getEmisor() == null) {
            throw new IllegalArgumentException("La queja, la venta asociada y el emisor son obligatorios.");
        }
        if (queja.getDescripcionQueja() == null || queja.getDescripcionQueja().trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción de la queja es obligatoria.");
        }
        if (queja.getTipoProblema() == null || queja.getTipoProblema().trim().isEmpty()) {
            throw new IllegalArgumentException("Debe especificarse el tipo de problema.");
        }

        Venta ventaExistente = repositoryVenta.getById(queja.getVenta().getId());
        if (ventaExistente == null) {
            throw new Exception("La venta reportada (ID: " + queja.getVenta().getId() + ") no existe.");
        }

        int idEmisor = queja.getEmisor().getId();
        int idCompradorVenta = ventaExistente.getComprador().getId();

        int idVendedorVenta = ventaExistente.getPublicacion().getId_vendedor();

        if (idEmisor != idCompradorVenta && idEmisor != idVendedorVenta) {
            throw new Exception("El usuario emisor debe ser el Comprador o el Vendedor involucrado en la venta.");
        }

        queja.setFechaEmision(LocalDateTime.now());
        queja.setEstadoQueja("PENDIENTE");

        try {
            repositoryQuejaVenta.save(queja);
        } catch (SQLException e) {
            throw new Exception("Error en la base de datos al registrar la queja de venta: " + e.getMessage(), e);
        }
    }

    public void actualizarEstadoQueja(int quejaId, String nuevoEstado, int adminId) throws Exception {
        if (quejaId <= 0 || nuevoEstado == null || nuevoEstado.trim().isEmpty()) {
            throw new IllegalArgumentException("ID de queja y estado son obligatorios.");
        }

        Usuario admin = repositoryUsuario.getById(adminId);
        if (!(admin instanceof Administrador)) {
            throw new Exception("Permiso denegado. Solo un administrador puede gestionar el estado de las quejas.");
        }

        QuejaVenta queja = repositoryQuejaVenta.getById(quejaId);
        if (queja == null) {
            throw new Exception("Queja de venta no encontrada.");
        }

        queja.setEstadoQueja(nuevoEstado);

        try {
            repositoryQuejaVenta.update(queja);
        } catch (SQLException e) {
            throw new Exception("Error en la base de datos al actualizar el estado de la queja: " + e.getMessage(), e);
        }
    }

    public List<QuejaVenta> obtenerTodasLasQuejas(int adminId) throws Exception {
        Usuario admin = repositoryUsuario.getById(adminId);
        if (!(admin instanceof Administrador)) {
            throw new Exception("Permiso denegado. Solo un administrador puede acceder a todas las quejas.");
        }

        try {
            return repositoryQuejaVenta.getAll();
        } catch (SQLException e) {
            throw new Exception("Error en la base de datos al obtener todas las quejas: " + e.getMessage(), e);
        }
    }

    public QuejaVenta getQuejaById(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID de queja no válido.");
        }
        return repositoryQuejaVenta.getById(id);
    }
}