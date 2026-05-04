package gestion;

import montaje.CadenaMontaje;

/**
 * Clase que representa un programador de tareas capaz de simular averias en la cinta.
 */
public class SchedulerComplejo extends Scheduler
{
    /**
     * Constructor de la clase que inyecta las dependencias al programador complejo.
     */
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
    
    /**
     * Metodo que ejecuta un paso en la cadena verificando primero posibles fallos mecanicos.
     */
    @Override
    protected void ejecutarMontaje(CadenaMontaje cadenaMontaje) throws IllegalStateException
    {
        this.simularErrorEnCadena();
        cadenaMontaje.ejecutarPaso();
    }
}