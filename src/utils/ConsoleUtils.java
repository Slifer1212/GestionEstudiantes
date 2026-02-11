package utils;

/**
 * Utilidades para mejorar la presentación en consola.
 * Proporciona métodos para limpiar, formatear y presentar información.
 */
public class ConsoleUtils {
    
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_YELLOW = "\u001B[33m";
    private static final String ANSI_BLUE = "\u001B[34m";
    private static final String ANSI_PURPLE = "\u001B[35m";
    private static final String ANSI_CYAN = "\u001B[36m";
    
    /**
     * Limpia la pantalla de la consola.
     * Nota: Funciona mejor en terminales Unix/Linux.
     */
    public static void limpiarPantalla() {
        try {
            // Para Windows
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                // Para Unix/Linux/Mac
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            // Si falla, simplemente imprime líneas en blanco
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }
    
    /**
     * Imprime un encabezado con formato.
     * 
     * @param titulo Título del encabezado
     */
    public static void imprimirEncabezado(String titulo) {
        System.out.println();
        System.out.println(colorTexto("╔═══════════════════════════════════════════════════════════════╗", 
            ANSI_CYAN));
        System.out.println(colorTexto("║  " + centrarTexto(titulo, 59) + "  ║", ANSI_CYAN));
        System.out.println(colorTexto("╚═══════════════════════════════════════════════════════════════╝", 
            ANSI_CYAN));
        System.out.println();
    }
    
    /**
     * Imprime un mensaje de éxito.
     * 
     * @param mensaje Mensaje a mostrar
     */
    public static void imprimirExito(String mensaje) {
        System.out.println(colorTexto("✓ " + mensaje, ANSI_GREEN));
    }
    
    /**
     * Imprime un mensaje de error.
     * 
     * @param mensaje Mensaje a mostrar
     */
    public static void imprimirError(String mensaje) {
        System.out.println(colorTexto("✗ Error: " + mensaje, ANSI_RED));
    }
    
    /**
     * Imprime un mensaje de advertencia.
     * 
     * @param mensaje Mensaje a mostrar
     */
    public static void imprimirAdvertencia(String mensaje) {
        System.out.println(colorTexto("⚠ " + mensaje, ANSI_YELLOW));
    }
    
    /**
     * Imprime un mensaje informativo.
     * 
     * @param mensaje Mensaje a mostrar
     */
    public static void imprimirInfo(String mensaje) {
        System.out.println(colorTexto("ℹ " + mensaje, ANSI_BLUE));
    }
    
    /**
     * Imprime una línea separadora.
     */
    public static void imprimirSeparador() {
        System.out.println("─".repeat(70));
    }
    
    /**
     * Imprime un separador doble.
     */
    public static void imprimirSeparadorDoble() {
        System.out.println("═".repeat(70));
    }
    
    /**
     * Pausa la ejecución esperando una entrada del usuario.
     */
    public static void pausar() {
        System.out.println();
        System.out.print("Presione ENTER para continuar...");
        try {
            System.in.read();
        } catch (Exception e) {
            // Ignorar
        }
    }
    
    /**
     * Centra un texto en un ancho específico.
     * 
     * @param texto Texto a centrar
     * @param ancho Ancho total
     * @return Texto centrado
     */
    private static String centrarTexto(String texto, int ancho) {
        if (texto.length() >= ancho) {
            return texto.substring(0, ancho);
        }
        
        int espaciosIzq = (ancho - texto.length()) / 2;
        int espaciosDer = ancho - texto.length() - espaciosIzq;
        
        return " ".repeat(espaciosIzq) + texto + " ".repeat(espaciosDer);
    }
    
    /**
     * Colorea un texto.
     * 
     * @param texto Texto a colorear
     * @param color Código de color ANSI
     * @return Texto con color
     */
    private static String colorTexto(String texto, String color) {
        return color + texto + ANSI_RESET;
    }
    
    /**
     * Imprime un mensaje con formato de título.
     * 
     * @param titulo Título a mostrar
     */
    public static void imprimirTitulo(String titulo) {
        System.out.println();
        System.out.println(colorTexto(titulo, ANSI_PURPLE));
        System.out.println(colorTexto("=".repeat(titulo.length()), ANSI_PURPLE));
    }
}
