import java.awt.*;
import java.util.List;
import javax.swing.*;

public class GUI extends JFrame {
    private Controlador controlador;
    private JTextField nombreProyectoField, descProyectoField;
    private JTextField nombreDatoField, tipoDatoField, contenidoDatoField;
    private JTextField nombreEtiquetaField, descEtiquetaField;
    private JTextField idEtiquetaField, idDatoField, textoEtiquetadoField;
    private JTextArea resultadosArea;

    public GUI(Controlador controlador) {
        this.controlador = controlador;
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        setTitle("Sistema de Gestión de Proyectos");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Inicializar todos los componentes
        initComponents();
        
        // Centrar la ventana
        setLocationRelativeTo(null);
        
        // Agregar un manejador de excepciones global para eventos
        Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> {
            JOptionPane.showMessageDialog(this,
                "Error: " + throwable.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
            throwable.printStackTrace();
        });
    }

    private void initComponents() {
        // Panel principal con espaciado
        JPanel mainPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Inicializar campos de texto
        nombreProyectoField = new JTextField(20);
        descProyectoField = new JTextField(20);
        nombreDatoField = new JTextField(20);
        tipoDatoField = new JTextField(20);
        contenidoDatoField = new JTextField(20);
        nombreEtiquetaField = new JTextField(20);
        descEtiquetaField = new JTextField(20);
        idEtiquetaField = new JTextField(20);
        idDatoField = new JTextField(20);
        textoEtiquetadoField = new JTextField(20);
        
        // Área de resultados
        resultadosArea = new JTextArea();
        resultadosArea.setEditable(false);
        resultadosArea.setLineWrap(true);
        resultadosArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(resultadosArea);
        scrollPane.setPreferredSize(new Dimension(600, 200));
        
        // Agregar paneles al panel principal
        mainPanel.add(crearPanelProyecto());
        mainPanel.add(crearPanelDatos());
        mainPanel.add(crearPanelEtiquetas());
        mainPanel.add(crearPanelEtiquetar());
        
        // Agregar componentes al frame
        add(mainPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);
        
        // Validar componentes
        validate();
    }

    private String formatearListaDatos(List<Datos> datos) {
        StringBuilder sb = new StringBuilder("=== DATOS EN EL PROYECTO ===\n");
        for (Datos d : datos) {
            sb.append(String.format("ID: %d | Título: %s | Tipo: %s\n", 
                d.idDato, d.titulo, d.tipo));
        }
        return sb.toString();
    }

    private String formatearListaEtiquetas(List<Etiqueta> etiquetas) {
        StringBuilder sb = new StringBuilder("=== ETIQUETAS DEL PROYECTO ===\n");
        for (Etiqueta e : etiquetas) {
            sb.append(String.format("ID: %d | Nombre: %s | Fragmentos: %d\n", 
                e.idEtiqueta, e.nombre, e.contarFragmentos()));
        }
        return sb.toString();
    }

    private JPanel crearPanelProyecto() {
        JPanel panel = new JPanel(new GridLayout(3, 2));
        panel.setBorder(BorderFactory.createTitledBorder("Crear Proyecto"));
        
        panel.add(new JLabel("Nombre:"));
        panel.add(nombreProyectoField);
        panel.add(new JLabel("Descripción:"));
        panel.add(descProyectoField);
        
        JButton crearBtn = new JButton("Crear Proyecto");
        crearBtn.addActionListener(e -> {
            controlador.crearProyecto(
                nombreProyectoField.getText(),
                descProyectoField.getText(),
                new Investigador(nombreProyectoField.getText(), "1")
            );
            actualizarResultados();
        });
        panel.add(crearBtn);
        
        return panel;
    }

    private JPanel crearPanelDatos() {
        JPanel panel = new JPanel(new GridLayout(4, 2));
        panel.setBorder(BorderFactory.createTitledBorder("Cargar Datos"));
        
        panel.add(new JLabel("Nombre:"));
        panel.add(nombreDatoField);
        panel.add(new JLabel("Tipo:"));
        panel.add(tipoDatoField);
        panel.add(new JLabel("Contenido:"));
        panel.add(contenidoDatoField);
        
        JButton cargarBtn = new JButton("Cargar Dato");
        cargarBtn.addActionListener(e -> {
            controlador.cargarDato(
                nombreDatoField.getText(),
                tipoDatoField.getText(),
                contenidoDatoField.getText()
            );
            actualizarResultados();
        });
        panel.add(cargarBtn);
        
        return panel;
    }

    private JPanel crearPanelEtiquetas() {
        JPanel panel = new JPanel(new GridLayout(3, 2));
        panel.setBorder(BorderFactory.createTitledBorder("Crear Etiqueta"));
        
        panel.add(new JLabel("Nombre:"));
        panel.add(nombreEtiquetaField);
        panel.add(new JLabel("Descripción:"));
        panel.add(descEtiquetaField);
        
        JButton crearBtn = new JButton("Crear Etiqueta");
        crearBtn.addActionListener(e -> {
            controlador.crearEtiqueta(
                nombreEtiquetaField.getText(),
                descEtiquetaField.getText()
            );
            actualizarResultados();
        });
        panel.add(crearBtn);
        
        return panel;
    }

    private JPanel crearPanelEtiquetar() {
        JPanel panel = new JPanel(new GridLayout(4, 2));
        panel.setBorder(BorderFactory.createTitledBorder("Etiquetar Texto"));
        
        panel.add(new JLabel("ID Etiqueta:"));
        panel.add(idEtiquetaField);
        panel.add(new JLabel("ID Dato:"));
        panel.add(idDatoField);
        panel.add(new JLabel("Texto:"));
        panel.add(textoEtiquetadoField);
        
        JButton etiquetarBtn = new JButton("Etiquetar");
        etiquetarBtn.addActionListener(e -> {
            try {
                controlador.etiquetarTexto(
                    Integer.parseInt(idEtiquetaField.getText()),
                    Integer.parseInt(idDatoField.getText()),
                    textoEtiquetadoField.getText()
                );
                actualizarResultados();
            } catch (NumberFormatException ex) {
                resultadosArea.append("Error: Los IDs deben ser números\n");
            }
        });
        panel.add(etiquetarBtn);
        
        return panel;
    }

    private void actualizarResultados() {
        resultadosArea.setText("");
        
        // Muestra los datos actuales
        resultadosArea.append("=== DATOS CARGADOS ===\n");
        List<DatoBase> datos = controlador.listarDatos();
        if (datos.isEmpty()) {
            resultadosArea.append("No hay datos cargados\n");
        } else {
            for (DatoBase d : datos) {
                resultadosArea.append(String.format("ID: %d | Título: %s | Tipo: %s\n", 
                    d.getId(), d.getTitulo(), d.getTipo()));
            }
        }
        
        // Muestra las etiquetas y sus textos
        resultadosArea.append("\n=== ETIQUETAS Y TEXTOS ===\n");
        List<Etiqueta> etiquetas = controlador.listarEtiquetas();
        if (etiquetas.isEmpty()) {
            resultadosArea.append("No hay etiquetas creadas\n");
        } else {
            for (Etiqueta e : etiquetas) {
                resultadosArea.append(String.format("\nEtiqueta: %s (ID: %d)\n", 
                    e.nombre, e.idEtiqueta));
                resultadosArea.append("Descripción: " + e.descripcion + "\n");
                resultadosArea.append("Textos etiquetados:\n");
                if (e.getFragmentos().isEmpty()) {
                    resultadosArea.append("  - Sin textos etiquetados\n");
                } else {
                    for (TextoEtiquetado t : e.getFragmentos()) {
                        resultadosArea.append(String.format("  - [%s] %s\n", 
                            t.getFechaFormateada(), t.getTexto()));
                    }
                }
                resultadosArea.append("-----------------\n");
            }
        }

        // Limpia los campos de texto
        limpiarCampos();
    }

    private void limpiarCampos() {
        nombreProyectoField.setText("");
        descProyectoField.setText("");
        nombreDatoField.setText("");
        tipoDatoField.setText("");
        contenidoDatoField.setText("");
        nombreEtiquetaField.setText("");
        descEtiquetaField.setText("");
        idEtiquetaField.setText("");
        idDatoField.setText("");
        textoEtiquetadoField.setText("");
    }
}