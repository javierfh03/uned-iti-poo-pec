package interfaz;

import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;

/**
 * Write a description of class FactoryMain here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class FactoryMain
{
    private GestionTrabajadores gestionTrabjadores;
    private Almacen almacen;
    
    public FactoryMain() 
    {
        this.gestionTrabjadores = new GestionTrabajadoresMemoria();
        this.almacen = new AlmacenMemoria();
    }
    
    public void ejecutarAplicacion()
    {
        GeneradorDatos.inyectarDatos(this.gestionTrabjadores, this.almacen);
        
        Vista vistaActual = new VistaMenuPrincipalConsola(
            this.gestionTrabjadores,
            this.almacen
        );
        
        while (true)
        {
            vistaActual.pintarVista();
            vistaActual = vistaActual.manejarEntrada();
        }
    }
}