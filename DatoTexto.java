public class DatoTexto extends DatoBase {
    private String contenido;
    
    public DatoTexto(String titulo, String contenido) {
        super(titulo);
        this.contenido = contenido;
    }
    
    @Override
    public String getTipo() {
        return "texto";
    }
    
    @Override
    public String getContenido() {
        return contenido;
    }
}