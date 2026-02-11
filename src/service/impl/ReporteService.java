package service.impl;

import domain.model.Grupo;
import domain.model.Asignatura;
import domain.model.Estudiante;
import domain.model.Calificacion;
import service.interfaces.IReporteService;
import java.util.List;

/**
 * Implementación del servicio de generación de reportes.
 * Centraliza la lógica de presentación de datos.
 */
public class ReporteService implements IReporteService {
    
    private static final String LINEA_SEPARADOR = "═══════════════════════════════════════════════════════════════════════";
    private static final String LINEA_DOBLE = "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━";
    
    @Override
    public String generarReporteGrupo(Grupo grupo) {
        if (grupo == null) {
            return "Grupo no disponible";
        }

        return "\n" + LINEA_DOBLE + "\n" +
                "   REPORTE DETALLADO DEL GRUPO\n" +
                LINEA_DOBLE + "\n\n" +
                String.format("Código: %s\n", grupo.getCodigo()) +
                String.format("Nombre: %s\n", grupo.getNombre()) +
                String.format("Capacidad: %d/%d estudiantes\n",
                        grupo.getCantidadEstudiantes(), grupo.getCapacidadMaxima()) +
                String.format("Espacios disponibles: %d\n\n",
                        grupo.getEspaciosDisponibles()) +
                generarEstadisticasGrupo(grupo) +
                "\n" +
                generarListadoCalificaciones(grupo);
    }
    
    @Override
    public String generarListadoCalificaciones(Grupo grupo) {
        if (grupo == null || grupo.getCantidadEstudiantes() == 0) {
            return "No hay estudiantes registrados en este grupo.\n";
        }
        
        StringBuilder listado = new StringBuilder();
        listado.append(LINEA_SEPARADOR).append("\n");
        listado.append("   LISTADO DE CALIFICACIONES\n");
        listado.append(LINEA_SEPARADOR).append("\n");
        
        List<Estudiante> estudiantes = grupo.getEstudiantes();
        
        for (int i = 0; i < estudiantes.size(); i++) {
            Estudiante est = estudiantes.get(i);
            listado.append(String.format("\n%d. %s\n", i + 1, est.getNombreCompleto()));
            listado.append(String.format("   ID: %s | Tipo: %s\n", 
                est.getIdentificacion(), est.getTipoEstudiante()));
            
            List<Calificacion> calificaciones = est.getCalificaciones();
            
            if (calificaciones.isEmpty()) {
                listado.append("   Sin calificaciones registradas\n");
            } else {
                listado.append("   Calificaciones:\n");
                for (Calificacion cal : calificaciones) {
                    listado.append(String.format("   • %s\n", cal.toString()));
                }
            }
            
            double promedio = est.calcularPromedio();
            String estado = est.estaAprobado() ? "✓ APROBADO" : "✗ REPROBADO";
            
            listado.append(String.format("   Promedio: %.2f | Estado: %s\n", 
                promedio, estado));
            listado.append("   ").append("─".repeat(65)).append("\n");
        }
        
        return listado.toString();
    }
    
    @Override
    public String generarEstadisticasGrupo(Grupo grupo) {
        if (grupo == null) {
            return "No hay estadísticas disponibles.\n";
        }
        
        StringBuilder stats = new StringBuilder();
        stats.append(LINEA_SEPARADOR).append("\n");
        stats.append("   ESTADÍSTICAS DEL GRUPO\n");
        stats.append(LINEA_SEPARADOR).append("\n\n");
        
        int total = grupo.getCantidadEstudiantes();
        int aprobados = grupo.getCantidadAprobados();
        int reprobados = grupo.getCantidadReprobados();
        double porcentajeAprobados = grupo.calcularPorcentajeAprobados();
        double promedioGrupo = grupo.calcularPromedioGrupo();
        
        stats.append(String.format("Total de estudiantes:     %d\n", total));
        stats.append(String.format("Estudiantes aprobados:    %d (%.1f%%)\n", 
            aprobados, porcentajeAprobados));
        stats.append(String.format("Estudiantes reprobados:   %d (%.1f%%)\n", 
            reprobados, 100 - porcentajeAprobados));
        stats.append(String.format("Promedio general:         %.2f\n", promedioGrupo));
        
        // Barra visual de aprobados
        stats.append("\nDistribución de aprobados:\n");
        stats.append(generarBarraProgreso(porcentajeAprobados));
        stats.append("\n");
        
        return stats.toString();
    }
    
    @Override
    public String generarReporteAsignatura(Asignatura asignatura) {
        if (asignatura == null) {
            return "Asignatura no disponible";
        }
        
        StringBuilder reporte = new StringBuilder();
        reporte.append("\n").append(LINEA_DOBLE).append("\n");
        reporte.append("   REPORTE DE ASIGNATURA\n");
        reporte.append(LINEA_DOBLE).append("\n\n");
        
        reporte.append(String.format("Código: %s\n", asignatura.getCodigo()));
        reporte.append(String.format("Nombre: %s\n", asignatura.getNombre()));
        reporte.append(String.format("Créditos: %d\n", asignatura.getCreditos()));
        reporte.append(String.format("Grupos: %d\n", asignatura.getCantidadGrupos()));
        reporte.append(String.format("Total estudiantes: %d\n\n", 
            asignatura.getTotalEstudiantes()));
        
        reporte.append(LINEA_SEPARADOR).append("\n");
        reporte.append("   ESTADÍSTICAS GENERALES\n");
        reporte.append(LINEA_SEPARADOR).append("\n\n");
        
        double porcentajeGeneral = asignatura.calcularPorcentajeAprobadosGeneral();
        double promedioGeneral = asignatura.calcularPromedioGeneral();
        
        reporte.append(String.format("Porcentaje de aprobados:  %.1f%%\n", 
            porcentajeGeneral));
        reporte.append(String.format("Promedio general:         %.2f\n\n", 
            promedioGeneral));
        
        reporte.append(generarBarraProgreso(porcentajeGeneral));
        reporte.append("\n\n");
        
        // Resumen por grupos
        reporte.append(LINEA_SEPARADOR).append("\n");
        reporte.append("   RESUMEN POR GRUPOS\n");
        reporte.append(LINEA_SEPARADOR).append("\n\n");
        
        List<Grupo> grupos = asignatura.getGrupos();
        for (Grupo grupo : grupos) {
            reporte.append(String.format("• %s\n", grupo.toString()));
            reporte.append(String.format("  Aprobados: %d/%d (%.1f%%) | Promedio: %.2f\n\n", 
                grupo.getCantidadAprobados(), 
                grupo.getCantidadEstudiantes(),
                grupo.calcularPorcentajeAprobados(),
                grupo.calcularPromedioGrupo()));
        }
        
        return reporte.toString();
    }
    
    /**
     * Genera una barra de progreso visual.
     * 
     * @param porcentaje Porcentaje a mostrar
     * @return String con la barra de progreso
     */
    private String generarBarraProgreso(double porcentaje) {
        int longitud = 50;
        int relleno = (int) ((porcentaje / 100.0) * longitud);
        
        StringBuilder barra = new StringBuilder("[");
        for (int i = 0; i < longitud; i++) {
            if (i < relleno) {
                barra.append("█");
            } else {
                barra.append("░");
            }
        }
        barra.append(String.format("] %.1f%%", porcentaje));
        
        return barra.toString();
    }
}
