package org.example.controllers;
import org.example.models.Publicacion;
import org.example.services.PublicacionService;
import io.javalin.http.Context;
import java.sql.SQLException;
import java.util.List;

public class PublicacionController {
    private final PublicacionService publicacionService;
    public PublicacionController(PublicacionService publicacionService){
        this.publicacionService = publicacionService;
    }
    public void savePublication(Context ctx) {
        try {
            Publicacion publicacion = ctx.bodyAsClass(Publicacion.class);
            publicacionService.savePublication(publicacion);
            ctx.status(201).result("Publicación guardada con éxito!");
        } catch (IllegalArgumentException e) {
            ctx.status(400).result(e.getMessage());
        } catch (SQLException e) {
            ctx.status(500).result("Error al guardar la publicación");
        } catch (Exception e) {
            ctx.status(500).result("Error inesperado");
        }
    }
    public void deletePublication(Context ctx) {
        try {
            int idPublicacion = Integer.parseInt(ctx.pathParam("id")); // recibe id de la URL
            Publicacion pub = publicacionService.getPublicationById(idPublicacion);
            if (pub == null) {
                ctx.status(404).result("No se encontró la publicación");
                return;
            }
            publicacionService.deletePublication(pub);
            ctx.status(200).result("Publicación eliminada correctamente");
        } catch (SQLException e) {
            ctx.status(500).result("Error al eliminar la publicación");
        } catch (NumberFormatException e) {
            ctx.status(400).result("ID inválido");
        }
    }
    public void getMyPublications(Context ctx) {
        try {
            int idVendedor = Integer.parseInt(ctx.pathParam("id"));
            List<Publicacion> publicaciones = publicacionService.getPublications(idVendedor);
            ctx.json(publicaciones);
        } catch (SQLException e) {
            ctx.status(500).result("Error al obtener publicaciones");
        } catch (NumberFormatException e) {
            ctx.status(400).result("ID inválido");
        }
    }
    public void getPublicationsByCategory(Context ctx) {
        try {
            String categoria = ctx.pathParam("categoria");
            List<Publicacion> publicaciones = publicacionService.getPublicationCategories(categoria);
            ctx.json(publicaciones);
        } catch (IllegalArgumentException e) {
            ctx.status(400).result(e.getMessage());
        } catch (SQLException e) {
            ctx.status(500).result("Error al obtener publicaciones");
        }
    }
    public void getPublicationById(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Publicacion pub = publicacionService.getPublicationById(id);
            if (pub == null) {
                ctx.status(404).result("Publicación no encontrada");
                return;
            }
            ctx.json(pub);
        } catch (SQLException e) {
            ctx.status(500).result("Error al obtener la publicación");
        } catch (NumberFormatException e) {
            ctx.status(400).result("ID inválido");
        }
    }
}
