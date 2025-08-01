
import java.util.Scanner;
import Modelo.*;
import Persistencia.*;
import Utilidades.*;
import Controlador.SistemaReforestacion;

public class Ejecutor {
    public static void main(String[] args) {
        ConexionBD.conectar();

        ProyectoDAO proyectoDAO = new ProyectoDAO();
        VoluntarioDAO voluntarioDAO = new VoluntarioDAO();
        JornadaDAO jornadaDAO = new JornadaDAO();
        SistemaReforestacion sistema = new SistemaReforestacion();

        // Ejemplo de registro con validación
        sistema.agregarProyecto(new ProyectoForestalProtegido("Reverdecer Centro", "Centro", "Juan Perez", 1000, 30, 5.0));
        sistema.agregarProyecto(new ProyectoUrbano("Verde Urbano", "El Valle", "Maria Lopez", 500, 20, 10));
        sistema.agregarProyecto(new ProyectoRibereno("Ribera Viva", "San Pedro", "Carlos Ruiz", 800, 25, 2));
        sistema.agregarProyecto(new ProyectoRuralAgricola("Agro Verde", "Vilcabamba", "Ana Torres", 1200, 40, 8.5, "Pedro Sanchez"));
        sistema.agregarVoluntario(new Voluntario("Carlos"));
        sistema.agregarVoluntario(new Voluntario("Ana"));

        String ruta = "jornadas.csv";
        java.io.File archivo = new java.io.File(ruta);
        if (!archivo.exists()) {
            Utilidades.ErrorHandler.mostrarAdvertencia("No se encontró el archivo 'jornadas.csv'. Puedes crearlo para importar jornadas. El sistema seguirá funcionando sin importar datos.");
        } else {
            LectorCSV.importarDesdeArchivo(ruta, jornadaDAO, proyectoDAO, voluntarioDAO, sistema);
        }

        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        while (!salir) {
            Vista.Consola.mostrarMenuAvanzado();
            System.out.print("Seleccione una opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1 -> sistema.mostrarReporteGeneral();
                case 2 -> sistema.mostrarReportePorVoluntario();
                case 3 -> {
                    System.out.print("Ingrese parroquia: ");
                    String parroquia = sc.nextLine();
                    sistema.mostrarReportePorParroquia(parroquia);
                }
                case 4 -> {
                    System.out.print("Ingrese responsable: ");
                    String responsable = sc.nextLine();
                    sistema.mostrarReportePorResponsable(responsable);
                }
                case 5 -> {
                    System.out.println("Tipos: 1. ForestalProtegido 2. Urbano 3. Ribereno 4. RuralAgricola");
                    int tipo = sc.nextInt();
                    Class<?> clase = null;
                    switch (tipo) {
                        case 1: clase = ProyectoForestalProtegido.class; break;
                        case 2: clase = ProyectoUrbano.class; break;
                        case 3: clase = ProyectoRibereno.class; break;
                        case 4: clase = ProyectoRuralAgricola.class; break;
                        default: System.out.println("Tipo inválido"); continue;
                    }
                    sistema.mostrarReportePorTipo(clase);
                }
                case 6 -> {
                    System.out.print("Ingrese porcentaje mínimo de avance: ");
                    double porcentaje = sc.nextDouble();
                    sistema.mostrarReportePorAvance(porcentaje);
                }
                case 7 -> {
                    System.out.println("Tipos: 1. ForestalProtegido 2. Urbano 3. Ribereno 4. RuralAgricola");
                    int tipoProm = sc.nextInt();
                    Class<?> claseProm = null;
                    switch (tipoProm) {
                        case 1 -> claseProm = ProyectoForestalProtegido.class;
                        case 2 -> claseProm = ProyectoUrbano.class;
                        case 3 -> claseProm = ProyectoRibereno.class;
                        case 4 -> claseProm = ProyectoRuralAgricola.class;
                        default -> {
                            System.out.println("Tipo inválido"); continue;
                    }
                    }
                    sistema.mostrarPromedioArbolesPorTipo(claseProm);
                }
                case 8 -> salir = true;
                default -> System.out.println("Opción inválida");
            }
        }
        sc.close();
    }
}
