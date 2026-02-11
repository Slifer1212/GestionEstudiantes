package service.interfaces;

import domain.model.Calificacion;
import domain.model.Estudiante;
import domain.enums.TipoCalificacion;
import domain.exceptions.ValidationException;

/**
 * Interfaz para el servicio de gestión de calificaciones.
 * Aplica el principio de Dependency Inversion (SOLID).
 */
public interface ICalificacionService {

    /**
     * Crea y agrega una calificación a un estudiante.
     *
     * @param estudiante Estudiante al que se le agregará la calificación
     * @param tipo Tipo de calificación
     * @param valor Valor de la calificación
     * @param descripcion Descripción de la calificación
     * @return Calificación creada
     * @throws ValidationException Si los datos no son válidos
     */
    Calificacion agregarCalificacion(Estudiante estudiante, TipoCalificacion tipo, double valor, String descripcion) throws ValidationException;
}
