package controller;

import domain.model.Asignatura;
import domain.model.Docente;
import domain.model.Grupo;
import service.interfaces.IReporteService;
import utils.ConsoleUtils;

import java.util.Scanner;

/**
 * Controlador para la generación de reportes.
 */
public class ReporteController {

    private final Scanner scanner;
    private final Docente docente;
    private final IReporteService reporteService;

    public ReporteController(Scanner scanner, Docente docente, IReporteService reporteService) {
        this.scanner = scanner;
        this.docente = docente;
        this.reporteService = reporteService;
    }

    /**
     * Menú de generación de reportes.
     */
    public void gestionar() {
        boolean continuar = true;

        while (continuar) {
            ConsoleUtils.limpiarPantalla();
            ConsoleUtils.imprimirEncabezado("GENERACIÓN DE REPORTES");

            System.out.println("1. Reporte de grupo");
            System.out.println("2. Listado de calificaciones");
            System.out.println("3. Estadísticas de grupo");
            System.out.println("4. Reporte de asignatura");
            System.out.println("5. Volver al menú principal");
            System.out.print("\nSeleccione una opción: ");

            int opcion = MenuUtils.leerOpcionMenu(scanner, 1, 5);

            switch (opcion) {
                case 1:
                    mostrarReporteGrupo();
                    break;
                case 2:
                    mostrarListadoCalificaciones();
                    break;
                case 3:
                    mostrarEstadisticasGrupo();
                    break;
                case 4:
                    mostrarReporteAsignatura();
                    break;
                case 5:
                    continuar = false;
                    break;
            }
        }
    }

    private void mostrarReporteGrupo() {
        Grupo grupo = MenuUtils.seleccionarGrupo(scanner, docente);

        if (grupo != null) {
            System.out.println(reporteService.generarReporteGrupo(grupo));
        }

        ConsoleUtils.pausar();
    }

    private void mostrarListadoCalificaciones() {
        Grupo grupo = MenuUtils.seleccionarGrupo(scanner, docente);

        if (grupo != null) {
            System.out.println(reporteService.generarListadoCalificaciones(grupo));
        }

        ConsoleUtils.pausar();
    }

    private void mostrarEstadisticasGrupo() {
        Grupo grupo = MenuUtils.seleccionarGrupo(scanner, docente);

        if (grupo != null) {
            System.out.println(reporteService.generarEstadisticasGrupo(grupo));
        }

        ConsoleUtils.pausar();
    }

    private void mostrarReporteAsignatura() {
        if (docente.getCantidadAsignaturas() == 0) {
            ConsoleUtils.imprimirAdvertencia("No hay asignaturas registradas");
            ConsoleUtils.pausar();
            return;
        }

        MenuUtils.mostrarListadoAsignaturas(docente);

        System.out.print("\nCódigo de la asignatura: ");
        String codigo = scanner.nextLine();

        Asignatura asignatura = docente.buscarAsignatura(codigo);

        if (asignatura == null) {
            ConsoleUtils.imprimirError("Asignatura no encontrada");
        } else {
            System.out.println(reporteService.generarReporteAsignatura(asignatura));
        }

        ConsoleUtils.pausar();
    }
}
