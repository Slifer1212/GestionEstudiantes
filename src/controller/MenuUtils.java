package controller;

import domain.model.Asignatura;
import domain.model.Docente;
import domain.model.Grupo;
import domain.model.Estudiante;
import domain.exceptions.ValidationException;
import utils.ConsoleUtils;
import utils.InputValidator;

import java.util.Scanner;

/**
 * Utilidades compartidas para la navegación de menús y selección de entidades.
 */
public class MenuUtils {

    /**
     * Lee una opción del menú con validación.
     */
    public static int leerOpcionMenu(Scanner scanner, int min, int max) {
        while (true) {
            try {
                String input = scanner.nextLine();
                return InputValidator.validarOpcionMenu(input, min, max);
            } catch (ValidationException e) {
                ConsoleUtils.imprimirError(e.getMessage());
                System.out.print("Intente nuevamente: ");
            }
        }
    }

    /**
     * Permite al usuario seleccionar un grupo navegando desde la asignatura.
     *
     * @return Grupo seleccionado o null si no se puede seleccionar
     */
    public static Grupo seleccionarGrupo(Scanner scanner, Docente docente) {
        if (docente.getCantidadAsignaturas() == 0) {
            ConsoleUtils.imprimirAdvertencia("Primero debe agregar una asignatura");
            ConsoleUtils.pausar();
            return null;
        }

        mostrarListadoAsignaturas(docente);

        System.out.print("\nCódigo de la asignatura: ");
        String codigoAsig = scanner.nextLine();

        Asignatura asignatura = docente.buscarAsignatura(codigoAsig);

        if (asignatura == null) {
            ConsoleUtils.imprimirError("Asignatura no encontrada");
            ConsoleUtils.pausar();
            return null;
        }

        if (asignatura.getCantidadGrupos() == 0) {
            ConsoleUtils.imprimirAdvertencia("La asignatura no tiene grupos");
            ConsoleUtils.pausar();
            return null;
        }

        ConsoleUtils.imprimirTitulo("GRUPOS DE " + asignatura.getNombre());
        int i = 1;
        for (Grupo g : asignatura.getGrupos()) {
            System.out.println(i + ". " + g.toString());
            i++;
        }

        System.out.print("\nCódigo del grupo: ");
        String codigoGrupo = scanner.nextLine();

        Grupo grupo = asignatura.buscarGrupo(codigoGrupo);

        if (grupo == null) {
            ConsoleUtils.imprimirError("Grupo no encontrado");
            ConsoleUtils.pausar();
            return null;
        }

        return grupo;
    }

    /**
     * Muestra el listado de asignaturas sin pausa al final.
     */
    public static void mostrarListadoAsignaturas(Docente docente) {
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
    }

    /**
     * Muestra los estudiantes de un grupo ya seleccionado.
     */
    public static void mostrarEstudiantesDeGrupo(Grupo grupo) {
        ConsoleUtils.imprimirTitulo("ESTUDIANTES DEL GRUPO " + grupo.getNombre());

        if (grupo.getCantidadEstudiantes() == 0) {
            ConsoleUtils.imprimirAdvertencia("No hay estudiantes registrados");
        } else {
            int i = 1;
            for (Estudiante est : grupo.getEstudiantes()) {
                System.out.println(i + ". " + est.toString());
                i++;
            }
        }
    }
}
