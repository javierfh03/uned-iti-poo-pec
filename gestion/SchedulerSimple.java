package gestion;

import montaje.CadenaMontaje;
import trabajadores.Operario;
import vehiculos.Deportivo;
import vehiculos.Turismo;
import vehiculos.Furgoneta;
import vehiculos.Vehiculo;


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
        CadenaMontaje<Deportivo> cadenaMontajeDeportivo,
        CadenaMontaje<Turismo> cadenaMontajeTurismo,
        CadenaMontaje<Furgoneta> cadenaMontajeFurgoneta
    )
    {
        super(
            gestionTrabajadores, 
            almacen, 
            cadenaMontajeDeportivo, 
            cadenaMontajeTurismo,
            cadenaMontajeFurgoneta
        );
    }
    
    protected Vehiculo ejecutarMontaje(CadenaMontaje cadenaMontaje) 
    {
        cadenaMontaje.ejecutarPaso();
        
        return cadenaMontaje.getVehiculo();
    }
}