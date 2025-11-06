import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        try {
            Controlador controlador = new Controlador();
            Usuario usuario = new Investigador("Default", "1");
            controlador.crearProyecto("Proyecto Antropología", "Descripción", usuario);
            
            SwingUtilities.invokeLater(() -> {
                try {
                    GUI gui = new GUI(controlador); 
                    gui.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(null,
                        "Error al iniciar la aplicación: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }
}