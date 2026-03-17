/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.appmantenimiento.model;

import java.time.LocalDate;

/**
 *
 * @author DANIEL
 */
public abstract class DispositivoElectronico  {
    
    private int codigo;
    private String marca;
    private LocalDate fechaDeFabricacion;
    private String estado;
   
   
    public DispositivoElectronico(int codigo, String marca, LocalDate fechaDeFabricacion, String estado){
        this.codigo = codigo;
        this.marca = marca;
        this.fechaDeFabricacion = fechaDeFabricacion;
        this.estado = estado;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getMarca() {
        return marca;
    }

    public LocalDate getFechaDeFabricacion() {
        return fechaDeFabricacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setFechaDeFabricacion(LocalDate fechaDeFabricacion) {
        this.fechaDeFabricacion = fechaDeFabricacion;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    
    
    public abstract double costoMantenimiento();
    
    @Override
    public String toString() {
        return "DispositivoElectronico{" + "codigo=" + codigo + ", marca=" + marca + ", fechaDeFabricacion=" + fechaDeFabricacion + ", estado=" + estado + '}';
    }
    
    
    
}

