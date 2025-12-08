
import vista.VentanaLogin;

/**
 * Clase principal del Sistema de Gestión de Restaurante.
 * Inicia la aplicación mostrando la ventana de login.
 * 
 * @author Pedro
 * @version 1.0
 */
public class Principal {
    /**
     * Método principal que inicia la aplicación.
     * 
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        new VentanaLogin().setVisible(true);
    }
}
