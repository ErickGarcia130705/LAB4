public class Usuario {
    public int idUsuario;
    public int carnet;
    public String nombre;
    public String correo;
    public String rol;

    public Usuario(int idUsuario, int carnet, String nombre, String correo, String rol) {
        this.idUsuario = idUsuario;
        this.carnet = carnet;
        this.nombre = nombre;
        this.correo = correo;
        this.rol = rol;
    }
}
