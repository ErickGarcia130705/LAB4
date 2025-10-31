import java.util.ArrayList;
import java.util.List;

public class Proyecto {
    public List<Datos> listaDatos;
    public List<Etiqueta> listaEtiquetas;

    public Proyecto() {
        listaDatos = new ArrayList<>();
        listaEtiquetas = new ArrayList<>();
    }

    public void agregarDato(Datos d) {
        listaDatos.add(d);
    }

    public void agregarEtiqueta(Etiqueta e) {
        listaEtiquetas.add(e);
    }

    public List<Datos> getDatos() {
        return listaDatos;
    }

    public List<Etiqueta> getEtiquetas() {
        return listaEtiquetas;
    }
}
