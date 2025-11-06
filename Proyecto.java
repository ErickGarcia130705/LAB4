import java.util.ArrayList;
import java.util.List;

public class Proyecto {
    public String nombre;
    public String descripcion;
    public List<DatoBase> listaDatos;
    public List<Etiqueta> listaEtiquetas;

    public Proyecto() {
        this.nombre = "";
        this.descripcion = "";
        this.listaDatos = new ArrayList<>();
        this.listaEtiquetas = new ArrayList<>();
    }

    public void agregarDato(DatoBase dato) {
        listaDatos.add(dato);
    }

    public void agregarEtiqueta(Etiqueta etiqueta) {
        listaEtiquetas.add(etiqueta);
    }

    public List<DatoBase> getDatos() {
        return listaDatos;
    }

    public List<Etiqueta> getEtiquetas() {
        return listaEtiquetas;
    }
}