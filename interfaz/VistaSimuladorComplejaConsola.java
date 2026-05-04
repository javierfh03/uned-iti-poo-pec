package interfaz;


import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import gestion.SchedulerComplejo;


/**
 * Write a description of class VistaSimuladorSimpleConsola here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VistaSimuladorComplejaConsola extends VistaSimuladorConsola 
{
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