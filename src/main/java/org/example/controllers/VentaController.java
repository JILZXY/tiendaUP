package org.example.controllers;

import io.javalin.http.Context;
import io.javalin.http.UploadedFile;
import org.example.models.Venta;
import org.example.services.VentaService;

public class VentaController {
    private final VentaService ventaService;

    public VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    public void saveVenta(Context ctx) {
        // El objeto Venta se recibe como JSON en el cuerpo de la petición
        try {
            Venta venta = ctx.bodyAsClass(Venta.class);
            UploadedFile uploadedFile = ctx.uploadedFile("imagen");
            if (uploadedFile != null) {
                // Asumo que la imagen vendrá en otro formato o ya no es necesaria aquí
            }
            Venta savedVenta = ventaService.save(venta);
            ctx.status(201).json(savedVenta);
        } catch (IllegalArgumentException e) {
            ctx.status(400).result(e.getMessage());
        } catch (Exception e) {
            ctx.status(500).result("Error al procesar la venta: " + e.getMessage());
        }
    }

    public void getPublicacionesMasVendidas(Context ctx) {
        try {
            ctx.json(ventaService.getPublicacionesMasVendidas());
            ctx.status(200);
        } catch (Exception e) {
            ctx.status(404).result(e.getMessage());
        }
    }


    public void updateVenta(Context ctx) {
        try {
            int id = ctx.pathParamAsClass("id", Integer.class).get();
            Venta venta = ctx.bodyAsClass(Venta.class);
            venta.setId(id);
            UploadedFile uploadedFile = ctx.uploadedFile("imagen");
            if (uploadedFile != null) {
                // Asumo que la imagen vendrá en otro formato o ya no es necesaria aquí
            }
            ventaService.update(venta);
            ctx.status(204);
        } catch ( IllegalArgumentException e) {
            ctx.status(400).result("Datos de venta o ID inválidos.");
        } catch (Exception e) {
            ctx.status(500).result("Error al actualizar la venta: " + e.getMessage());
        }
    }

    public void deleteVenta(Context ctx) {
        try {
            int id = ctx.pathParamAsClass("id", Integer.class).get();
            ventaService.deleteById(id);
            ctx.status(204);
        } catch (IllegalArgumentException e) {
            ctx.status(400).result("ID de venta inválido.");
        } catch (Exception e) {
            ctx.status(500).result("Error al eliminar la venta: " + e.getMessage());
        }
    }

    public void getVentaById(Context ctx) {
        try {
            int id = ctx.pathParamAsClass("id", Integer.class).get();
            ventaService.findById(id)
                    .ifPresentOrElse(
                            venta -> ctx.status(200).json(venta),
                            () -> ctx.status(404).result("Venta no encontrada.")
                    );
        } catch (IllegalArgumentException e) {
            ctx.status(400).result("ID de venta inválido.");
        } catch (Exception e) {
            ctx.status(500).result("Error al buscar la venta: " + e.getMessage());
        }
    }

    public void getAllVentas(Context ctx) {
        try {
            ctx.status(200).json(ventaService.findAll());
        } catch (Exception e) {
            ctx.status(500).result("Error al obtener las ventas: " + e.getMessage());
        }
    }
}