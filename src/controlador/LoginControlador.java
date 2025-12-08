/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Empleado;

/**
 * Controlador que gestiona la sesión del usuario actual.
 * Mantiene una referencia estática al empleado que ha iniciado sesión.
 * 
 * @author Sistema de Gestión de Restaurante
 * @version 1.0
 */
public class LoginControlador {
    /**
     * Referencia al empleado que actualmente tiene sesión activa.
     * Se establece después de un login exitoso.
     */
    public static Empleado empleadoActual;
}
