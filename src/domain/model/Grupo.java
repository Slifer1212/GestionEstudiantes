package domain.model;

import domain.exceptions.ValidationException;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa un grupo de estudiantes dentro de una asignatura.
 * Maneja la lista de estudiantes y cálculos relacionados con el grupo.
 */
public class Grupo {
    private String codigo;
    private String nombre;
    private int capacidadMaxima;
    private List<Estudiante> estudiantes;

    /**
     * Constructor del grupo.
     * 
     * @param codigo Código único del grupo
     * @param nombre Nombre descriptivo del grupo
     * @param capacidadMaxima Capacidad máxima de estudiantes
     * @throws ValidationException Si los datos no son válidos
     */
    public Grupo(String codigo, String nombre, int capacidadMaxima) throws ValidationException {
        validarDatos(codigo, nombre, capacidadMaxima);
        
        this.codigo = codigo;
        this.nombre = nombre;
        this.capacidadMaxima = capacidadMaxima;
        this.estudiantes = new ArrayList<>();
    }

    /**
     * Valida los datos del grupo.
     */
    private void validarDatos(String codigo, String nombre, int capacidadMaxima) 
            throws ValidationException {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new ValidationException("El código del grupo no puede estar vacío");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ValidationException("El nombre del grupo no puede estar vacío");
        }
        if (capacidadMaxima <= 0) {
            throw new ValidationException("La capacidad debe ser mayor a 0");
        }
    }

    /**
     * Agrega un estudiante al grupo.
     * 
     * @param estudiante Estudiante a agregar
     * @throws ValidationException Si el grupo está lleno o el estudiante ya existe
     */
    public void agregarEstudiante(Estudiante estudiante) throws ValidationException {
        if (estudiante == null) {
            throw new ValidationException("El estudiante no puede ser nulo");
        }
        
        if (estudiantes.size() >= capacidadMaxima) {
            throw new ValidationException("El grupo ha alcanzado su capacidad máxima");
        }
        
        if (existeEstudiante(estudiante.getIdentificacion())) {
            throw new ValidationException("El estudiante ya está registrado en este grupo");
        }
        
        estudiantes.add(estudiante);
    }

    /**
     * Elimina un estudiante del grupo.
     * 
     * @param identificacion ID del estudiante a eliminar
     * @return true si se eliminó correctamente
     */
    public boolean eliminarEstudiante(String identificacion) {
        return estudiantes.removeIf(e -> e.getIdentificacion().equals(identificacion));
    }

    /**
     * Busca un estudiante por su identificación.
     * 
     * @param identificacion ID del estudiante
     * @return El estudiante si existe, null en caso contrario
     */
    public Estudiante buscarEstudiante(String identificacion) {
        return estudiantes.stream()
            .filter(e -> e.getIdentificacion().equals(identificacion))
            .findFirst()
            .orElse(null);
    }

    /**
     * Verifica si existe un estudiante en el grupo.
     * 
     * @param identificacion ID del estudiante
     * @return true si existe
     */
    public boolean existeEstudiante(String identificacion) {
        return buscarEstudiante(identificacion) != null;
    }

    /**
     * Calcula el porcentaje de estudiantes aprobados.
     * 
     * @return Porcentaje de aprobados (0-100)
     */
    public double calcularPorcentajeAprobados() {
        if (estudiantes.isEmpty()) {
            return 0.0;
        }
        
        long aprobados = estudiantes.stream()
            .filter(Estudiante::estaAprobado)
            .count();
        
        return (aprobados * 100.0) / estudiantes.size();
    }

    /**
     * Obtiene el número de estudiantes aprobados.
     * 
     * @return Cantidad de estudiantes aprobados
     */
    public int getCantidadAprobados() {
        return (int) estudiantes.stream()
            .filter(Estudiante::estaAprobado)
            .count();
    }

    /**
     * Obtiene el número de estudiantes reprobados.
     * 
     * @return Cantidad de estudiantes reprobados
     */
    public int getCantidadReprobados() {
        return estudiantes.size() - getCantidadAprobados();
    }

    /**
     * Calcula el promedio general del grupo.
     * 
     * @return Promedio del grupo
     */
    public double calcularPromedioGrupo() {
        if (estudiantes.isEmpty()) {
            return 0.0;
        }
        
        return estudiantes.stream()
            .mapToDouble(Estudiante::calcularPromedio)
            .average()
            .orElse(0.0);
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public List<Estudiante> getEstudiantes() {
        return new ArrayList<>(estudiantes); // Copia defensiva
    }

    public int getCantidadEstudiantes() {
        return estudiantes.size();
    }

    public int getEspaciosDisponibles() {
        return capacidadMaxima - estudiantes.size();
    }

    public boolean estaLleno() {
        return estudiantes.size() >= capacidadMaxima;
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%d/%d estudiantes)", 
            codigo, nombre, estudiantes.size(), capacidadMaxima);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Grupo grupo = (Grupo) obj;
        return codigo.equals(grupo.codigo);
    }

    @Override
    public int hashCode() {
        return codigo.hashCode();
    }
}
