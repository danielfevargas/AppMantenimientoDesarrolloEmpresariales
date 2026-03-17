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
public class Celular extends DispositivoElectronico implements IServicioTecnico{
    
    private String imei;
    private String tipoSIM;

    public Celular(String imei, String tipoSIM, int codigo, String marca, LocalDate fechaDeFabricacion, String estado) {
        super(codigo, marca, fechaDeFabricacion, estado);
        this.imei = imei;
        this.tipoSIM = tipoSIM;
    }

    
    @Override
    public double costoMantenimiento(){
        return tipoSIM.equalsIgnoreCase("eSIM") ? 80_000 : 70_000;
    }

    @Override
    public String toString() {
        return "Celular{" + "imei=" + imei + ", tipoSIM=" + tipoSIM + '}';
    }
    
   
    @Override
    public String diagnosticar() {
        switch (tipoSIM.toLowerCase()) {
            case "sim":
                return "Diagnostico: SIM antigua. Riesgo alto de fallas por contacto físico.";
            case "nanosim":
                return "Diagnostico: NanoSIM en buen estado. Funcionamiento normal.";
            case "esim":
                return "Diagnostico: eSIM detectada. Menor desgaste y mejor estabilidad.";
            default:
                return "Diagnóstico: Tipo de SIM desconocido.";
        }
    }

    public String getImei() {
        return imei;
    }

    public String getTipoSIM() {
        return tipoSIM;
    }

    public void setImei(String imei) {
        this.imei = imei;
    }

    public void setTipoSIM(String tipoSIM) {
        this.tipoSIM = tipoSIM;
    }
    
    
    
    
    
    
    
    
}
