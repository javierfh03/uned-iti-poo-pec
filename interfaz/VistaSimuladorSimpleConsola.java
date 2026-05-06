package interfaz;
 
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import gestion.SchedulerSimple;
 
/**
 * Clase que representa la vista del simulador de montaje con dificultad simple.
 */
public class VistaSimuladorSimpleConsola extends VistaSimuladorConsola 
{
    /**
     * Constructor de la clase que inicializa el simulador simple con un SchedulerSimple.
     */
    public VistaSimuladorSimpleConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen, 
        DashBoard dashBoard
    ) 
    {
        super(
            gestionTrabjadores, 
            almacen, 
            dashBoard,
            new SchedulerSimple(gestionTrabjadores, almacen, dashBoard)
        );
    }
}
