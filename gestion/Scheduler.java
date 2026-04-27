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
    protected DashBoard dashBoard;
    
    public Scheduler(
        GestionTrabajadores gestionTrabajadores, 
        Almacen almacen,
        DashBoard dashBoard
    )
    {
        this.gestionTrabajadores = gestionTrabajadores;
        this.almacen = almacen;
        this.dashBoard = dashBoard;
        this.trabajadoresListos = false;
    }
    
    protected abstract void ejecutarMontaje(CadenaMontaje cadenaMontaje);
    
    public void ejecutarMontajeTurismo()
    {
        this.ejecutarMontaje(this.dashBoard.getCadenaMontajeTutismos());
    }
    
    public void ejecutarMontajeDeportivo()
    {
        this.ejecutarMontaje(this.dashBoard.getCadenaMontajeDeportivos());
    }
    
    public void ejecutarMontajeFurgonetas()
    {
        this.ejecutarMontaje(this.dashBoard.getCadenaMontajeFurgonetas());
    }
}