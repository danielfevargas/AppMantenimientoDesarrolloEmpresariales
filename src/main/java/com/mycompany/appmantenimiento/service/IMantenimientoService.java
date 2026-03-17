/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.appmantenimiento.service;

import java.time.LocalDate;

/**
 *
 * @author fredf
 */
public interface IMantenimientoService {
    

    boolean eliminarPorCodigo(int codigo);

    double calcularCostoMantenimiento(int codigo);

    void actualizarComputador(int codigo, String marca, LocalDate fecha, String estado, boolean esPortatil);

    void actualizarCelular(int codigo, String marca, LocalDate fecha, String estado, String imei, String tipoSim);

    void crearPeriferico(int codigoComputador, String nombre);
    
    
    
}
