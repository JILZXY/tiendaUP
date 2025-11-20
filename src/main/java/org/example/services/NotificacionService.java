package org.example.services;

import org.example.models.Notificacion;
import org.example.models.Usuario;
import org.example.repositories.RepositoryNotificacion;
import org.example.repositories.RepositoryUsuario;
import java.sql.SQLException;
import java.util.List;

public class NotificacionService {

    private final RepositoryNotificacion repositoryNotificacion;
    private final RepositoryUsuario repositoryUsuario;

    public NotificacionService(RepositoryNotificacion repositoryNotificacion, RepositoryUsuario repositoryUsuario) {
        this.repositoryNotificacion = repositoryNotificacion;
        this.repositoryUsuario = repositoryUsuario;
    }

    public void enviarNotificacion(Notificacion notificacion) throws Exception {

        if (notificacion == null || notificacion.getUsuario() == null) {
            throw new IllegalArgumentException("La notificación y su usuario receptor son obligatorios.");
        }
        if (notificacion.getMensaje() == null || notificacion.getMensaje().trim().isEmpty()) {
            throw new IllegalArgumentException("El mensaje de la notificación no puede estar vacío.");
        }

        Usuario receptor = repositoryUsuario.getById(notificacion.getUsuario().getId());
        if (receptor == null) {
            throw new Exception("No se puede enviar la notificación: el usuario receptor no existe.");
        }

        try {
            repositoryNotificacion.save(notificacion);
        } catch (SQLException e) {
            throw new Exception("Error en la base de datos al registrar la notificación: " + e.getMessage(), e);
        }
    }

    public void marcarComoLeida(int notificacionId) throws Exception {
        if (notificacionId <= 0) {
            throw new IllegalArgumentException("ID de notificación no válido.");
        }

        try {
            repositoryNotificacion.updateLeida(notificacionId, true);
        } catch (SQLException e) {
            throw new Exception("Error en la base de datos al intentar marcar la notificación como leída: " + e.getMessage(), e);
        }
    }

    public List<Notificacion> getNotificacionesPorUsuario(int userId) throws Exception {
        if (userId <= 0) {
            throw new IllegalArgumentException("ID de usuario no válido.");
        }

        if (repositoryUsuario.getById(userId) == null) {
            throw new Exception("Usuario no encontrado, no se puede obtener su lista de notificaciones.");
        }

        try {
            return repositoryNotificacion.getByUserId(userId);
        } catch (SQLException e) {
            throw new Exception("Error en la base de datos al obtener las notificaciones: " + e.getMessage(), e);
        }
    }

    public Notificacion getNotificacionById(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID de notificación no válido.");
        }
        return repositoryNotificacion.getById(id);
    }
}
