package org.example.services;

import org.example.models.Membresia;
import org.example.models.Usuario;
import org.example.repositories.RepositoryMembresia;
import org.example.repositories.RepositoryUsuario;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class MembresiaService {

    private final RepositoryMembresia repositoryMembresia;
    private final RepositoryUsuario repositoryUsuario;

    public MembresiaService(RepositoryMembresia repositoryMembresia, RepositoryUsuario repositoryUsuario) {
        this.repositoryMembresia = repositoryMembresia;
        this.repositoryUsuario = repositoryUsuario;
    }

    public void registrarMembresia(Membresia nuevaMembresia, int vendedorId) throws Exception {

        if (nuevaMembresia.getNombre() == null || nuevaMembresia.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la membresía es obligatorio.");
        }
        if (nuevaMembresia.getCostoMensual() <= 0) {
            throw new IllegalArgumentException("El costo de la membresía debe ser positivo.");
        }

        Usuario vendedor = repositoryUsuario.getById(vendedorId);
        if (vendedor == null || !vendedor.getRol().equalsIgnoreCase("VENDEDOR")) {
            throw new Exception("Operación denegada. El ID proporcionado no es un VENDEDOR válido.");
        }

        Membresia membresiaActiva = repositoryMembresia.getByVendedorId(vendedorId);
        if (membresiaActiva != null) {
            throw new Exception("El vendedor ya tiene una membresía ACTIVA. Debe expirar o ser cancelada antes de comprar otra.");
        }

        nuevaMembresia.setFechaInicio(LocalDateTime.now());
        nuevaMembresia.setFechaExpiracion(LocalDateTime.now().plusDays(30));
        nuevaMembresia.setEstado("ACTIVA");

        try {
            repositoryMembresia.save(nuevaMembresia, vendedorId);
        } catch (SQLException e) {
            throw new Exception("Error en la base de datos al registrar la membresía: " + e.getMessage(), e);
        }
    }

    public void cancelarMembresia(int membresiaId, int adminIdSolicitante) throws Exception {

        Membresia membresiaExistente = repositoryMembresia.getById(membresiaId);

        if (membresiaExistente == null) {
            throw new Exception("Membresía no encontrada.");
        }

        Usuario admin = repositoryUsuario.getById(adminIdSolicitante);
        if (admin == null || !admin.getRol().equalsIgnoreCase("ADMINISTRADOR")) {
            throw new Exception("Permiso denegado. Solo un administrador puede cancelar membresías.");
        }

        if (!membresiaExistente.getEstado().equalsIgnoreCase("ACTIVA")) {
            throw new Exception("La membresía no está activa para ser cancelada.");
        }

        membresiaExistente.setEstado("CANCELADA");
        membresiaExistente.setFechaExpiracion(LocalDateTime.now());

        try {
            repositoryMembresia.update(membresiaExistente);
        } catch (SQLException e) {
            throw new Exception("Error en la base de datos al actualizar la membresía: " + e.getMessage(), e);
        }
    }

    public Membresia getMembresiaActivaPorVendedor(int vendedorId) throws SQLException {
        if (vendedorId <= 0) {
            throw new IllegalArgumentException("ID de vendedor no válido.");
        }
        return repositoryMembresia.getByVendedorId(vendedorId);
    }

    public Membresia getMembresiaById(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID de membresía no válido.");
        }
        return repositoryMembresia.getById(id);
    }
}