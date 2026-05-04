package gestion;

import montaje.CadenaMontaje;
import trabajadores.Operario;

/**
 * Clase que representa un programador de tareas basico sin simulacion de fallos.
 */
public class SchedulerSimple extends Scheduler
{
    /**
     * Constructor de la clase que inyecta las dependencias al programador simple.
     */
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
    
    /**
     * Metodo que avanza un paso de montaje sin introducir probabilidades de error.
     */
    protected void ejecutarMontaje(CadenaMontaje cadenaMontaje) 
    {
        cadenaMontaje.ejecutarPaso();
    }
}