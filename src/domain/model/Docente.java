package domain.model;

import domain.exceptions.ValidationException;
import utils.InputValidator;
import java.util.ArrayList;
import java.util.List;


public class Docente extends Persona {

    private String departamento;
    private List<Asignatura> asignaturas;

    /**
     * Constructor del docente.
     *
     * @param identificacion Código único del docente
     * @param nombre Nombre del docente
     * @param apellido Apellido del docente
     * @param email Email del docente
     * @param departamento Departamento al que pertenece
     * @throws ValidationException Si los datos no son válidos
     */
    public Docente(String identificacion, String nombre, String apellido, String email, String departamento) throws ValidationException {
        super(identificacion, nombre, apellido, email);
        InputValidator.validarCadenaNoVacia(departamento, "El departamento");
        this.departamento = departamento;
        this.asignaturas = new ArrayList<>();
    }

    /**
     * Agrega una asignatura al docente.
     *
     * @param asignatura Asignatura a agregar
     * @throws ValidationException Si la asignatura es nula o ya existe
     */
    public void agregarAsignatura(Asignatura asignatura) throws ValidationException {
        if (asignatura == null) {
            throw new ValidationException("La asignatura no puede ser nula");
        }

        if (existeAsignatura(asignatura.getCodigo())) {
            throw new ValidationException("El docente ya imparte esta asignatura");
        }

        asignaturas.add(asignatura);
    }

    /**
     * Elimina una asignatura del docente.
     *
     * @param codigoAsignatura Código de la asignatura a eliminar
     * @return true si se eliminó correctamente
     */
    public boolean eliminarAsignatura(String codigoAsignatura) {
        return asignaturas.removeIf(a -> a.getCodigo().equals(codigoAsignatura));
    }

    /**
     * Busca una asignatura por su código.
     *
     * @param codigoAsignatura Código de la asignatura
     * @return La asignatura si existe, null en caso contrario
     */
    public Asignatura buscarAsignatura(String codigoAsignatura) {
        return asignaturas.stream()
            .filter(a -> a.getCodigo().equals(codigoAsignatura))
            .findFirst()
            .orElse(null);
    }

    /**
     * Verifica si el docente imparte una asignatura.
     *
     * @param codigoAsignatura Código de la asignatura
     * @return true si imparte la asignatura
     */
    public boolean existeAsignatura(String codigoAsignatura) {
        return buscarAsignatura(codigoAsignatura) != null;
    }

    /**
     * Obtiene el total de estudiantes bajo la responsabilidad del docente.
     *
     * @return Total de estudiantes
     */
    public int getTotalEstudiantes() {
        return asignaturas.stream()
            .mapToInt(Asignatura::getTotalEstudiantes)
            .sum();
    }

    /**
     * Obtiene el total de grupos que maneja el docente.
     *
     * @return Total de grupos
     */
    public int getTotalGrupos() {
        return asignaturas.stream()
            .mapToInt(Asignatura::getCantidadGrupos)
            .sum();
    }

    public String getDepartamento() {
        return departamento;
    }

    public List<Asignatura> getAsignaturas() {
        return new ArrayList<>(asignaturas);
    }

    public int getCantidadAsignaturas() {
        return asignaturas.size();
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%s)",
            getIdentificacion(), getNombreCompleto(), departamento);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Docente docente = (Docente) obj;
        return getIdentificacion().equals(docente.getIdentificacion());
    }

    @Override
    public int hashCode() {
        return getIdentificacion().hashCode();
    }
}
