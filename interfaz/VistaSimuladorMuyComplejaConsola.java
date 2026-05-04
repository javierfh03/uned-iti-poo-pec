package interfaz;

import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import gestion.SchedulerMuyComplejo;

/**
 * Write a description of class VistaSimuladorMuyComplejaConsola here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VistaSimuladorMuyComplejaConsola extends VistaSimuladorConsola
{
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