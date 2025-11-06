public abstract class DatoBase {
    protected int idDato;
    protected String titulo;
    
    public DatoBase(String titulo) {
        this.titulo = titulo;
    }
    
    public abstract String getTipo();
    public abstract String getContenido();
    
    public void setId(int id) {
        this.idDato = id;
    }
    
    public int getId() {
        return idDato;
    }
    
    public String getTitulo() {
        return titulo;
    }
}