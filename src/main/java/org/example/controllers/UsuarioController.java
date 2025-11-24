package org.example.controllers;

import io.javalin.http.Context;
import org.example.models.Usuario;
import org.example.models.LoginDTO;
import org.example.services.UsuarioService;

import javax.security.auth.login.LoginException;

public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    public void saveUsuario(Context ctx) {
        try {
            Usuario usuario = ctx.bodyAsClass(Usuario.class);
            String plainPassword = new String(usuario.getContrasena());
            Usuario savedUsuario = usuarioService.save(usuario, plainPassword);
            ctx.status(201).json(savedUsuario);
        } catch (IllegalArgumentException e) {
            ctx.status(400).result(e.getMessage());
        } catch (Exception e) {
            ctx.status(500).result("Error al guardar el usuario: " + e.getMessage());
        }
    }

    public void getUsuariosConMembresiaPremium(Context ctx) {
        try {
            ctx.json(usuarioService.getUsuariosConMembresiaPremium());
            ctx.status(200);
        } catch (Exception e) {
            ctx.status(404).result(e.getMessage());
        }
    }

    public void getUsuariosConMembresiaSemiPremium(Context ctx) {
        try {
            ctx.json(usuarioService.getUsuariosConMembresiaSemiPremium());
            ctx.status(200);
        } catch (Exception e) {
            ctx.status(404).result(e.getMessage());
        }
    }


    public void updateUsuario(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Usuario usuario = ctx.bodyAsClass(Usuario.class);
            usuario.setId_usuario(id);

            String plainPassword = usuario.getContrasena() != null ? new String(usuario.getContrasena()) : null;

            usuarioService.update(usuario, plainPassword);
            ctx.status(204);
        } catch (NumberFormatException e) {
            ctx.status(400).result("ID de usuario inválido.");
        } catch (IllegalArgumentException e) {
            ctx.status(400).result(e.getMessage());
        } catch (Exception e) {
            ctx.status(500).result("Error al actualizar el usuario: " + e.getMessage());
        }
    }

    public void login(Context ctx) {
        try {
            LoginDTO loginData = ctx.bodyAsClass(LoginDTO.class);
            Usuario usuario = usuarioService.login(loginData);
            ctx.status(200).json(usuario);
        } catch (LoginException e) {
            ctx.status(401).result(e.getMessage()); // 401 Unauthorized
        } catch (Exception e) {
            ctx.status(500).result("Error durante el inicio de sesión: " + e.getMessage());
        }
    }

    public void deleteUsuario(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            usuarioService.deleteById(id);
            ctx.status(204);
        } catch (NumberFormatException e) {
            ctx.status(400).result("ID de usuario inválido.");
        } catch (Exception e) {
            ctx.status(500).result("Error al eliminar el usuario: " + e.getMessage());
        }
    }

    public void getUsuarioById(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            usuarioService.findById(id)
                    .ifPresentOrElse(
                            usuario -> ctx.status(200).json(usuario),
                            () -> ctx.status(404).result("Usuario no encontrado.")
                    );
        } catch (NumberFormatException e) {
            ctx.status(400).result("ID de usuario inválido.");
        } catch (Exception e) {
            ctx.status(500).result("Error al buscar el usuario: " + e.getMessage());
        }
    }

    public void getAllUsuarios(Context ctx) {
        try {
            ctx.status(200).json(usuarioService.findAll());
        } catch (Exception e) {
            ctx.status(500).result("Error al obtener los usuarios: " + e.getMessage());
        }
    }
}