package interfaz;
 
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import gestion.SchedulerMuyComplejo;
 
/**
 * Clase que representa la vista del simulador de montaje con dificultad muy compleja.
 */
public class VistaSimuladorMuyComplejaConsola extends VistaSimuladorConsola
{
    /**
     * Constructor de la clase que inicializa el simulador muy complejo con un SchedulerMuyComplejo.
     */
    public VistaSimuladorMuyComplejaConsola (
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen, 
        DashBoard dashBoard
    ) 
    {
        super(
            gestionTrabjadores, 
            almacen, 
            dashBoard,
            new SchedulerMuyComplejo(gestionTrabjadores, almacen, dashBoard)
        );
    }
}
