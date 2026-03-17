/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.appmantenimiento.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DANIEL
 */
public class Computador extends DispositivoElectronico {
    
   private boolean esPortatil;
   private List<Periferico> perifericos = new ArrayList<>();

    public void addPeriferico(Periferico p) {
        perifericos.add(p);
    }

        public Computador(boolean esPortatil, int codigo, String marca, LocalDate fechaDeFabricacion, String estado) {
        super(codigo, marca, fechaDeFabricacion, estado);
        this.esPortatil = esPortatil;
    }
    
   @Override
    public double costoMantenimiento(){
        double base = esPortatil ? 120_000 : 100_000;
        return base + (perifericos.size() * 20_000);
    }

    @Override
    public String toString() {
        return "Computador{" + "esPortatil=" + esPortatil + ", perifericos=" + perifericos + '}';
    }
    
    public boolean isEsPortatil() {
    return esPortatil;
    }

    public List<Periferico> getPerifericos() {
        return perifericos;
    }
    
    public void setEsPortatil(boolean esPortatil) {
     this.esPortatil = esPortatil;
    }

    public void setPerifericos(List<Periferico> perifericos) {
        this.perifericos = perifericos;
    }
}
