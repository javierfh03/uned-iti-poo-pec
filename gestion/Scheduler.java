package gestion;

import montaje.CadenaMontaje;
import vehiculos.Deportivo;
import vehiculos.Turismo;
import vehiculos.Furgoneta;
import vehiculos.Vehiculo;
import trabajadores.Operario;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * Write a description of class Scheduler here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public abstract class Scheduler
{
    protected GestionTrabajadores gestionTrabajadores;
    protected Almacen almacen;
    protected boolean trabajadoresListos;
    protected CadenaMontaje<Deportivo> cadenaMontajeDeportivo;
    protected CadenaMontaje<Turismo> cadenaMontajeTurismo;
    protected CadenaMontaje<Furgoneta> cadenaMontajeFurgoneta;
    
    public Scheduler(
        GestionTrabajadores gestionTrabajadores, 
        Almacen almacen,
        CadenaMontaje<Deportivo> cadenaMontajeDeportivo,
        CadenaMontaje<Turismo> cadenaMontajeTurismo,
        CadenaMontaje<Furgoneta> cadenaMontajeFurgoneta
    )
    {
        this.gestionTrabajadores = gestionTrabajadores;
        this.almacen = almacen;
        this.trabajadoresListos = false;
        this.cadenaMontajeDeportivo = cadenaMontajeDeportivo;
        this.cadenaMontajeTurismo = cadenaMontajeTurismo;
        this.cadenaMontajeFurgoneta = cadenaMontajeFurgoneta;
    }
    
    public void prepararTrabajadores() 
    {
        this.cadenaMontajeDeportivo.asignarOperadoresConRobots(
            new Operario [] {
                this.gestionTrabajadores.extraerOperario(),
                this.gestionTrabajadores.extraerOperario(),
                this.gestionTrabajadores.extraerOperario(),
                this.gestionTrabajadores.extraerOperario()
            }
        );
        
        this.cadenaMontajeTurismo.asignarOperadoresConRobots(
            new Operario [] {
                this.gestionTrabajadores.extraerOperario(),
                this.gestionTrabajadores.extraerOperario(),
                this.gestionTrabajadores.extraerOperario(),
                this.gestionTrabajadores.extraerOperario()
            }
        );
        
        this.cadenaMontajeFurgoneta.asignarOperadoresConRobots(
            new Operario [] {
                this.gestionTrabajadores.extraerOperario(),
                this.gestionTrabajadores.extraerOperario(),
                this.gestionTrabajadores.extraerOperario(),
                this.gestionTrabajadores.extraerOperario()
            }
        );
    }
    
    public Vehiculo ejecutarMontajeDeportivo() 
    {
        return this.ejecutarMontaje(this.cadenaMontajeDeportivo);
    }
    
    public Vehiculo ejecutarMontajeTurismo() 
    {
        return this.ejecutarMontaje(this.cadenaMontajeTurismo);
    }
    
    public Vehiculo ejecutarMontajeFurgoneta()
    {
        return this.ejecutarMontaje(this.cadenaMontajeFurgoneta);
    }
    
    protected abstract Vehiculo ejecutarMontaje(CadenaMontaje cadenaMontaje);
    
    public void extraerTrabajadoresDeCadenasDeMontaje() 
    {
        ArrayList<Operario> operarios = new ArrayList<>();
        operarios.addAll(Arrays.asList(this.cadenaMontajeDeportivo.extraerOperarios()));
        operarios.addAll(Arrays.asList(this.cadenaMontajeTurismo.extraerOperarios()));
        operarios.addAll(Arrays.asList(this.cadenaMontajeFurgoneta.extraerOperarios()));
                
        for (Operario operario : operarios)
        {
            this.gestionTrabajadores.agregar(operario);
        }
    }
}