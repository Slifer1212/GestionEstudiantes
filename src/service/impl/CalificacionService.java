package service.impl;

import domain.model.Calificacion;
import domain.model.Estudiante;
import domain.enums.TipoCalificacion;
import domain.exceptions.ValidationException;
import service.interfaces.ICalificacionService;

/**
 * Implementación del servicio de gestión de calificaciones.
 * Centraliza la creación y asignación de calificaciones a estudiantes.
 */
public class CalificacionService implements ICalificacionService {

    @Override
    public Calificacion agregarCalificacion(Estudiante estudiante, TipoCalificacion tipo,
                                           double valor, String descripcion)
            throws ValidationException {

        if (estudiante == null) {
            throw new ValidationException("El estudiante no puede ser nulo");
        }

        Calificacion calificacion = new Calificacion(tipo, valor, descripcion);
        estudiante.agregarCalificacion(calificacion);

        return calificacion;
    }
}
