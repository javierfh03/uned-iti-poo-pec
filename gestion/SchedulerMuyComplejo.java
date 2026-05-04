package gestion;

import montaje.CadenaMontaje;
import java.util.Random;
import javax.naming.ServiceUnavailableException;

/**
 * Clase que representa el programador mas avanzado, incluyendo simulacion de apagones y averias.
 */
public class SchedulerMuyComplejo extends Scheduler
{
    /**
     * Constructor de la clase que inyecta las dependencias al programador de alta complejidad.
     */
    public SchedulerMuyComplejo(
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
     * Metodo que somete la cadena a controles de fallos de red y de cinta antes de avanzar el montaje.
     */
    @Override
    protected void ejecutarMontaje(CadenaMontaje cadenaMontaje) throws ServiceUnavailableException, IllegalStateException
    {
        this.simularErrorEnCadena();
        this.simularApagon();
        cadenaMontaje.ejecutarPaso();
    }
    
    /**
     * Metodo privado que puede lanzar una interrupcion de servicio electrico con un 20% de probabilidad.
     */
    private void simularApagon() throws ServiceUnavailableException
    {
        Random random = new Random();
        
        if (random.nextInt(100) < 20) 
        {
            throw new ServiceUnavailableException("Acaba de ocurrir un apagon");
        }
    }
}