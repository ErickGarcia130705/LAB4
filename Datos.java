public class Datos {
    public String titulo;
    public String tipo;
    public String contenido;
    public int idDato;

    public String mostrarResumen() {
        return contenido.length() > 30 ? contenido.substring(0, 30) + "..." : contenido;
    }
}
