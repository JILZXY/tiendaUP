package org.example.repositories;
import org.example.config.ConfigDB;
import org.example.models.Publicacion;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.sql.Timestamp;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RepositoryPublicacion {
    //crear publicacion
    public void savePublication(Publicacion publicacion) throws SQLException{
        String sql = "INSERT INTO PUBLICACION (titulo_publicacion, descripcion_publicacion, foto_publicacion, fecha_expiracion, estado_publicacion, calificacion,id_vendedor,precio_producto,categoria_producto,existencia_producto) VALUES (?,?,?,?,?,?,?,?,?,?)";
        try(Connection conn = ConfigDB.getDataSource().getConnection(); PreparedStatement stmt = conn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            stmt.setString(1, publicacion.getTitulo_publicacion());
            stmt.setString(2, publicacion.getDescripcion_publicacion());
            stmt.setString(3, publicacion.getFoto_publicacion());
            publicacion.setFecha_expiracion(LocalDateTime.now().plusDays(1));
            stmt.setTimestamp(4, Timestamp.valueOf(publicacion.getFecha_expiracion()));
            stmt.setString(5, publicacion.getEstado_publicacion());
            stmt.setInt(6, publicacion.getCalificacion());
            stmt.setInt(7, publicacion.getId_vendedor());
            stmt.setFloat(8, publicacion.getPrecio_producto());
            stmt.setString(9,publicacion.getCategoria_producto());
            stmt.setInt(10,publicacion.getExistencia_producto());
            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo registrar la publicación");
            }
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                publicacion.setId_publicacion(rs.getInt(1));
            } else {
                throw new SQLException("No se pudo obtener el id de la publicación");
            }
            String sqlSelect = "SELECT fecha_publicacion FROM publicacion WHERE id_publicacion = ?";
            try(PreparedStatement stmtSelect = conn.prepareStatement(sqlSelect)){
                stmtSelect.setInt(1,publicacion.getId_publicacion());
                ResultSet rsSelect = stmtSelect.executeQuery();
                if (rsSelect.next()) {
                    publicacion.setFecha_publicacion(rsSelect.getTimestamp("fecha_publicacion").toLocalDateTime());
                }
            }
        }
    }
    //borrarpubli
    public void deletePublication(Publicacion publicacion) throws SQLException{
        String sql = "DELETE FROM PUBLICACION WHERE id_publicacion = ?";
        try(Connection conn = ConfigDB.getDataSource().getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1,publicacion.getId_publicacion());
            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo eliminar la publicacion");
            }
        }
    }
    //obtenerpublisvendedor
    public List<Publicacion> getMyPublication(int id) throws SQLException{
        List<Publicacion> publicaciones = new ArrayList<>();
        String sql = "SELECT * FROM PUBLICACION WHERE id_vendedor = ?";
        try(Connection conn = ConfigDB.getDataSource().getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1,id);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int id_publicacion = rs.getInt("id_publicacion");
                String titulo_publicacion = rs.getString("titulo_publicacion");
                String descripcion_publicacion = rs.getString("descripcion_publicacion");
                String foto_publicacion = rs.getString("foto_publicacion");
                Timestamp fecha_publicacion = rs.getTimestamp("fecha_publicacion");
                Timestamp fecha_expiracion = rs.getTimestamp("fecha_expiracion");
                String estado_publicacion = rs.getString("estado_publicacion");
                int calificacion = rs.getInt("calificacion");
                int id_vendedor = rs.getInt("id_vendedor");
                float precio_producto = rs.getFloat("precio_producto");
                String categoria_producto = rs.getString("categoria_producto");
                int existencia_producto = rs.getInt("existencia_producto");
                LocalDateTime fechaPublicacion=fecha_publicacion.toLocalDateTime();
                LocalDateTime fechaExpiracion=fecha_expiracion.toLocalDateTime();
                Publicacion publicacion = new Publicacion(id_publicacion,titulo_publicacion,descripcion_publicacion,foto_publicacion,fechaPublicacion,fechaExpiracion,estado_publicacion,calificacion,id_vendedor,precio_producto,categoria_producto,existencia_producto);
                publicaciones.add(publicacion);
            }
            return  publicaciones;
        }
    }
    //mostrar por categoria
    public List<Publicacion> getPublicationsByCategory(String categoria) throws SQLException{
        List<Publicacion> publicaciones = new ArrayList<>();
        String sql = "SELECT * FROM PUBLICACION WHERE categoria_producto = ?";
        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, categoria); // pasamos la categoría como parámetro
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int id_publicacion = rs.getInt("id_publicacion");
                String titulo_publicacion = rs.getString("titulo_publicacion");
                String descripcion_publicacion = rs.getString("descripcion_publicacion");
                String foto_publicacion = rs.getString("foto_publicacion");
                LocalDateTime fechaPublicacion = rs.getTimestamp("fecha_publicacion").toLocalDateTime();
                LocalDateTime fechaExpiracion = rs.getTimestamp("fecha_expiracion").toLocalDateTime();
                String estado_publicacion = rs.getString("estado_publicacion");
                int calificacion = rs.getInt("calificacion");
                int id_vendedor = rs.getInt("id_vendedor");
                float precio_producto = rs.getFloat("precio_producto");
                String categoria_producto = rs.getString("categoria_producto");
                int existencia_producto = rs.getInt("existencia_producto");

                Publicacion publicacion = new Publicacion(id_publicacion, titulo_publicacion, descripcion_publicacion, foto_publicacion, fechaPublicacion, fechaExpiracion, estado_publicacion, calificacion, id_vendedor, precio_producto, categoria_producto, existencia_producto);
                publicaciones.add(publicacion);
            }
            return publicaciones;
        }
    }
    public Publicacion getPublicationById(int idPublicacion) throws SQLException {
        String sql = "SELECT * FROM PUBLICACION WHERE id_publicacion = ?";

        try (Connection conn = ConfigDB.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idPublicacion); // Pasamos el id como parámetro
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) { // Si encontramos la fila
                int id_publicacion = rs.getInt("id_publicacion");
                String titulo_publicacion = rs.getString("titulo_publicacion");
                String descripcion_publicacion = rs.getString("descripcion_publicacion");
                String foto_publicacion = rs.getString("foto_publicacion");
                LocalDateTime fechaPublicacion = rs.getTimestamp("fecha_publicacion").toLocalDateTime();
                LocalDateTime fechaExpiracion = rs.getTimestamp("fecha_expiracion").toLocalDateTime();
                String estado_publicacion = rs.getString("estado_publicacion");
                int calificacion = rs.getInt("calificacion");
                int id_vendedor = rs.getInt("id_vendedor");
                float precio_producto = rs.getFloat("precio_producto");
                String categoria_producto = rs.getString("categoria_producto");
                int existencia_producto = rs.getInt("existencia_producto");

                // Creamos y retornamos el objeto Publicacion
                return new Publicacion(id_publicacion, titulo_publicacion, descripcion_publicacion,
                        foto_publicacion, fechaPublicacion, fechaExpiracion,
                        estado_publicacion, calificacion, id_vendedor,
                        precio_producto, categoria_producto, existencia_producto);
            } else {
                return null; // No se encontró la publicación
            }
        }
    }

}
