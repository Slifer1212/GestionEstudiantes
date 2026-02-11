package controller;

import domain.model.Asignatura;
import domain.model.Docente;
import domain.model.Grupo;
import domain.exceptions.ValidationException;
import service.interfaces.IReporteService;
import utils.ConsoleUtils;
import utils.InputValidator;

import java.util.Scanner;

/**
 * Controlador para la gestión de asignaturas.
 */
public class AsignaturaController {

    private final Scanner scanner;
    private final Docente docente;
    private final IReporteService reporteService;

    public AsignaturaController(Scanner scanner, Docente docente, IReporteService reporteService) {
        this.scanner = scanner;
        this.docente = docente;
        this.reporteService = reporteService;
    }

    /**
     * Menú de gestión de asignaturas.
     */
    public void gestionar() throws ValidationException {
        boolean continuar = true;

        while (continuar) {
            ConsoleUtils.limpiarPantalla();
            ConsoleUtils.imprimirEncabezado("GESTIÓN DE ASIGNATURAS");

            System.out.println("1. Agregar nueva asignatura");
            System.out.println("2. Listar asignaturas");
            System.out.println("3. Ver detalles de asignatura");
            System.out.println("4. Volver al menú principal");
            System.out.print("\nSeleccione una opción: ");

            int opcion = MenuUtils.leerOpcionMenu(scanner, 1, 4);

            switch (opcion) {
                case 1:
                    agregarAsignatura();
                    break;
                case 2:
                    listarAsignaturas();
                    break;
                case 3:
                    verDetallesAsignatura();
                    break;
                case 4:
                    continuar = false;
                    break;
            }
        }
    }

    private void agregarAsignatura() throws ValidationException {
        ConsoleUtils.imprimirTitulo("AGREGAR NUEVA ASIGNATURA");

        System.out.print("Código de la asignatura: ");
        String codigo = scanner.nextLine();

        System.out.print("Nombre de la asignatura: ");
        String nombre = scanner.nextLine();

        System.out.print("Créditos: ");
        int creditos = InputValidator.validarEntero(scanner.nextLine());

        Asignatura asignatura = new Asignatura(codigo, nombre, creditos);
        docente.agregarAsignatura(asignatura);

        ConsoleUtils.imprimirExito("Asignatura agregada correctamente");
        ConsoleUtils.pausar();
    }

    /**
     * Lista todas las asignaturas del docente.
     */
    public void listarAsignaturas() {
        ConsoleUtils.imprimirTitulo("LISTADO DE ASIGNATURAS");

        if (docente.getCantidadAsignaturas() == 0) {
            ConsoleUtils.imprimirAdvertencia("No hay asignaturas registradas");
        } else {
            int i = 1;
            for (Asignatura asig : docente.getAsignaturas()) {
                System.out.println(i + ". " + asig.toString());
                i++;
            }
        }

        ConsoleUtils.pausar();
    }

    private void verDetallesAsignatura() {
        if (docente.getCantidadAsignaturas() == 0) {
            ConsoleUtils.imprimirAdvertencia("No hay asignaturas registradas");
            ConsoleUtils.pausar();
            return;
        }

        listarAsignaturas();

        System.out.print("\nIngrese el código de la asignatura: ");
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
