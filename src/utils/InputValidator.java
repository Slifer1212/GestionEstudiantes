package utils;

import domain.exceptions.ValidationException;

/**
 * Utilidad para validar entradas del usuario.
 * Centraliza la lógica de validación de datos de entrada.
 */
public class InputValidator {
    
    /**
     * Valida que una cadena no sea nula o vacía.
     * 
     * @param valor Valor a validar
     * @param nombreCampo Nombre del campo (para el mensaje de error)
     * @throws ValidationException Si la validación falla
     */
    public static void validarCadenaNoVacia(String valor, String nombreCampo) 
            throws ValidationException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new ValidationException(nombreCampo + " no puede estar vacío");
        }
    }
    
    /**
     * Valida que un número esté en un rango específico.
     * 
     * @param valor Valor a validar
     * @param minimo Valor mínimo permitido
     * @param maximo Valor máximo permitido
     * @param nombreCampo Nombre del campo
     * @throws ValidationException Si la validación falla
     */
    public static void validarRango(double valor, double minimo, double maximo, 
                                   String nombreCampo) throws ValidationException {
        if (valor < minimo || valor > maximo) {
            throw new ValidationException(
                String.format("%s debe estar entre %.1f y %.1f", 
                    nombreCampo, minimo, maximo)
            );
        }
    }
    
    /**
     * Valida que un número sea positivo.
     * 
     * @param valor Valor a validar
     * @param nombreCampo Nombre del campo
     * @throws ValidationException Si la validación falla
     */
    public static void validarPositivo(int valor, String nombreCampo) 
            throws ValidationException {
        if (valor <= 0) {
            throw new ValidationException(nombreCampo + " debe ser mayor a 0");
        }
    }
    
    /**
     * Valida un formato de email básico.
     * 
     * @param email Email a validar
     * @throws ValidationException Si el email no es válido
     */
    public static void validarEmail(String email) throws ValidationException {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new ValidationException("El formato del email no es válido");
        }
    }
    
    /**
     * Valida que un número sea un entero válido.
     * 
     * @param valor String a validar
     * @return El número parseado
     * @throws ValidationException Si no es un número válido
     */
    public static int validarEntero(String valor) throws ValidationException {
        try {
            return Integer.parseInt(valor.trim());
        } catch (NumberFormatException e) {
            throw new ValidationException("Debe ingresar un número entero válido");
        }
    }
    
    /**
     * Valida que un número sea un double válido.
     * 
     * @param valor String a validar
     * @return El número parseado
     * @throws ValidationException Si no es un número válido
     */
    public static double validarDouble(String valor) throws ValidationException {
        try {
            return Double.parseDouble(valor.trim());
        } catch (NumberFormatException e) {
            throw new ValidationException("Debe ingresar un número válido");
        }
    }
    
    /**
     * Valida una opción de menú.
     * 
     * @param opcion Opción ingresada
     * @param minimo Opción mínima válida
     * @param maximo Opción máxima válida
     * @return La opción validada
     * @throws ValidationException Si la opción no es válida
     */
    public static int validarOpcionMenu(String opcion, int minimo, int maximo) throws ValidationException {
        int opcionNum = validarEntero(opcion);
        validarRango(opcionNum, minimo, maximo, "La opción");
        return opcionNum;
    }
}
