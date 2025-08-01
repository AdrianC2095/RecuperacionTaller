package Utilidades;
import Modelo.Jornada;
import Modelo.Proyecto;
import Modelo.Voluntario;
import Persistencia.JornadaDAO;
import Persistencia.ProyectoDAO;
import Persistencia.VoluntarioDAO;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LectorCSV {

    public static void importarDesdeArchivo(
        String rutaArchivo,
        JornadaDAO jornadaDAO,
        ProyectoDAO proyectoDAO,
        VoluntarioDAO voluntarioDAO,
        Controlador.SistemaReforestacion sistema
    ) {
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            br.readLine(); // Saltar encabezado

            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length < 3) {
                    Utilidades.ErrorHandler.mostrarError("Linea incompleta: " + linea);
                    continue;
                }
                String nombreProyecto = partes[0].trim();
                String nombreVoluntario = partes[1].trim();
                int cantidad;
                try {
                    cantidad = Integer.parseInt(partes[2].trim());
                } catch (NumberFormatException e) {
                    Utilidades.ErrorHandler.mostrarError("Cantidad invalida: " + partes[2]);
                    continue;
                }

                Proyecto proyecto = buscarProyecto(nombreProyecto, proyectoDAO);
                Voluntario voluntario = buscarVoluntario(nombreVoluntario, voluntarioDAO);

                if (proyecto == null) {
                    Utilidades.ErrorHandler.mostrarError("Proyecto no encontrado: " + nombreProyecto);
                    continue;
                }
                if (voluntario == null) {
                    Utilidades.ErrorHandler.mostrarError("Voluntario no encontrado: " + nombreVoluntario);
                    continue;
                }
                if (!Validador.esCantidadValida(cantidad)) {
                    Utilidades.ErrorHandler.mostrarError("Cantidad invalida: " + cantidad);
                    continue;
                }
                Jornada jornada = new Jornada(proyecto, voluntario, cantidad);
                jornadaDAO.guardar(jornada);
            }
        } catch (IOException e) {
            Utilidades.ErrorHandler.mostrarError("Error al leer el archivo: " + e.getMessage());
        }
    }

    private static Proyecto buscarProyecto(String nombre, ProyectoDAO dao) {
        for (Proyecto p : dao.obtenerTodos()) {
            if (p.nombre.equalsIgnoreCase(nombre)) return p;
        }
        return null;
    }

    private static Voluntario buscarVoluntario(String nombre, VoluntarioDAO dao) {
        for (Voluntario v : dao.obtenerTodos()) {
            if (v.nombre.equalsIgnoreCase(nombre)) return v;
        }
        return null;
    }
}