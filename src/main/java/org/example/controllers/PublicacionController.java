package org.example.controllers;
import org.example.services.PublicacionService;
import io.javalin.http.Context;

public class PublicacionController {
    private final PublicacionService publicacionService;
    public PublicacionController(PublicacionService publicacionService){
        this.publicacionService = publicacionService;
    }
    public void savePublication()

}
