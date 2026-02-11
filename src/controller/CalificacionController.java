package controller;

import domain.model.Docente;
import domain.model.Estudiante;
import domain.model.Grupo;
import domain.enums.TipoCalificacion;
import domain.exceptions.ValidationException;
import service.interfaces.ICalificacionService;
import utils.ConsoleUtils;
import utils.InputValidator;

import java.util.Scanner;

/**
 * Controlador para la gestión de calificaciones.
 */
public class CalificacionController {

    private final Scanner scanner;
    private final Docente docente;
    private final ICalificacionService calificacionService;

    public CalificacionController(Scanner scanner, Docente docente, ICalificacionService calificacionService) {
        this.scanner = scanner;
        this.docente = docente;
        this.calificacionService = calificacionService;
    }

    /**
     * Menú de gestión de calificaciones.
     */
    public void gestionar() throws ValidationException {
        boolean continuar = true;

        while (continuar) {
            ConsoleUtils.limpiarPantalla();
            ConsoleUtils.imprimirEncabezado("REGISTRO DE CALIFICACIONES");

            System.out.println("1. Registrar calificación individual");
            System.out.println("2. Registrar calificaciones a todo el grupo");
            System.out.println("3. Volver al menú principal");
            System.out.print("\nSeleccione una opción: ");

            int opcion = MenuUtils.leerOpcionMenu(scanner, 1, 3);

            switch (opcion) {
                case 1:
                    registrarCalificacionIndividual();
                    break;
                case 2:
                    registrarCalificacionesGrupo();
                    break;
                case 3:
                    continuar = false;
                    break;
            }
        }
    }

    private void registrarCalificacionIndividual() throws ValidationException {
        Grupo grupo = MenuUtils.seleccionarGrupo(scanner, docente);

        if (grupo == null || grupo.getCantidadEstudiantes() == 0) {
            ConsoleUtils.imprimirAdvertencia("El grupo no tiene estudiantes");
            ConsoleUtils.pausar();
            return;
        }

        MenuUtils.mostrarEstudiantesDeGrupo(grupo);

        System.out.print("\nIdentificación del estudiante: ");
        String id = scanner.nextLine();

        Estudiante estudiante = grupo.buscarEstudiante(id);

        if (estudiante == null) {
            ConsoleUtils.imprimirError("Estudiante no encontrado");
            ConsoleUtils.pausar();
            return;
        }

        registrarCalificacion(estudiante);
    }

    private void registrarCalificacionesGrupo() throws ValidationException {
        Grupo grupo = MenuUtils.seleccionarGrupo(scanner, docente);

        if (grupo == null || grupo.getCantidadEstudiantes() == 0) {
            ConsoleUtils.imprimirAdvertencia("El grupo no tiene estudiantes");
            ConsoleUtils.pausar();
            return;
        }

        ConsoleUtils.imprimirTitulo("REGISTRAR CALIFICACIONES AL GRUPO");

        TipoCalificacion tipo = seleccionarTipoCalificacion();

        System.out.print("Descripción de la calificación: ");
        String descripcion = scanner.nextLine();

        for (Estudiante estudiante : grupo.getEstudiantes()) {
            System.out.println("\n" + estudiante.getNombreCompleto() + ":");
            System.out.print("  Nota (0-100): ");

            try {
                double valor = InputValidator.validarDouble(scanner.nextLine());
                calificacionService.agregarCalificacion(estudiante, tipo, valor, descripcion);
                ConsoleUtils.imprimirExito("  Calificación registrada");
            } catch (ValidationException e) {
                ConsoleUtils.imprimirError("  " + e.getMessage());
            }
        }

        ConsoleUtils.imprimirExito("\nCalificaciones registradas para el grupo");
        ConsoleUtils.pausar();
    }

    private void registrarCalificacion(Estudiante estudiante) throws ValidationException {
        ConsoleUtils.imprimirTitulo("REGISTRAR CALIFICACIÓN");
        System.out.println("Estudiante: " + estudiante.getNombreCompleto());

        TipoCalificacion tipo = seleccionarTipoCalificacion();

        System.out.print("Valor (0-100): ");
        double valor = InputValidator.validarDouble(scanner.nextLine());

        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine();

        calificacionService.agregarCalificacion(estudiante, tipo, valor, descripcion);

        ConsoleUtils.imprimirExito("Calificación registrada correctamente");
        ConsoleUtils.imprimirInfo("Promedio actual: " +
            String.format("%.2f", estudiante.calcularPromedio()));
        ConsoleUtils.pausar();
    }

    private TipoCalificacion seleccionarTipoCalificacion() {
        System.out.println("\nTipo de calificación:");
        System.out.println("1. Examen");
        System.out.println("2. Práctica");
        System.out.print("Seleccione el tipo: ");

        int tipoOpcion = MenuUtils.leerOpcionMenu(scanner, 1, 2);
        return tipoOpcion == 1 ? TipoCalificacion.EXAMEN : TipoCalificacion.PRACTICA;
    }
}
