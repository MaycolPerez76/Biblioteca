/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.biblioteca.entidad;

import java.time.LocalDate;

/**
 *
 * @author mayco
 */


public class Cliente extends Usuario {
    private int idCliente;
    private String cedula;
    private String carnet;
    private String telefono;
    private String correo;
    private int estado;

    public Cliente() {
    }

    public Cliente(int idCliente, String cedula, String carnet, String telefono, String correo, boolean activo) {
        this.idCliente = idCliente;
        this.cedula = cedula;
        this.carnet = carnet;
        this.telefono = telefono;
        this.correo = correo;
        this.estado = estado;
    }

    public Cliente(int idCliente, String cedula, String carnet, String telefono, String correo, boolean activo, int idUsuario, String nombreLogin, String primerApellido, String segundoApellido, LocalDate fechaNacimiento, String contrasenna, int estado, String perfil) {
        super(idUsuario, nombreLogin, primerApellido, segundoApellido, fechaNacimiento, contrasenna, activo, perfil);
        this.idCliente = idCliente;
        this.cedula = cedula;
        this.carnet = carnet;
        this.telefono = telefono;
        this.correo = correo;
        this.estado = estado;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    
    
           //wdadaw
            
            
            
}
