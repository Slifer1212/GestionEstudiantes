package domain.model;

import domain.exceptions.ValidationException;

/**
 * Representa un estudiante en modalidad a distancia.
 * Extiende la clase Estudiante e implementa sus métodos abstractos.
 */
public class EstudianteDistancia extends Estudiante {
    private String plataformaVirtual;
    private String zonaHoraria;
    private int conexionesRealizadas;
    private int sesionesVirtuales;

    /**
     * Constructor para estudiante a distancia.
     * 
     * @param identificacion Código único del estudiante
     * @param nombre Nombre del estudiante
     * @param apellido Apellido del estudiante
     * @param email Email del estudiante
     * @param plataformaVirtual Plataforma de aprendizaje virtual
     * @param zonaHoraria Zona horaria del estudiante
     * @throws ValidationException Si los datos no son válidos
     */
    public EstudianteDistancia(String identificacion, String nombre, String apellido, 
                              String email, String plataformaVirtual, String zonaHoraria) 
            throws ValidationException {
        super(identificacion, nombre, apellido, email);
        this.plataformaVirtual = plataformaVirtual != null ? plataformaVirtual : "Moodle";
        this.zonaHoraria = zonaHoraria != null ? zonaHoraria : "UTC";
        this.conexionesRealizadas = 0;
        this.sesionesVirtuales = 0;
    }

    /**
     * Registra una conexión a sesión virtual.
     * 
     * @param seConecto true si se conectó, false si no
     */
    public void registrarConexion(boolean seConecto) {
        sesionesVirtuales++;
        if (seConecto) {
            conexionesRealizadas++;
        }
    }

    /**
     * Calcula el porcentaje de participación en sesiones virtuales.
     * 
     * @return Porcentaje de participación (0-100)
     */
    public double getPorcentajeParticipacion() {
        return sesionesVirtuales > 0 ? (conexionesRealizadas * 100.0) / sesionesVirtuales : 0.0;
    }

    // Getters y Setters
    public String getPlataformaVirtual() {
        return plataformaVirtual;
    }

    public void setPlataformaVirtual(String plataformaVirtual) {
        this.plataformaVirtual = plataformaVirtual != null ? plataformaVirtual : "Moodle";
    }

    public String getZonaHoraria() {
        return zonaHoraria;
    }

    public void setZonaHoraria(String zonaHoraria) {
        this.zonaHoraria = zonaHoraria != null ? zonaHoraria : "UTC";
    }

    public int getConexionesRealizadas() {
        return conexionesRealizadas;
    }

    public int getSesionesVirtuales() {
        return sesionesVirtuales;
    }

    @Override
    public String getTipoEstudiante() {
        return "DISTANCIA";
    }

    @Override
    public String getInformacionEspecifica() {
        StringBuilder info = new StringBuilder();
        info.append(String.format("Plataforma: %s\n", plataformaVirtual));
        info.append(String.format("Zona Horaria: %s\n", zonaHoraria));
        if (sesionesVirtuales > 0) {
            info.append(String.format("Participación: %d/%d (%.1f%%)\n", 
                conexionesRealizadas, sesionesVirtuales, getPorcentajeParticipacion()));
        }
        return info.toString();
    }
}
