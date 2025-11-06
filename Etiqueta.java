import java.util.ArrayList;
import java.util.List;

public class Etiqueta {
    public int idEtiqueta;
    public String nombre;
    public String descripcion;
    protected List<TextoEtiquetado> fragmentos;

    public Etiqueta() {
        this.fragmentos = new ArrayList<>();
    }

    public void agregarFragmento(String texto) {
        if (fragmentos == null) {
            fragmentos = new ArrayList<>();
        }
        fragmentos.add(new TextoEtiquetado(texto));
    }

    public List<TextoEtiquetado> getFragmentos() {
        return fragmentos;
    }

    public int contarFragmentos() {
        return fragmentos != null ? fragmentos.size() : 0;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}