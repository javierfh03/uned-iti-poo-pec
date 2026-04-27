package interfaz;

import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;

/**
 * Write a description of interface MenuPrincipal here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public abstract class Vista
{
    protected GestionTrabajadores gestionTrabjadores;
    protected Almacen almacen;
    protected DashBoard dashBoard;
    
    public Vista(GestionTrabajadores gestionTrabjadores, Almacen almacen, DashBoard dashBoard) 
    {
        this.gestionTrabjadores = gestionTrabjadores;
        this.almacen = almacen;
        this.dashBoard = dashBoard;
    }
    
    public abstract void pintarVista();
    public abstract Vista manejarEntrada();
}