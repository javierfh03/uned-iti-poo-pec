package interfaz;

import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;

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
    
    public Vista(GestionTrabajadores gestionTrabjadores, Almacen almacen) 
    {
        this.gestionTrabjadores = gestionTrabjadores;
        this.almacen = almacen;
    }
    
    public abstract void pintarVista();
    public abstract Vista manejarEntrada();
}