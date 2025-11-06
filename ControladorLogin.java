import java.util.ArrayList;
import java.util.List;

public class ControladorLogin {
    private List<Usuario> usuarios;

    public ControladorLogin() {
        usuarios = new ArrayList<>();
        // Agregamos algunos usuarios de prueba
        usuarios.add(new Investigador("admin", "admin123"));
        usuarios.add(new Investigador("user1", "pass123"));
    }

    public Usuario validarUsuario(String nombre, String password) {
        return usuarios.stream()
                .filter(u -> u.getNombre().equals(nombre) && u.getPassword().equals(password))
                .findFirst()
                .orElse(null);
    }

    public void registrarUsuario(String nombre, String password) {
        if (!existeUsuario(nombre)) {
            usuarios.add(new Investigador(nombre, password));
        }
    }

    private boolean existeUsuario(String nombre) {
        return usuarios.stream()
                .anyMatch(u -> u.getNombre().equals(nombre));
    }
}