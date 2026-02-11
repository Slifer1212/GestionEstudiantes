package controller;

import domain.model.Docente;
import domain.model.Estudiante;
import domain.model.Grupo;
import domain.exceptions.ValidationException;
import service.interfaces.IEstudianteService;
import utils.ConsoleUtils;

import java.util.Scanner;

/**
 * Controlador para la gestión de estudiantes.
 */
public class EstudianteController {

    private final Scanner scanner;
    private final Docente docente;
    private final IEstudianteService estudianteService;

    public EstudianteController(Scanner scanner, Docente docente, IEstudianteService estudianteService) {
        this.scanner = scanner;
        this.docente = docente;
        this.estudianteService = estudianteService;
    }

    /**
     * Menú de gestión de estudiantes.
     */
    public void gestionar() throws ValidationException {
        boolean continuar = true;

        while (continuar) {
            ConsoleUtils.limpiarPantalla();
            ConsoleUtils.imprimirEncabezado("GESTIÓN DE ESTUDIANTES");

            System.out.println("1. Agregar estudiante presencial");
            System.out.println("2. Agregar estudiante a distancia");
            System.out.println("3. Listar estudiantes de un grupo");
            System.out.println("4. Ver información de estudiante");
            System.out.println("5. Volver al menú principal");
            System.out.print("\nSeleccione una opción: ");

            int opcion = MenuUtils.leerOpcionMenu(scanner, 1, 5);

            switch (opcion) {
                case 1:
                    agregarEstudiantePresencial();
                    break;
                case 2:
                    agregarEstudianteDistancia();
                    break;
                case 3:
                    listarEstudiantesGrupo();
                    break;
                case 4:
                    verInformacionEstudiante();
                    break;
                case 5:
                    continuar = false;
                    break;
            }
        }
    }

    private void agregarEstudiantePresencial() throws ValidationException {
        Grupo grupo = MenuUtils.seleccionarGrupo(scanner, docente);

        if (grupo == null) {
            return;
        }

        ConsoleUtils.imprimirTitulo("AGREGAR ESTUDIANTE PRESENCIAL");

        System.out.print("Identificación: ");
        String id = scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Apellido: ");
        String apellido = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Aula: ");
        String aula = scanner.nextLine();

        System.out.print("Horario: ");
        String horario = scanner.nextLine();

        Estudiante estudiante = estudianteService.crearEstudiantePresencial(
            id, nombre, apellido, email, aula, horario
        );

        grupo.agregarEstudiante(estudiante);

        ConsoleUtils.imprimirExito("Estudiante agregado correctamente al grupo " + grupo.getNombre());
        ConsoleUtils.pausar();
    }

    private void agregarEstudianteDistancia() throws ValidationException {
        Grupo grupo = MenuUtils.seleccionarGrupo(scanner, docente);

        if (grupo == null) {
            return;
        }

        ConsoleUtils.imprimirTitulo("AGREGAR ESTUDIANTE A DISTANCIA");

        System.out.print("Identificación: ");
        String id = scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Apellido: ");
        String apellido = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Plataforma virtual (ej: Moodle, Teams): ");
        String plataforma = scanner.nextLine();

        System.out.print("Zona horaria (ej: UTC-5): ");
        String zonaHoraria = scanner.nextLine();

        Estudiante estudiante = estudianteService.crearEstudianteDistancia(
            id, nombre, apellido, email, plataforma, zonaHoraria
        );

        grupo.agregarEstudiante(estudiante);

        ConsoleUtils.imprimirExito("Estudiante agregado correctamente al grupo " + grupo.getNombre());
        ConsoleUtils.pausar();
    }

    private void listarEstudiantesGrupo() {
        Grupo grupo = MenuUtils.seleccionarGrupo(scanner, docente);

        if (grupo == null) {
            return;
        }

        MenuUtils.mostrarEstudiantesDeGrupo(grupo);
        ConsoleUtils.pausar();
    }

    private void verInformacionEstudiante() {
        Grupo grupo = MenuUtils.seleccionarGrupo(scanner, docente);

        if (grupo == null || grupo.getCantidadEstudiantes() == 0) {
            ConsoleUtils.imprimirAdvertencia("El grupo no tiene estudiantes");
            ConsoleUtils.pausar();
            return;
        }

        MenuUtils.mostrarEstudiantesDeGrupo(grupo);

        System.out.print("\nIngrese la identificación del estudiante: ");
        String id = scanner.nextLine();

        Estudiante estudiante = grupo.buscarEstudiante(id);

        if (estudiante == null) {
            ConsoleUtils.imprimirError("Estudiante no encontrado");
        } else {
            System.out.println(estudiante.obtenerInformacionCompleta());
        }

        ConsoleUtils.pausar();
    }
}
