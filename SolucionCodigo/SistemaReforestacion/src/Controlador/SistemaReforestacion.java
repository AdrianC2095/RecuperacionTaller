package Controlador;
import Modelo.Jornada;
import Modelo.Proyecto;
import Modelo.Voluntario;
import java.util.ArrayList;
import Utilidades.ErrorHandler;

public class SistemaReforestacion {
    public ArrayList<Proyecto> proyectos;
    public ArrayList<Voluntario> voluntarios;

    public SistemaReforestacion() {
        proyectos = new ArrayList<>();
        voluntarios = new ArrayList<>();
    }

    public boolean agregarProyecto(Proyecto p) {
        if (buscarProyecto(p.nombre) != null) {
            Utilidades.ErrorHandler.mostrarError("Proyecto duplicado: " + p.nombre);
            return false;
        }
        proyectos.add(p);
        return true;
    }

    public boolean agregarVoluntario(Voluntario v) {
        if (buscarVoluntario(v.nombre) != null) {
            Utilidades.ErrorHandler.mostrarError("Voluntario duplicado: " + v.nombre);
            return false;
        }
        voluntarios.add(v);
        return true;
    }

    public Voluntario buscarVoluntario(String nombre) {
        for (Voluntario v : voluntarios) {
            if (v.nombre.equals(nombre)) {
                return v;
            }
        }
        return null;
    }

    public Proyecto buscarProyecto(String nombre) {
        for (Proyecto p : proyectos) {
            if (p.nombre.equals(nombre)) {
                return p;
            }
        }
        return null;
    }

    public void registrarJornada(String nombreProyecto, String nombreVoluntario, int arboles) {
        Proyecto p = buscarProyecto(nombreProyecto);
        Voluntario v = buscarVoluntario(nombreVoluntario);

        if (p != null && v != null) {
            new Jornada(p, v, arboles);
        } else {
            System.out.println("Error: Proyecto o voluntario no encontrado.");
        }
    }

    public void mostrarReporteGeneral() {
        for (Proyecto p : proyectos) {
            p.mostrarDetalles();
            System.out.println("Avance: " + String.format("%.2f", p.calcularAvance()) + "%");
            System.out.println("Responsable: " + p.responsable);
            System.out.println("Parroquia: " + p.parroquia);
            System.out.println("-----------------------------");
        }
    }

    public void mostrarReportePorVoluntario() {
        for (Voluntario v : voluntarios) {
            System.out.println("Voluntario: " + v.nombre);
            System.out.println("Total árboles sembrados: " + v.totalArbolesSembrados());
            System.out.println("-----------------------------");
        }
    }

    // Reporte por parroquia
    public void mostrarReportePorParroquia(String parroquia) {
        for (Proyecto p : proyectos) {
            if (p.parroquia.equalsIgnoreCase(parroquia)) {
                p.mostrarDetalles();
                System.out.println("Avance: " + String.format("%.2f", p.calcularAvance()) + "%");
                System.out.println("Responsable: " + p.responsable);
                System.out.println("-----------------------------");
            }
        }
    }

    // Reporte por responsable
    public void mostrarReportePorResponsable(String responsable) {
        for (Proyecto p : proyectos) {
            if (p.responsable.equalsIgnoreCase(responsable)) {
                p.mostrarDetalles();
                System.out.println("Avance: " + String.format("%.2f", p.calcularAvance()) + "%");
                System.out.println("Parroquia: " + p.parroquia);
                System.out.println("-----------------------------");
            }
        }
    }

    // Reporte por tipo de proyecto
    public void mostrarReportePorTipo(Class<?> tipo) {
        for (Proyecto p : proyectos) {
            if (p.getClass().equals(tipo)) {
                p.mostrarDetalles();
                System.out.println("Avance: " + String.format("%.2f", p.calcularAvance()) + "%");
                System.out.println("Responsable: " + p.responsable);
                System.out.println("Parroquia: " + p.parroquia);
                System.out.println("-----------------------------");
            }
        }
    }

    // Reporte por grado de avance (mayor o igual al porcentaje dado)
    public void mostrarReportePorAvance(double porcentaje) {
        for (Proyecto p : proyectos) {
            if (p.calcularAvance() >= porcentaje) {
                p.mostrarDetalles();
                System.out.println("Avance: " + String.format("%.2f", p.calcularAvance()) + "%");
                System.out.println("Responsable: " + p.responsable);
                System.out.println("Parroquia: " + p.parroquia);
                System.out.println("-----------------------------");
            }
        }
    }

    // Promedio de árboles sembrados por tipo de proyecto
    public void mostrarPromedioArbolesPorTipo(Class<?> tipo) {
        int total = 0;
        int cuenta = 0;
        for (Proyecto p : proyectos) {
            if (p.getClass().equals(tipo)) {
                total += p.arbolesSembrados;
                cuenta++;
            }
        }
        if (cuenta > 0) {
            System.out.println("Promedio de árboles sembrados para " + tipo.getSimpleName() + ": " + (total / (double)cuenta));
        } else {
            System.out.println("No hay proyectos de tipo " + tipo.getSimpleName());
        }
    }
}
