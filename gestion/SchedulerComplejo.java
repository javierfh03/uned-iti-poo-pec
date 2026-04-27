package gestion;

import montaje.CadenaMontaje;
import java.util.Random;
import trabajadores.Operario;

/**
 * Write a description of class SchedulerComplejo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SchedulerComplejo extends Scheduler
{
    public SchedulerComplejo(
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
        Random random = new Random();
        
        if (random.nextInt(100) < 30) 
        {
            throw new IllegalStateException("La cinta se acaba de estropear");
        }
        
        cadenaMontaje.ejecutarPaso();
    }
}