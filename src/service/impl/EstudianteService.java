package service.impl;

import domain.model.Estudiante;
import domain.model.EstudiantePresencial;
import domain.model.EstudianteDistancia;
import domain.exceptions.ValidationException;
import service.interfaces.IEstudianteService;

/**
 * Implementación del servicio de gestión de estudiantes.
 * Actúa como factory para la creación de los distintos tipos de estudiante.
 */
public class EstudianteService implements IEstudianteService {

    @Override
    public Estudiante crearEstudiantePresencial(String identificacion, String nombre, String apellido, String email, String aula, String horario) throws ValidationException {
        return new EstudiantePresencial(identificacion, nombre, apellido, email, aula, horario);
    }

    @Override
    public Estudiante crearEstudianteDistancia(String identificacion, String nombre, String apellido, String email, String plataforma, String zonaHoraria) throws ValidationException {
        return new EstudianteDistancia(identificacion, nombre, apellido, email, plataforma, zonaHoraria);
    }
}
