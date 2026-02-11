package domain.model;

import domain.exceptions.ValidationException;
import utils.InputValidator;

public abstract class Persona {

    private String identificacion;
    private String nombre;
    private String apellido;
    private String email;

    protected Persona(String identificacion, String nombre, String apellido, String email) throws ValidationException {
        validarDatosPersona(identificacion, nombre, apellido, email);
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
    }

    private void validarDatosPersona(String identificacion, String nombre, String apellido, String email) throws ValidationException {
        InputValidator.validarCadenaNoVacia(identificacion, "La identificación");
        InputValidator.validarCadenaNoVacia(nombre, "El nombre");
        InputValidator.validarCadenaNoVacia(apellido, "El apellido");
        InputValidator.validarEmail(email);
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) throws ValidationException {
        InputValidator.validarCadenaNoVacia(identificacion, "La identificación");
        this.identificacion = identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) throws ValidationException {
        InputValidator.validarCadenaNoVacia(nombre, "El nombre");
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) throws ValidationException {
        InputValidator.validarCadenaNoVacia(apellido, "El apellido");
        this.apellido = apellido;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) throws ValidationException {
        InputValidator.validarEmail(email);
        this.email = email;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    @Override
    public String toString() {
        return nombre + " " + apellido;
    }

    @Override
    public int hashCode() {
        return getIdentificacion().hashCode();
    }
}
