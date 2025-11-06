public class Asistente extends Usuario {
    public Asistente(String nombre, String id) {
        super(nombre, id);
    }
    
    @Override
    public boolean puedeCrearProyecto() {
        return false;
    }
    
    @Override
    public boolean puedeEditarEtiquetas() {
        return true;
    }
}