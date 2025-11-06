public abstract class Usuario {
    protected String nombre;
    protected String id;
    
    public Usuario(String nombre, String id) {
        this.nombre = nombre;
        this.id = id;
    }
    
    public abstract boolean puedeCrearProyecto();
    public abstract boolean puedeEditarEtiquetas();
    
    public String getNombre() {
        return nombre;
    }
    
    public String getId() {
        return id;
    }
}