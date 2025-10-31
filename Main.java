public class Main {
    public static void main(String[] args) {
        Controlador controlador = new Controlador();
        Interfaz interfaz = new Interfaz(controlador);
        interfaz.iniciar();
    }
}
