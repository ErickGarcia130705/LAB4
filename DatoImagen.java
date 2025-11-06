public class DatoImagen extends DatoBase {
    private String rutaImagen;
    
    public DatoImagen(String titulo, String rutaImagen) {
        super(titulo);
        this.rutaImagen = rutaImagen;
    }
    
    @Override
    public String getTipo() {
        return "imagen";
    }
    
    @Override
    public String getContenido() {
        return "Imagen en: " + rutaImagen;
    }
}