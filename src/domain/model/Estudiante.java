package domain.model;

import domain.exceptions.ValidationException;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase abstracta que representa un estudiante.
 * Aplica el principio Open/Closed: abierta para extensión, cerrada para modificación.
 * Las clases derivadas deben implementar métodos específicos de su tipo.
 */
public abstract class Estudiante extends Persona {
    protected static final double NOTA_APROBADO = 70.0;

    private List<Calificacion> calificaciones;

    /**
     * Constructor protegido para uso de clases derivadas.
     *
     * @param identificacion Código único del estudiante
     * @param nombre Nombre del estudiante
     * @param apellido Apellido del estudiante
     * @param email Email del estudiante
     * @throws ValidationException Si los datos no son válidos
     */
    protected Estudiante(String identificacion, String nombre, String apellido, String email) throws ValidationException {
        super(identificacion, nombre, apellido, email);
        this.calificaciones = new ArrayList<>();
    }

    /**
     * Agrega una calificación al estudiante.
     *
     * @param calificacion Calificación a agregar
     */
    public void agregarCalificacion(Calificacion calificacion) {
        if (calificacion != null) {
            this.calificaciones.add(calificacion);
        }
    }

    /**
     * Calcula el promedio final del estudiante.
     *
     * @return Promedio ponderado de todas las calificaciones
     */
    public double calcularPromedio() {
        if (calificaciones.isEmpty()) {
            return 0.0;
        }

        double sumaValores = 0.0;
        double sumaPesos = 0.0;

        for (Calificacion cal : calificaciones) {
            sumaValores += cal.getValorPonderado();
            sumaPesos += cal.getPeso();
        }

        return sumaPesos > 0 ? sumaValores / sumaPesos : 0.0;
    }

    /**
     * Verifica si el estudiante está aprobado.
     *
     * @return true si el promedio es mayor o igual a NOTA_APROBADO
     */
    public boolean estaAprobado() {
        return calcularPromedio() >= NOTA_APROBADO;
    }

    public List<Calificacion> getCalificaciones() {
        return new ArrayList<>(calificaciones);
    }

    /**
     * Método abstracto para obtener el tipo de estudiante.
     * Cada clase derivada debe implementarlo.
     *
     * @return Tipo de estudiante (Presencial/Distancia)
     */
    public abstract String getTipoEstudiante();

    /**
     * Método abstracto para obtener información específica del tipo de estudiante.
     * Aplica polimorfismo.
     *
     * @return Información específica del estudiante
     */
    public abstract String getInformacionEspecifica();

    /**
     * Método template para mostrar información completa.
     * Combina información común con específica (Template Method Pattern).
     */
    public String obtenerInformacionCompleta() {
        StringBuilder info = new StringBuilder();
        info.append("════════════════════════════════════════\n");
        info.append(String.format("ID: %s\n", getIdentificacion()));
        info.append(String.format("Nombre: %s\n", getNombreCompleto()));
        info.append(String.format("Email: %s\n", getEmail()));
        info.append(String.format("Tipo: %s\n", getTipoEstudiante()));
        info.append(getInformacionEspecifica());
        info.append(String.format("Promedio: %.2f\n", calcularPromedio()));
        info.append(String.format("Estado: %s\n", estaAprobado() ? "APROBADO" : "REPROBADO"));
        info.append("════════════════════════════════════════\n");
        return info.toString();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%.2f)",
            getIdentificacion(),
            getNombreCompleto(),
            getTipoEstudiante(),
            calcularPromedio());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Estudiante that = (Estudiante) obj;
        return getIdentificacion().equals(that.getIdentificacion());
    }

    @Override
    public int hashCode() {
        return getIdentificacion().hashCode();
    }
}
