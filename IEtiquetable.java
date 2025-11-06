import java.util.List;

public interface IEtiquetable {
    List<Etiqueta> getEtiquetas();
    void agregarEtiqueta(Etiqueta etiqueta);
    void removerEtiqueta(Etiqueta etiqueta);
}