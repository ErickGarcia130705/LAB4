import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TextoEtiquetado {
    private String texto;
    private LocalDateTime fecha;
    
    public TextoEtiquetado(String texto) {
        this.texto = texto;
        this.fecha = LocalDateTime.now();
    }
    
    public String getTexto() {
        return texto;
    }
    
    public String getFechaFormateada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return fecha.format(formatter);
    }
}