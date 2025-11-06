import java.awt.*;
import javax.swing.*;

public class LoginGUI extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private ControladorLogin controladorLogin;
    private JButton btnLogin;
    private JButton btnRegistro;

    public LoginGUI() {
        controladorLogin = new ControladorLogin();
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle("Inicio de Sesión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 200);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
    }

    private void inicializarComponentes() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Usuario
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Usuario:"), gbc);

        txtUsuario = new JTextField(15);
        gbc.gridx = 1;
        gbc.gridy = 0;
        add(txtUsuario, gbc);

        // Contraseña
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Contraseña:"), gbc);

        txtPassword = new JPasswordField(15);
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(txtPassword, gbc);

        // Botón de inicio de sesión
        btnLogin = new JButton("Iniciar Sesión");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        add(btnLogin, gbc);

        // Botón de registro
        btnRegistro = new JButton("Registrarse");
        gbc.gridy = 3;
        add(btnRegistro, gbc);

        // Eventos
        btnLogin.addActionListener(e -> iniciarSesion());
        btnRegistro.addActionListener(e -> mostrarRegistro());
    }

    private void iniciarSesion() {
        String usuario = txtUsuario.getText();
        String password = new String(txtPassword.getPassword());

        Usuario usuarioValidado = controladorLogin.validarUsuario(usuario, password);
        if (usuarioValidado != null) {
            JOptionPane.showMessageDialog(this, "Bienvenido " + usuario);
            this.dispose();
            
            // Iniciar la aplicación principal
            Controlador controlador = new Controlador();
            controlador.crearProyecto("Proyecto Antropología", "Descripción", usuarioValidado);
            
            SwingUtilities.invokeLater(() -> {
                GUI gui = new GUI(controlador);
                gui.setVisible(true);
            });
        } else {
            JOptionPane.showMessageDialog(this, 
                "Usuario o contraseña incorrectos", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarRegistro() {
        String usuario = JOptionPane.showInputDialog(this, "Ingrese nuevo usuario:");
        if (usuario != null && !usuario.trim().isEmpty()) {
            String password = JOptionPane.showInputDialog(this, "Ingrese contraseña:");
            if (password != null && !password.trim().isEmpty()) {
                controladorLogin.registrarUsuario(usuario, password);
                JOptionPane.showMessageDialog(this, "Usuario registrado exitosamente");
            }
        }
    }
}