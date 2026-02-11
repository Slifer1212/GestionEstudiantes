package domain.model;

import domain.exceptions.ValidationException;

/**
 * Representa un estudiante en modalidad presencial.
 * Extiende la clase Estudiante e implementa sus métodos abstractos.
 */
public class EstudiantePresencial extends Estudiante {

    private String aula;
    private String horario;
    private int asistencias;
    private int totalClases;

    /**
     * Constructor para estudiante presencial.
     * 
     * @param identificacion Código único del estudiante
     * @param nombre Nombre del estudiante
     * @param apellido Apellido del estudiante
     * @param email Email del estudiante
     * @param aula Aula asignada
     * @param horario Horario de clases
     * @throws ValidationException Si los datos no son válidos
     */
    public EstudiantePresencial(String identificacion, String nombre, String apellido, 
                               String email, String aula, String horario) 
            throws ValidationException {
        super(identificacion, nombre, apellido, email);
        this.aula = aula != null ? aula : "No asignada";
        this.horario = horario != null ? horario : "No definido";
        this.asistencias = 0;
        this.totalClases = 0;
    }

    /**
     * Registra la asistencia a una clase.
     * 
     * @param asistio true si asistió, false si faltó
     */
    public void registrarAsistencia(boolean asistio) {
        totalClases++;
        if (asistio) {
            asistencias++;
        }
    }

    /**
     * Calcula el porcentaje de asistencia.
     * 
     * @return Porcentaje de asistencia (0-100)
     */
    public double getPorcentajeAsistencia() {
        return totalClases > 0 ? (asistencias * 100.0) / totalClases : 0.0;
    }

    // Getters y Setters
    public String getAula() {
        return aula;
    }

    public void setAula(String aula) {
        this.aula = aula != null ? aula : "No asignada";
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario != null ? horario : "No definido";
    }

    public int getAsistencias() {
        return asistencias;
    }

    public int getTotalClases() {
        return totalClases;
    }

    @Override
    public String getTipoEstudiante() {
        return "PRESENCIAL";
    }

    @Override
    public String getInformacionEspecifica() {
        StringBuilder info = new StringBuilder();
        info.append(String.format("Aula: %s\n", aula));
        info.append(String.format("Horario: %s\n", horario));
        if (totalClases > 0) {
            info.append(String.format("Asistencia: %d/%d (%.1f%%)\n", 
                asistencias, totalClases, getPorcentajeAsistencia()));
        }
        return info.toString();
    }
}
