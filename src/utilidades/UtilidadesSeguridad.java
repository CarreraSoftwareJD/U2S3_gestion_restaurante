/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilidades;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Clase de utilidades para seguridad y validaciones comunes del sistema.
 * Proporciona métodos para hash de contraseñas y validación de datos.
 * 
 * @author Sistema de Gestión de Restaurante
 */
public class UtilidadesSeguridad {
    
    /**
     * Genera un hash SHA-256 de una contraseña en texto plano.
     * 
     * @param contrasena La contraseña en texto plano
     * @return El hash hexadecimal de la contraseña, o null si ocurre un error
     */
    public static String hashContrasena(String contrasena) {
        if (contrasena == null || contrasena.isEmpty()) {
            return null;
        }
        
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(contrasena.getBytes());
            
            // Convertir bytes a hexadecimal
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            System.err.println("Error al generar hash de contraseña: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Verifica si una contraseña en texto plano coincide con un hash almacenado.
     * 
     * @param contrasenaPlano La contraseña en texto plano a verificar
     * @param hashAlmacenado El hash almacenado para comparar
     * @return true si la contraseña coincide, false en caso contrario
     */
    public static boolean verificarContrasena(String contrasenaPlano, String hashAlmacenado) {
        if (contrasenaPlano == null || hashAlmacenado == null) {
            return false;
        }
        
        String hashCalculado = hashContrasena(contrasenaPlano);
        return hashCalculado != null && hashCalculado.equals(hashAlmacenado);
    }
    
    /**
     * Valida si un email tiene un formato válido.
     * 
     * @param email El email a validar
     * @return true si el formato es válido, false en caso contrario
     */
    public static boolean validarEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        
        // Expresión regular básica para validar email
        String patron = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(patron);
    }
    
    /**
     * Valida si un teléfono tiene un formato válido (10 dígitos numéricos).
     * 
     * @param telefono El teléfono a validar
     * @return true si el formato es válido, false en caso contrario
     */
    public static boolean validarTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            return false;
        }
        
        // Validar que tenga exactamente 10 dígitos
        return telefono.matches("\\d{10}");
    }
    
    /**
     * Valida si un precio es válido (mayor a cero).
     * 
     * @param precio El precio a validar
     * @return true si el precio es válido, false en caso contrario
     */
    public static boolean validarPrecio(double precio) {
        return precio > 0;
    }
    
    /**
     * Valida si una cantidad es válida (mayor a cero).
     * 
     * @param cantidad La cantidad a validar
     * @return true si la cantidad es válida, false en caso contrario
     */
    public static boolean validarCantidad(int cantidad) {
        return cantidad > 0;
    }
}

