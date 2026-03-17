package com.mycompany.appmantenimiento.service;

import com.mycompany.appmantenimiento.gui.ICambiable;
import com.mycompany.appmantenimiento.model.Celular;
import com.mycompany.appmantenimiento.model.Computador;
import com.mycompany.appmantenimiento.model.DispositivoElectronico;
import com.mycompany.appmantenimiento.model.Periferico;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MantenimientoService implements IMantenimientoService {

    private static MantenimientoService instancia;

    private List<DispositivoElectronico> dispositivos;
    private List<ICambiable> guis;

    public MantenimientoService() {
        dispositivos = new ArrayList<>();
        guis = new ArrayList<>();
    }

    public static MantenimientoService getInstance() {
        if (instancia == null) {
            instancia = new MantenimientoService();
        }
        return instancia;
    }

    public void registrarGUI(ICambiable gui) {
        guis.add(gui);
    }

    public void eliminarGUI(ICambiable gui) {
        guis.remove(gui);
    }

    private void cambioEnGUI() {
        for (ICambiable gui : guis) {
            gui.cambio();
        }
    }

    public void addDispositivo(DispositivoElectronico dispositivo) {
        dispositivos.add(dispositivo);
        cambioEnGUI();
    }

    public List<Computador> listarComputadores() {
        List<Computador> computadores = new ArrayList<>();

        for (DispositivoElectronico d : dispositivos) {
            if (d instanceof Computador) {
                computadores.add((Computador) d);
            }
        }

        return computadores;
    }

    public List<Celular> listarCelulares() {
        List<Celular> celulares = new ArrayList<>();

        for (DispositivoElectronico d : dispositivos) {
            if (d instanceof Celular) {
                celulares.add((Celular) d);
            }
        }

        return celulares;
    }

    public DispositivoElectronico buscarPorCodigo(int codigo) {

        for (DispositivoElectronico d : dispositivos) {
            if (d.getCodigo() == codigo) {
                return d;
            }
        }

        return null;
    }

    public boolean eliminarPorCodigo(int codigo) {

        DispositivoElectronico d = buscarPorCodigo(codigo);

        if (d == null) {
            return false;
        }

        boolean eliminado = dispositivos.remove(d);

        if (eliminado) {
            cambioEnGUI();
        }

        return eliminado;
    }

    public double calcularCostoMantenimiento(int codigo) {

        DispositivoElectronico d = buscarPorCodigo(codigo);

        if (d == null) {
            throw new IllegalArgumentException("Dispositivo no encontrado");
        }

        return d.costoMantenimiento();
    }

    public void actualizarComputador(int codigo, String marca, LocalDate fecha, String estado, boolean esPortatil) {

        DispositivoElectronico d = buscarPorCodigo(codigo);

        if (d == null || !(d instanceof Computador)) {
            throw new IllegalArgumentException("Dispositivo no encontrado o no es computador");
        }

        Computador comp = (Computador) d;

        comp.setMarca(marca);
        comp.setFechaDeFabricacion(fecha);
        comp.setEstado(estado);
        comp.setEsPortatil(esPortatil);

        cambioEnGUI();
    }

    public void actualizarCelular(int codigo, String marca, LocalDate fecha, String estado, String imei, String tipoSim) {

        DispositivoElectronico d = buscarPorCodigo(codigo);

        if (d == null || !(d instanceof Celular)) {
            throw new IllegalArgumentException("Dispositivo no encontrado o no es celular");
        }

        Celular cel = (Celular) d;

        cel.setMarca(marca);
        cel.setFechaDeFabricacion(fecha);
        cel.setEstado(estado);
        cel.setImei(imei);
        cel.setTipoSIM(tipoSim);

        cambioEnGUI();
    }

    public void crearPeriferico(int codigoComputador, String nombre) {

        DispositivoElectronico d = buscarPorCodigo(codigoComputador);

        if (d == null || !(d instanceof Computador)) {
            throw new IllegalArgumentException("No es un computador válido");
        }

        Computador comp = (Computador) d;
        comp.addPeriferico(new Periferico(nombre));
        cambioEnGUI();
    }
    
    public List<Periferico> listarPerifericos(int codigoComputador) {
        DispositivoElectronico d = buscarPorCodigo(codigoComputador);
        List<Periferico> perifericos = new ArrayList<>();
    
        if (d == null || !(d instanceof Computador)) {
            return perifericos;
        }
    
        Computador comp = (Computador) d;
        perifericos = comp.getPerifericos();
    
        return perifericos;
    }
    public List<Object[]> listarTodosPerifericos() {
    List<Object[]> datos = new ArrayList<>();

    for (DispositivoElectronico d : dispositivos) {
        if (d instanceof Computador) {
            Computador comp = (Computador) d;

            for (Periferico p : comp.getPerifericos()) {
                datos.add(new Object[]{
                    p.getId(),
                    comp.getCodigo(),
                    p.getNombrePeriferico()
                });
            }
        }
    }

    return datos;
}
    
    public boolean actualizarPeriferico(int idPeriferico, String nuevoNombre) {
        for (DispositivoElectronico d : dispositivos) {
            if (d instanceof Computador) {
                Computador comp = (Computador) d;
                for (Periferico p : comp.getPerifericos()) {
                    if (p.getId() == idPeriferico) {
                        p.setNombrePeriferico(nuevoNombre);
                        cambioEnGUI();
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public boolean eliminarPeriferico(int idPeriferico) {
        for (DispositivoElectronico d : dispositivos) {
            if (d instanceof Computador) {
                Computador comp = (Computador) d;
                List<Periferico> lista = comp.getPerifericos();
                for (Periferico p : lista) {
                    if (p.getId() == idPeriferico) {
                        lista.remove(p);
                        cambioEnGUI();
                        return true;
                    }
                }
            }
        }
    return false;
    }
    
    public Computador buscarComputador(int codigo) {
    for (Computador c : listarComputadores()) {
        if (c.getCodigo() == codigo) {
            return c;
        }
    }
    return null;
}
 
public void actualizarComputador(Computador comp) {
    for (DispositivoElectronico d : dispositivos) {
        if (d instanceof Computador) {
            Computador c = (Computador) d;

            if (c.getCodigo() == comp.getCodigo()) {
                c.setMarca(comp.getMarca());
                c.setFechaDeFabricacion(comp.getFechaDeFabricacion());
                c.setEstado(comp.getEstado());
                c.setEsPortatil(comp.isEsPortatil());
                break;
            }
        }
    }

    cambioEnGUI();
}
public void actualizarCelular(Celular cel) {
    for (DispositivoElectronico d : dispositivos) {
        if (d instanceof Celular) {
            Celular c = (Celular) d;

            if (c.getCodigo() == cel.getCodigo()) {
                c.setMarca(cel.getMarca());
                c.setFechaDeFabricacion(cel.getFechaDeFabricacion());
                c.setEstado(cel.getEstado());
                c.setImei(cel.getImei());
                c.setTipoSIM(cel.getTipoSIM());
                break;
            }
        }
    }

    cambioEnGUI();
}
    
    
}
