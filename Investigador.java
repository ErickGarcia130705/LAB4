public class Investigador extends Usuario {
    public Investigador(String nombre, String id) {
        super(nombre, id);
    }
    
    @Override
    public boolean puedeCrearProyecto() {
        return true;
    }
    
    @Override
    public boolean puedeEditarEtiquetas() {
        return true;
    }
}