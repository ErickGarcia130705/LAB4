import java.util.ArrayList;
import java.util.List;

public class Etiqueta {
    public List<String> fragmentos;
    public String nombre;
    public String descripcion;
    public int idEtiqueta;

    public Etiqueta() {
        fragmentos = new ArrayList<>();
    }

    public void agregarFragmento(String texto) {
        fragmentos.add(texto);
    }

    public int contarFragmentos() {
        return fragmentos.size();
    }

    public void mostrarEtiqueta() {
        System.out.println("Etiqueta: " + nombre);
        for (String f : fragmentos) {
            System.out.println("- " + f);
        }
    }
}
