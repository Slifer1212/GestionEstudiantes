package domain.model;

import domain.exceptions.ValidationException;
import java.util.ArrayList;
import java.util.List;


public class Asignatura {
    private String codigo;
    private String nombre;
    private int creditos;
    private List<Grupo> grupos;

    /**
     * Constructor de la asignatura.
     * 
     * @param codigo Código único de la asignatura
     * @param nombre Nombre de la asignatura
     * @param creditos Número de créditos
     * @throws ValidationException Si los datos no son válidos
     */
    public Asignatura(String codigo, String nombre, int creditos) throws ValidationException {
        validarDatos(codigo, nombre, creditos);
        
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.grupos = new ArrayList<>();
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public List<Grupo> getGrupos() {
        return new ArrayList<>(grupos); // Copia defensiva
    }

    public int getCantidadGrupos() {
        return grupos.size();
    }

    /**
     * Valida los datos de la asignatura.
     */
    private void validarDatos(String codigo, String nombre, int creditos) 
            throws ValidationException {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new ValidationException("El código de la asignatura no puede estar vacío");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ValidationException("El nombre de la asignatura no puede estar vacío");
        }
        if (creditos <= 0) {
            throw new ValidationException("Los créditos deben ser mayor a 0");
        }
    }

    /**
     * Agrega un grupo a la asignatura.
     * 
     * @param grupo Grupo a agregar
     * @throws ValidationException Si el grupo es nulo o ya existe
     */
    public void agregarGrupo(Grupo grupo) throws ValidationException {
        if (grupo == null) {
            throw new ValidationException("El grupo no puede ser nulo");
        }
        
        if (existeGrupo(grupo.getCodigo())) {
            throw new ValidationException("Ya existe un grupo con ese código");
        }
        
        grupos.add(grupo);
    }

    /**
     * Elimina un grupo de la asignatura.
     * 
     * @param codigoGrupo Código del grupo a eliminar
     * @return true si se eliminó correctamente
     */
    public boolean eliminarGrupo(String codigoGrupo) {
        return grupos.removeIf(g -> g.getCodigo().equals(codigoGrupo));
    }

    /**
     * Busca un grupo por su código.
     * 
     * @param codigoGrupo Código del grupo
     * @return El grupo si existe, null en caso contrario
     */
    public Grupo buscarGrupo(String codigoGrupo) {
        return grupos.stream()
            .filter(g -> g.getCodigo().equals(codigoGrupo))
            .findFirst()
            .orElse(null);
    }

    /**
     * Verifica si existe un grupo en la asignatura.
     * 
     * @param codigoGrupo Código del grupo
     * @return true si existe
     */
    public boolean existeGrupo(String codigoGrupo) {
        return buscarGrupo(codigoGrupo) != null;
    }

    /**
     * Obtiene el total de estudiantes en todos los grupos.
     * 
     * @return Total de estudiantes
     */
    public int getTotalEstudiantes() {
        return grupos.stream()
            .mapToInt(Grupo::getCantidadEstudiantes)
            .sum();
    }

    /**
     * Calcula el porcentaje de aprobados en toda la asignatura.
     * 
     * @return Porcentaje general de aprobados
     */
    public double calcularPorcentajeAprobadosGeneral() {
        int totalEstudiantes = getTotalEstudiantes();
        if (totalEstudiantes == 0) {
            return 0.0;
        }
        
        int totalAprobados = grupos.stream()
            .mapToInt(Grupo::getCantidadAprobados)
            .sum();
        
        return (totalAprobados * 100.0) / totalEstudiantes;
    }

    /**
     * Calcula el promedio general de la asignatura, ponderado por cantidad de estudiantes.
     *
     * @return Promedio general ponderado
     */
    public double calcularPromedioGeneral() {
        int totalEstudiantes = getTotalEstudiantes();
        if (totalEstudiantes == 0) {
            return 0.0;
        }

        double sumaPonderada = grupos.stream()
            .mapToDouble(g -> g.calcularPromedioGrupo() * g.getCantidadEstudiantes())
            .sum();

        return sumaPonderada / totalEstudiantes;
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%d créditos, %d grupos)", 
            codigo, nombre, creditos, grupos.size());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Asignatura that = (Asignatura) obj;
        return codigo.equals(that.codigo);
    }

    @Override
    public int hashCode() {
        return codigo.hashCode();
    }
}
