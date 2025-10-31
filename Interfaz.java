import java.util.List;
import java.util.Scanner;

public class Interfaz {

    private Controlador controlador;
    private Scanner scanner;

    public Interfaz(Controlador controlador) {
        this.controlador = controlador;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        System.out.println("=== SISTEMA DE ANALISIS CUALITATIVO ===");
        Usuario u = new Usuario(1, 24402, "Erick", "gar24402@uvg.edu.gt", "Investigador");
        controlador.crearProyecto("Proyecto Antropologia", "Analisis de entrevistas", u);

        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            int opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1 -> opcionCargarDato();
                case 2 -> opcionCrearEtiqueta();
                case 3 -> opcionEtiquetarTexto();
                case 4 -> opcionListarDatos();
                case 5 -> opcionListarEtiquetas();
                case 0 -> {
                    salir = true;
                    System.out.println("Saliendo...");
                }
                default -> System.out.println("Opción no válida.");
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("\n--- MENÚ ---");
        System.out.println("1. Cargar dato (entrevista/documento)");
        System.out.println("2. Crear etiqueta");
        System.out.println("3. Etiquetar texto");
        System.out.println("4. Listar datos");
        System.out.println("5. Listar etiquetas");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private void opcionCargarDato() {
        System.out.print("Título del dato: ");
        String titulo = scanner.nextLine();
        System.out.print("Tipo (entrevista, transcripcion, nota): ");
        String tipo = scanner.nextLine();
        System.out.print("Contenido del dato: ");
        String contenido = scanner.nextLine();

        controlador.cargarDato(titulo, tipo, contenido);
        System.out.println("Dato cargado.");
    }

    private void opcionCrearEtiqueta() {
        System.out.print("Nombre de la etiqueta: ");
        String nombre = scanner.nextLine();
        System.out.print("Descripción: ");
        String desc = scanner.nextLine();

        controlador.crearEtiqueta(nombre, desc);
        System.out.println("Etiqueta creada.");
    }

    private void opcionEtiquetarTexto() {
        System.out.print("ID de la etiqueta a usar: ");
        int idEtiqueta = Integer.parseInt(scanner.nextLine());
        System.out.print("ID del dato donde está el texto: ");
        int idDato = Integer.parseInt(scanner.nextLine());
        System.out.print("Texto a guardar en la etiqueta: ");
        String texto = scanner.nextLine();

        controlador.etiquetarTexto(idEtiqueta, idDato, texto);
        System.out.println("Texto etiquetado.");
    }

    private void opcionListarDatos() {
        List<Datos> datos = controlador.listarDatos();
        System.out.println("=== DATOS EN EL PROYECTO ===");
        for (Datos d : datos) {
            System.out.println("ID: " + d.idDato + " | Título: " + d.titulo + " | Tipo: " + d.tipo);
        }
    }

    private void opcionListarEtiquetas() {
        List<Etiqueta> etiquetas = controlador.listarEtiquetas();
        System.out.println("=== ETIQUETAS DEL PROYECTO ===");
        for (Etiqueta e : etiquetas) {
            System.out.println("ID: " + e.idEtiqueta + " | Nombre: " + e.nombre + " | Fragmentos: " + e.contarFragmentos());
        }
    }
}