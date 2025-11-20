package org.example.services;

import org.example.models.Baneo;
import org.example.models.Administrador;
import org.example.models.Usuario;
import org.example.repositories.RepositoryBaneo;
import org.example.repositories.RepositoryUsuario;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class BaneoService {

    private final RepositoryBaneo repositoryBaneo;
    private final RepositoryUsuario repositoryUsuario;

    public BaneoService(RepositoryBaneo repositoryBaneo, RepositoryUsuario repositoryUsuario) {
        this.repositoryBaneo = repositoryBaneo;
        this.repositoryUsuario = repositoryUsuario;
    }

    public void aplicarBaneo(Baneo baneo) throws Exception {

        if (baneo == null || baneo.getUsuarioBaneado() == null || baneo.getAdministrador() == null) {
            throw new IllegalArgumentException("El objeto Baneo, el Usuario baneado y el Administrador son obligatorios.");
        }
        if (baneo.getMotivo() == null || baneo.getMotivo().trim().isEmpty()) {
            throw new IllegalArgumentException("El motivo del baneo es obligatorio.");
        }

        Usuario adminEmisor = repositoryUsuario.getById(baneo.getAdministrador().getId());
        if (!(adminEmisor instanceof Administrador)) {
            throw new Exception("Operación denegada. Solo un Administrador puede aplicar un baneo.");
        }

        List<Baneo> baneosActivos = repositoryBaneo.getByUserId(baneo.getUsuarioBaneado().getId());
        boolean yaEstaBaneado = baneosActivos.stream()
                .anyMatch(b -> b.getEstado().equalsIgnoreCase("ACTIVO") && (b.getFechaFin() == null || b.getFechaFin().isAfter(LocalDateTime.now())));

        if (yaEstaBaneado) {
            throw new Exception("El usuario ya tiene un baneo activo.");
        }

        if (baneo.getEstado() == null || baneo.getEstado().isEmpty()) {
            baneo.setEstado("ACTIVO");
        }

        try {
            repositoryBaneo.save(baneo);

            Usuario usuarioPrincipal = repositoryUsuario.getById(baneo.getUsuarioBaneado().getId());
            if (usuarioPrincipal != null) {
                usuarioPrincipal.setEstadoCuenta("BANEADO");
                repositoryUsuario.update(usuarioPrincipal);
            }
        } catch (SQLException e) {
            throw new Exception("Error en la base de datos al aplicar el baneo: " + e.getMessage(), e);
        }
    }

    public void finalizarBaneo(int baneoId, int adminIdSolicitante) throws Exception {

        Baneo baneoExistente = repositoryBaneo.getById(baneoId);

        if (baneoExistente == null) {
            throw new Exception("Registro de baneo no encontrado.");
        }

        Usuario adminEmisor = repositoryUsuario.getById(adminIdSolicitante);
        if (!(adminEmisor instanceof Administrador)) {
            throw new Exception("Operación denegada. Solo un Administrador puede finalizar un baneo.");
        }

        baneoExistente.setEstado("FINALIZADO");
        baneoExistente.setFechaFin(LocalDateTime.now());

        try {
            repositoryBaneo.update(baneoExistente);

            Usuario usuarioPrincipal = repositoryUsuario.getById(baneoExistente.getUsuarioBaneado().getId());
            if (usuarioPrincipal != null) {
                usuarioPrincipal.setEstadoCuenta("ACTIVO");
                repositoryUsuario.update(usuarioPrincipal);
            }
        } catch (SQLException e) {
            throw new Exception("Error en la base de datos al finalizar el baneo: " + e.getMessage(), e);
        }
    }

    public List<Baneo> getBaneosActivos() throws SQLException {
        return repositoryBaneo.getActiveBans();
    }

    public List<Baneo> getHistorialBaneosUsuario(int userId) throws SQLException {
        return repositoryBaneo.getByUserId(userId);
    }

    public Baneo getBaneoById(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID de baneo no válido.");
        }
        return repositoryBaneo.getById(id);
    }
}