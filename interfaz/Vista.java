package interfaz;
 
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
 
/**
 * Clase abstracta que define la estructura base de una vista de consola del sistema.
 */
public abstract class Vista
{
    protected GestionTrabajadores gestionTrabjadores;
    protected Almacen almacen;
    protected DashBoard dashBoard;
    
    /**
     * Constructor de la clase que inicializa la vista con los gestores de trabajadores, almacen y dashboard.
     */
    public Vista(GestionTrabajadores gestionTrabjadores, Almacen almacen, DashBoard dashBoard) 
    {
        this.gestionTrabjadores = gestionTrabjadores;
        this.almacen = almacen;
        this.dashBoard = dashBoard;
    }
    
    /**
     * Metodo abstracto que muestra por consola los elementos visuales de la vista.
     */
    public abstract void pintarVista();
    
    /**
     * Metodo abstracto que gestiona la entrada del usuario y retorna la siguiente vista a mostrar.
     */
    public abstract Vista manejarEntrada();
}
