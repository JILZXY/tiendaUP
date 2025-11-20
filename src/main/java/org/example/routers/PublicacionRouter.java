package org.example.routers;
import org.example.controllers.PublicacionController;
import io.javalin.Javalin;

public class PublicacionRouter {
    private final PublicacionController publicacionController;
    public PublicacionRouter(PublicacionController publicacionController) {
        this.publicacionController = publicacionController;
    }
    public void register(Javalin app) {
        app.post("/publicaciones", publicacionController::savePublication);

        // Borrar publicación por ID
        app.delete("/publicaciones/:id", publicacionController::deletePublication);

        // Obtener todas las publicaciones de un vendedor por ID
        app.get("/publicaciones/vendedor/:id", publicacionController::getMyPublications);

        // Obtener publicación por ID
        app.get("/publicaciones/:id", publicacionController::getPublicationById);

        // Obtener publicaciones por categoría
        app.get("/publicaciones/categoria/:categoria", publicacionController::getPublicationsByCategory);
    }
}
