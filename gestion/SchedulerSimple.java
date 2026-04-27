package gestion;

import montaje.CadenaMontaje;
import trabajadores.Operario;


/**
 * Write a description of class SchedulerSimple here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SchedulerSimple extends Scheduler
{
    public SchedulerSimple(
        GestionTrabajadores gestionTrabajadores, 
        Almacen almacen,
        DashBoard dashBoard
    )
    {
        super(
            gestionTrabajadores, 
            almacen, 
            dashBoard
        );
    }
    
    protected void ejecutarMontaje(CadenaMontaje cadenaMontaje) 
    {
        cadenaMontaje.ejecutarPaso();
    }
}