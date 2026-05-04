package interfaz;

import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import gestion.SchedulerSimple;


/**
 * Write a description of class VistaSimuladorSimpleConsola here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VistaSimuladorSimpleConsola extends VistaSimuladorConsola 
{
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