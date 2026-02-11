package domain.model;

import domain.enums.TipoCalificacion;
import domain.exceptions.ValidationException;

public class Calificacion {
    private static final double NOTA_MINIMA = 0.0;
    private static final double NOTA_MAXIMA = 100.0;
    
    private TipoCalificacion tipo;
    private double valor;
    private double peso;
    private String descripcion;

    /**
     * Constructor con validaciones.
     * 
     * @param tipo Tipo de calificación (EXAMEN o PRACTICA)
     * @param valor Valor numérico de la calificación (0-100)
     * @param descripcion Descripción opcional de la calificación
     * @throws ValidationException Si los datos no son válidos
     */
    public Calificacion(TipoCalificacion tipo, double valor, String descripcion) 
            throws ValidationException {
        validarTipo(tipo);
        validarValor(valor);
        
        this.tipo = tipo;
        this.valor = valor;
        this.peso = tipo.getPesoDefault();
        this.descripcion = descripcion != null ? descripcion : "";
    }

    // Getters
    public TipoCalificacion getTipo() {
        return tipo;
    }

    public double getValor() {
        return valor;
    }

    public double getPeso() {
        return peso;
    }

    public String getDescripcion() {
        return descripcion;
    }

    // Setter con validación
    public void setValor(double valor) throws ValidationException {
        validarValor(valor);
        this.valor = valor;
    }

    public void setPeso(double peso) throws ValidationException {
        validarPeso(peso);
        this.peso = peso;
    }

    /**
     * Constructor con peso personalizado.
     */
    public Calificacion(TipoCalificacion tipo, double valor, double peso, String descripcion) 
            throws ValidationException {
        validarTipo(tipo);
        validarValor(valor);
        validarPeso(peso);
        
        this.tipo = tipo;
        this.valor = valor;
        this.peso = peso;
        this.descripcion = descripcion != null ? descripcion : "";
    }

    // Validaciones
    private void validarTipo(TipoCalificacion tipo) throws ValidationException {
        if (tipo == null) {
            throw new ValidationException("El tipo de calificación no puede ser nulo");
        }
    }

    private void validarValor(double valor) throws ValidationException {
        if (valor < NOTA_MINIMA || valor > NOTA_MAXIMA) {
            throw new ValidationException(
                String.format("El valor debe estar entre %.1f y %.1f", NOTA_MINIMA, NOTA_MAXIMA)
            );
        }
    }

    private void validarPeso(double peso) throws ValidationException {
        if (peso < 0 || peso > 1) {
            throw new ValidationException("El peso debe estar entre 0 y 1");
        }
    }

    @Override
    public String toString() {
        return String.format("%s: %.2f (Peso: %.0f%%) - %s", 
            tipo.getDescripcion(), 
            valor, 
            peso * 100,
            descripcion);
    }

    /**
     * Calcula el valor ponderado de la calificación.
     * 
     * @return Valor multiplicado por el peso
     */
    public double getValorPonderado() {
        return valor * peso;
    }
}
