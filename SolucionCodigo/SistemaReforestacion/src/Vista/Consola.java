package Vista;
public class Consola {
    public static void mostrarBienvenida() {
        System.out.println("Bienvenido al Sistema Loja Verde 2025");
    }

    public static void mostrarMenu() {
        System.out.println("1. Mostrar reporte general de proyectos");
        System.out.println("2. Mostrar reporte por voluntario");
        System.out.println("3. Salir");
    }

    public static void mostrarMenuAvanzado() {
        System.out.println("1. Mostrar reporte general de proyectos");
        System.out.println("2. Mostrar reporte por voluntario");
        System.out.println("3. Reporte por parroquia");
        System.out.println("4. Reporte por responsable");
        System.out.println("5. Reporte por tipo de proyecto");
        System.out.println("6. Reporte por grado de avance");
        System.out.println("7. Promedio de arboles por tipo de proyecto");
        System.out.println("8. Salir");
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
