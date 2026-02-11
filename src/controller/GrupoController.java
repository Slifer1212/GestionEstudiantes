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
 * Controlador para la gestión de grupos.
 */
public class GrupoController {

    private final Scanner scanner;
    private final Docente docente;
    private final IReporteService reporteService;

    public GrupoController(Scanner scanner, Docente docente, IReporteService reporteService) {
        this.scanner = scanner;
        this.docente = docente;
        this.reporteService = reporteService;
    }

    /**
     * Menú de gestión de grupos.
     */
    public void gestionar() throws ValidationException {
        boolean continuar = true;

        while (continuar) {
            ConsoleUtils.limpiarPantalla();
            ConsoleUtils.imprimirEncabezado("GESTIÓN DE GRUPOS");

            System.out.println("1. Agregar nuevo grupo");
            System.out.println("2. Listar grupos por asignatura");
            System.out.println("3. Ver detalles de grupo");
            System.out.println("4. Volver al menú principal");
            System.out.print("\nSeleccione una opción: ");

            int opcion = MenuUtils.leerOpcionMenu(scanner, 1, 4);

            switch (opcion) {
                case 1:
                    agregarGrupo();
                    break;
                case 2:
                    listarGruposPorAsignatura();
                    break;
                case 3:
                    verDetallesGrupo();
                    break;
                case 4:
                    continuar = false;
                    break;
            }
        }
    }

    private void agregarGrupo() throws ValidationException {
        if (docente.getCantidadAsignaturas() == 0) {
            ConsoleUtils.imprimirAdvertencia("Primero debe agregar una asignatura");
            ConsoleUtils.pausar();
            return;
        }

        ConsoleUtils.imprimirTitulo("AGREGAR NUEVO GRUPO");

        MenuUtils.mostrarListadoAsignaturas(docente);

        System.out.print("\nCódigo de la asignatura: ");
        String codigoAsig = scanner.nextLine();

        Asignatura asignatura = docente.buscarAsignatura(codigoAsig);

        if (asignatura == null) {
            ConsoleUtils.imprimirError("Asignatura no encontrada");
            ConsoleUtils.pausar();
            return;
        }

        System.out.print("Código del grupo: ");
        String codigoGrupo = scanner.nextLine();

        System.out.print("Nombre del grupo: ");
        String nombreGrupo = scanner.nextLine();

        System.out.print("Capacidad máxima: ");
        int capacidad = InputValidator.validarEntero(scanner.nextLine());

        Grupo grupo = new Grupo(codigoGrupo, nombreGrupo, capacidad);
        asignatura.agregarGrupo(grupo);

        ConsoleUtils.imprimirExito("Grupo agregado correctamente a " + asignatura.getNombre());
        ConsoleUtils.pausar();
    }

    private void listarGruposPorAsignatura() {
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
            ConsoleUtils.imprimirTitulo("GRUPOS DE " + asignatura.getNombre());

            if (asignatura.getCantidadGrupos() == 0) {
                ConsoleUtils.imprimirAdvertencia("No hay grupos registrados");
            } else {
                int i = 1;
                for (Grupo grupo : asignatura.getGrupos()) {
                    System.out.println(i + ". " + grupo.toString());
                    i++;
                }
            }
        }

        ConsoleUtils.pausar();
    }

    private void verDetallesGrupo() {
        Grupo grupo = MenuUtils.seleccionarGrupo(scanner, docente);

        if (grupo != null) {
            System.out.println(reporteService.generarReporteGrupo(grupo));
        }

        ConsoleUtils.pausar();
    }
}
