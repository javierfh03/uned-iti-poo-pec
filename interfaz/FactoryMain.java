package interfaz;

import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import gestion.DashBoardMemoria;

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
    private DashBoard dashBoard;
    
    /**
     * Constructor de la factoria principal, inicializa el programa para que los datos se gestionen en memoria.
     */
    public FactoryMain() 
    {
        this.gestionTrabjadores = new GestionTrabajadoresMemoria();
        this.almacen = new AlmacenMemoria();
        this.dashBoard = new DashBoardMemoria();
    }
    
    public void ejecutarAplicacion()
    {
        GeneradorDatos.inyectarDatos(this.gestionTrabjadores, this.almacen);
        
        Vista vistaActual = new VistaMenuPrincipalConsola(
            this.gestionTrabjadores,
            this.almacen,
            this.dashBoard
        );
        
        while (true)
        {
            vistaActual.pintarVista();
            vistaActual = vistaActual.manejarEntrada();
        }
    }
}