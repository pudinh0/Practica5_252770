/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.time.LocalDate;

/**
 *
 * @author adell
 */
public class Usuario {
    private String nombre;
    private String correo;
    private String contraseña;
    private String pseudonimo;
    private String estado;
    private String tipoCuenta;
    private LocalDate fechaNacimiento;
    private boolean aceptarTerminos;

    public Usuario(String nombre, String correo, String contraseña, String pseudonimo, String estado, String tipoCuenta, LocalDate fechaNacimiento, boolean aceptarTerminos) {
        this.nombre = nombre;
        this.correo = correo;
        this.contraseña = contraseña;
        this.pseudonimo = pseudonimo;
        this.estado = estado;
        this.tipoCuenta = tipoCuenta;
        this.fechaNacimiento = fechaNacimiento;
        this.aceptarTerminos = aceptarTerminos;
    }

    public Usuario() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getPseudonimo() {
        return pseudonimo;
    }

    public void setPseudonimo(String pseudonimo) {
        this.pseudonimo = pseudonimo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTipoCuenta() {
        return tipoCuenta;
    }

    public void setTipoCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public boolean isAceptarTerminos() {
        return aceptarTerminos;
    }

    public void setAceptarTerminos(boolean aceptarTerminos) {
        this.aceptarTerminos = aceptarTerminos;
    }

    @Override
    public String toString() {
        return "Usuario{" + "nombre=" + nombre + ", correo=" + correo + ", contrase\u00f1a=" + contraseña + ", pseudonimo=" + pseudonimo + ", estado=" + estado + ", tipoCuenta=" + tipoCuenta + ", fechaNacimiento=" + fechaNacimiento + ", aceptarTerminos=" + aceptarTerminos + '}';
    }
   
}
