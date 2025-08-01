package Utilidades;

public class ErrorHandler {
    public static void mostrarError(String mensaje) {
        System.err.println("[ERROR] " + mensaje);
    }

    public static void mostrarAdvertencia(String mensaje) {
        System.out.println("[ADVERTENCIA] " + mensaje);
    }
}