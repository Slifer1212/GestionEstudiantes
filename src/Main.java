import domain.model.Docente;
import domain.exceptions.ValidationException;
import service.interfaces.*;
import service.impl.*;
import controller.*;
import utils.ConsoleUtils;

import java.util.Scanner;


public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            Docente docenteActual = inicializarSistema();
            ejecutarMenuPrincipal(docenteActual);
        } catch (Exception e) {
            ConsoleUtils.imprimirError("Error crítico: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }

    /**
     * Inicializa el sistema y crea el docente con reintentos ante errores de validación.
     */
    private static Docente inicializarSistema() {
        ConsoleUtils.limpiarPantalla();
        ConsoleUtils.imprimirEncabezado("SISTEMA DE GESTIÓN DE ESTUDIANTES");

        System.out.println("Bienvenido al Sistema de Gestión de Estudiantes");

        while (true) {
            try {
                System.out.println("Por favor, ingrese sus datos:\n");

                System.out.print("Identificación: ");
                String id = scanner.nextLine();

                System.out.print("Nombre: ");
                String nombre = scanner.nextLine();

                System.out.print("Apellido: ");
                String apellido = scanner.nextLine();

                System.out.print("Email: ");
                String email = scanner.nextLine();

                System.out.print("Departamento: ");
                String departamento = scanner.nextLine();

                Docente docente = new Docente(id, nombre, apellido, email, departamento);

                ConsoleUtils.imprimirExito("Sesión iniciada correctamente");
                ConsoleUtils.imprimirInfo("Docente: " + docente.getNombreCompleto());
                ConsoleUtils.pausar();

                return docente;
            } catch (ValidationException e) {
                ConsoleUtils.imprimirError(e.getMessage());
                ConsoleUtils.imprimirAdvertencia("Por favor, intente nuevamente.\n");
            }
        }
    }

    /**
     * Ejecuta el menú principal del sistema.
     */
    private static void ejecutarMenuPrincipal(Docente docenteActual) {
        IEstudianteService estudianteService = new EstudianteService();
        ICalificacionService calificacionService = new CalificacionService();
        IReporteService reporteService = new ReporteService();

        AsignaturaController asignaturaCtrl = new AsignaturaController(scanner, docenteActual, reporteService);
        GrupoController grupoCtrl = new GrupoController(scanner, docenteActual, reporteService);
        EstudianteController estudianteCtrl = new EstudianteController(scanner, docenteActual, estudianteService);
        CalificacionController calificacionCtrl = new CalificacionController(scanner, docenteActual, calificacionService);
        ReporteController reporteCtrl = new ReporteController(scanner, docenteActual, reporteService);

        boolean continuar = true;

        while (continuar) {
            try {
                mostrarMenuPrincipal(docenteActual);
                int opcion = MenuUtils.leerOpcionMenu(scanner, 1, 6);

                switch (opcion) {
                    case 1:
                        asignaturaCtrl.gestionar();
                        break;
                    case 2:
                        grupoCtrl.gestionar();
                        break;
                    case 3:
                        estudianteCtrl.gestionar();
                        break;
                    case 4:
                        calificacionCtrl.gestionar();
                        break;
                    case 5:
                        reporteCtrl.gestionar();
                        break;
                    case 6:
                        continuar = confirmarSalida();
                        break;
                }
            } catch (Exception e) {
                ConsoleUtils.imprimirError(e.getMessage());
                ConsoleUtils.pausar();
            }
        }

        ConsoleUtils.imprimirExito("¡Hasta pronto!");
    }

    /**
     * Muestra el menú principal.
     */
    private static void mostrarMenuPrincipal(Docente docenteActual) {
        ConsoleUtils.limpiarPantalla();
        ConsoleUtils.imprimirEncabezado("MENÚ PRINCIPAL");

        System.out.println("Docente: " + docenteActual.getNombreCompleto());
        System.out.println("Asignaturas: " + docenteActual.getCantidadAsignaturas() +
                         " | Grupos: " + docenteActual.getTotalGrupos() +
                         " | Estudiantes: " + docenteActual.getTotalEstudiantes());
        ConsoleUtils.imprimirSeparador();

        System.out.println("\n1. Gestionar Asignaturas");
        System.out.println("2. Gestionar Grupos");
        System.out.println("3. Gestionar Estudiantes");
        System.out.println("4. Registrar Calificaciones");
        System.out.println("5. Generar Reportes");
        System.out.println("6. Salir");
        System.out.print("\nSeleccione una opción: ");
    }

    /**
     * Confirma si el usuario desea salir del sistema.
     *
     * @return false si desea salir, true si desea continuar
     */
    private static boolean confirmarSalida() {
        System.out.print("\n¿Está seguro que desea salir? (S/N): ");
        String respuesta = scanner.nextLine();
        return !respuesta.equalsIgnoreCase("S");
    }
}
