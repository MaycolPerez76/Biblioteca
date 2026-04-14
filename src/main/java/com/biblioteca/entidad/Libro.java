/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.biblioteca.entidad;

import java.util.logging.Logger;

/**
 *
 * @author mayco
 */
public class Libro {
    private int idLibro;
    private int isbn;
    private String nombre;
    private short idAutor;
    private byte idCategoria;
    private byte idEditorial;
    private boolean activo;
    private static final Logger LOG = Logger.getLogger(Libro.class.getName());

     public Libro(){
    
}
     
    public Libro(int idLibro, int isbn, String nombre, short idAutor, byte idCategoria, byte idEditorial, boolean activo) {
        this.idLibro = idLibro;
        this.isbn = isbn;
        this.nombre = nombre;
        this.idAutor = idAutor;
        this.idCategoria = idCategoria;
        this.idEditorial = idEditorial;
        this.activo = activo;
    }

    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public int getIsbn() {
        return isbn;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public short getIdAutor() {
        return idAutor;
    }

    public void setIdAutor(short idAutor) {
        this.idAutor = idAutor;
    }

    public byte getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(byte idCategoria) {
        this.idCategoria = idCategoria;
    }

    public byte getIdEditorial() {
        return idEditorial;
    }

    public void setIdEditorial(byte idEditorial) {
        this.idEditorial = idEditorial;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    @Override
    public String toString() {
        return "IdLibro" + idLibro +
                "\n" +  "ISBN" + isbn +
                "\n" +  "idAutor" + idAutor +
                "\n" +  "Categoria" + idCategoria +
                "\n" +  "Editorial" + idEditorial +
                "\n" +  "Activo" + (activo?"Si":"No")
                ;
    }
    
    
}
