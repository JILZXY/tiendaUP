package org.example.services;
import org.example.models.Publicacion;
import org.example.repositories.RepositoryPublicacion;
import java.sql.SQLException;
import java.util.List;
public class PublicacionService {
    private final RepositoryPublicacion repositoryPublicacion;
    public PublicacionService(RepositoryPublicacion repositoryPublicacion) {
        this.repositoryPublicacion = repositoryPublicacion;
    }
    public void savePublication(Publicacion publicacion) throws SQLException{
        if(publicacion.getTitulo_publicacion()==null || publicacion.getTitulo_publicacion().trim().isEmpty()){
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío.");
        }
        if(publicacion.getPrecio_producto()<0){
            throw new IllegalArgumentException("El precio debe ser mayor a 0.");
        }
        if (publicacion.getDescripcion_publicacion()==null || publicacion.getDescripcion_publicacion().trim().isEmpty()) {
            throw new IllegalArgumentException("La descripcion es obligatoria");
        }
        String categoria = publicacion.getCategoria_producto();
        if(categoria==null || categoria.equals("") || categoria.equals("Categoría")){
            throw new IllegalArgumentException("Debes seleccionar una");
        }
        int calificacion = publicacion.getCalificacion();
        if(calificacion<0 || calificacion>5){
            throw new IllegalArgumentException("La calificacion debe ser menor a cinco y mayor a 0");
        }
        if(publicacion.getExistencia_producto()<1){
            throw new IllegalArgumentException("La existencia debe ser mayor a 0");
        }
        String estado= publicacion.getEstado_publicacion();
        if(estado == null || !(estado.equals("Activa") || estado.equals("Inactiva"))){
            throw new IllegalArgumentException("El estado no puede ser diferente de activo o inactivo");
        }
        repositoryPublicacion.savePublication(publicacion);
    }
    public void deletePublication(Publicacion publicacion) throws SQLException{
        if(publicacion == null) {
            throw new IllegalArgumentException("La publicación no puede ser nula");
        }
        repositoryPublicacion.deletePublication(publicacion);
    }
    public List<Publicacion> getPublications(int id) throws SQLException{
        return repositoryPublicacion.getMyPublication(id);
    }
    public List<Publicacion> getPublicationCategories(String categoria) throws SQLException{
        if(categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe especificarse una categoría");
        }
        return repositoryPublicacion.getPublicationsByCategory(categoria);
    }
    public Publicacion getPublicationById(int id) throws SQLException{
        return repositoryPublicacion.getPublicationById(id);
    }
}
