/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.appmantenimiento.model;

/**
 *
 * @author DANIEL
 */
public class Periferico {
    
    private static int contadorId = 1;
    private int id;
    private String nombrePeriferico;

    public Periferico(String nombrePeriferico) {
        this.id = contadorId++;
        this.nombrePeriferico = nombrePeriferico;
    }

    public int getId() {
        return id;
    }

    public String getNombrePeriferico() {
        return nombrePeriferico;
    }

    public void setNombrePeriferico(String nombrePeriferico) {
        this.nombrePeriferico = nombrePeriferico;
    }

    @Override
    public String toString() {
        return id + " - " + nombrePeriferico;
    }
}
