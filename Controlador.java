import java.util.ArrayList;
import java.util.List;

public class Controlador {
    private Proyecto proyectoActual;
    private Usuario usuarioActual;
    private int idAuto = 1;

    public Controlador() {
        proyectoActual = new Proyecto();
        proyectoActual.listaDatos = new ArrayList<DatoBase>();
        proyectoActual.listaEtiquetas = new ArrayList<Etiqueta>();
    }

    public boolean crearProyecto(String nombre, String desc, Usuario u) {
        if (nombre == null || nombre.trim().isEmpty() || u == null) {
            return false;
        }
        try {
            proyectoActual = new Proyecto();
            proyectoActual.listaDatos = new ArrayList<>();
            proyectoActual.listaEtiquetas = new ArrayList<>();
            proyectoActual.nombre = nombre;
            proyectoActual.descripcion = desc;
            usuarioActual = u;
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean cargarDato(String nombre, String tipo, String contenido) {
        if (proyectoActual == null || nombre == null || nombre.trim().isEmpty()) {
            return false;
        }
        try {
            DatoBase dato;
            switch(tipo.toLowerCase()) {
                case "imagen":
                    dato = new DatoImagen(nombre, contenido);
                    break;
                case "texto":
                default:
                    dato = new DatoTexto(nombre, contenido);
                    break;
            }
            dato.setId(idAuto++);
            proyectoActual.agregarDato(dato);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean crearEtiqueta(String nombre, String desc) {
        if (proyectoActual == null || nombre == null || nombre.trim().isEmpty()) {
            return false;
        }
        try {
            Etiqueta e = new Etiqueta();
            e.nombre = nombre;
            e.descripcion = desc != null ? desc : "";
            e.fragmentos = new ArrayList<>();
            e.idEtiqueta = idAuto++;
            proyectoActual.agregarEtiqueta(e);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean etiquetarTexto(int idEtiqueta, int idDato, String texto) {
        if (proyectoActual == null || texto == null || texto.trim().isEmpty()) {
            return false;
        }
        try {
            Etiqueta etiqueta = buscarEtiqueta(idEtiqueta);
            DatoBase dato = buscarDato(idDato);
            
            if (etiqueta != null && dato != null) {
                etiqueta.agregarFragmento(texto);
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public List<DatoBase> listarDatos() {
        return proyectoActual != null ? proyectoActual.getDatos() : new ArrayList<>();
    }

    public List<Etiqueta> listarEtiquetas() {
        return proyectoActual != null ? proyectoActual.getEtiquetas() : new ArrayList<>();
    }

    private Etiqueta buscarEtiqueta(int id) {
        if (proyectoActual == null) return null;
        return proyectoActual.getEtiquetas().stream()
            .filter(e -> e.idEtiqueta == id)
            .findFirst()
            .orElse(null);
    }

    private DatoBase buscarDato(int id) {
        if (proyectoActual == null) return null;
        return proyectoActual.getDatos().stream()
            .filter(d -> d.getId() == id)
            .findFirst()
            .orElse(null);
    }
}