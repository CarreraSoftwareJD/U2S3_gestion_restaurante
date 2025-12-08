/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 * Clase que representa un empleado del restaurante.
 * Contiene información de identificación, credenciales de acceso y rol del empleado.
 * 
 * @author Sistema de Gestión de Restaurante
 * @version 1.0
 */
public class Empleado {

    private static int contador = 1;
    private int id;
    private String nombre;
    private String usuario;
    private String contrasena; // Almacena el hash de la contraseña
    private String rol;

    /**
     * Constructor de Empleado.
     * 
     * @param nombre El nombre completo del empleado
     * @param usuario El nombre de usuario para login
     * @param contrasena El hash de la contraseña (no texto plano)
     * @param rol El rol del empleado (Gerente, Mesero, Cocina)
     */
    public Empleado(String nombre, String usuario, String contrasena, String rol) {
        this.id = contador++;
        this.nombre = nombre;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.rol = rol;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public String getRol() {
        return rol;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
} 
