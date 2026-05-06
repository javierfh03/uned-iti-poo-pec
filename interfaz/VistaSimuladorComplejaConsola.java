package interfaz;

import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import gestion.SchedulerComplejo;

/**
 * Clase que representa la vista del simulador de montaje con dificultad compleja.
 */
public class VistaSimuladorComplejaConsola extends VistaSimuladorConsola 
{
    /**
     * Constructor de la clase que inicializa el simulador complejo con un SchedulerComplejo.
     */
    public VistaSimuladorComplejaConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen, 
        DashBoard dashBoard
    ) 
    {
        super(
            gestionTrabjadores, 
            almacen, 
            dashBoard,
            new SchedulerComplejo(gestionTrabjadores, almacen, dashBoard)
        );
    }
}
