package domain.enums;

public enum TipoCalificacion {
    EXAMEN("Examen", 0.7),
    PRACTICA("Práctica", 0.3);

    private final String descripcion;
    private final double pesoDefault;

    TipoCalificacion(String descripcion, double pesoDefault) {
        this.descripcion = descripcion;
        this.pesoDefault = pesoDefault;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPesoDefault() {
        return pesoDefault;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
