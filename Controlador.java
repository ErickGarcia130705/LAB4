import java.util.ArrayList;
import java.util.List;

public class Controlador {
    private Proyecto proyectoActual;
    private Usuario usuarioActual;
    private int idAuto = 1;

    public void crearProyecto(String nombre, String desc, Usuario u) {
        proyectoActual = new Proyecto();
        proyectoActual.listaDatos = new ArrayList<>();
        proyectoActual.listaEtiquetas = new ArrayList<>();
        usuarioActual = u;
    }

    public void cargarDato(String nombre, String tipo, String contenido) {
        Datos d = new Datos();
        d.titulo = nombre;
        d.tipo = tipo;
        d.contenido = contenido;
        d.idDato = idAuto++;
        proyectoActual.agregarDato(d);
    }

    public void crearEtiqueta(String nombre, String desc) {
        Etiqueta e = new Etiqueta();
        e.nombre = nombre;
        e.descripcion = desc;
        e.fragmentos = new ArrayList<>();
        e.idEtiqueta = idAuto++;
        proyectoActual.agregarEtiqueta(e);
    }

    public void etiquetarTexto(int idEtiqueta, int idDato, String texto) {
        for (Etiqueta e : proyectoActual.getEtiquetas()) {
            if (e.idEtiqueta == idEtiqueta) {
                e.agregarFragmento(texto);
            }
        }
    }

    public List<Datos> listarDatos() {
        return proyectoActual.getDatos();
    }

    public List<Etiqueta> listarEtiquetas() {
        return proyectoActual.getEtiquetas();
    }
}
