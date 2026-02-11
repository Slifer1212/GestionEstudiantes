package service.interfaces;

import domain.model.Estudiante;
import domain.exceptions.ValidationException;

/**
 * Interfaz para el servicio de gestión de estudiantes.
 * Aplica el principio de Dependency Inversion (SOLID).
 */
public interface IEstudianteService {

    /**
     * Crea un estudiante presencial.
     *
     * @param identificacion Código único
     * @param nombre Nombre
     * @param apellido Apellido
     * @param email Email
     * @param aula Aula asignada
     * @param horario Horario
     * @return Estudiante creado
     * @throws ValidationException Si los datos no son válidos
     */
    Estudiante crearEstudiantePresencial(String identificacion, String nombre, String apellido, String email, String aula, String horario)
            throws ValidationException;

    /**
     * Crea un estudiante a distancia.
     *
     * @param identificacion Código único
     * @param nombre Nombre
     * @param apellido Apellido
     * @param email Email
     * @param plataforma Plataforma virtual
     * @param zonaHoraria Zona horaria
     * @return Estudiante creado
     * @throws ValidationException Si los datos no son válidos
     */
    Estudiante crearEstudianteDistancia(String identificacion, String nombre, String apellido, String email, String plataforma, String zonaHoraria)
            throws ValidationException;
}
