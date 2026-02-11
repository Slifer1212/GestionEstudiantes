package service.interfaces;

import domain.model.Grupo;
import domain.model.Asignatura;

/**
 * Interfaz para el servicio de generación de reportes.
 * Aplica el principio de Dependency Inversion (SOLID).
 */
public interface IReporteService {
    
    /**
     * Genera un reporte detallado de un grupo.
     * 
     * @param grupo Grupo a reportar
     * @return String con el reporte formateado
     */
    String generarReporteGrupo(Grupo grupo);
    
    /**
     * Genera un reporte de calificaciones de un grupo.
     * 
     * @param grupo Grupo a reportar
     * @return String con las calificaciones
     */
    String generarListadoCalificaciones(Grupo grupo);
    
    /**
     * Genera un reporte estadístico de un grupo.
     * 
     * @param grupo Grupo a reportar
     * @return String con estadísticas
     */
    String generarEstadisticasGrupo(Grupo grupo);
    
    /**
     * Genera un reporte general de una asignatura.
     * 
     * @param asignatura Asignatura a reportar
     * @return String con el reporte
     */
    String generarReporteAsignatura(Asignatura asignatura);
}
