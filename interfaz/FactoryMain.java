package interfaz;
 
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import gestion.DashBoardMemoria;
 
/**
 * Clase que actua como factoria principal del sistema, inicializando las dependencias y ejecutando la aplicacion.
 */
public class FactoryMain
{
    private GestionTrabajadores gestionTrabjadores;
    private Almacen almacen;
    private DashBoard dashBoard;
    
    /**
     * Constructor de la clase que inicializa los gestores de trabajadores, almacen y dashboard en memoria.
     */
    public FactoryMain() 
    {
        this.gestionTrabjadores = new GestionTrabajadoresMemoria();
        this.almacen = new AlmacenMemoria();
        this.dashBoard = new DashBoardMemoria();
    }
    
    /**
     * Metodo que inyecta los datos iniciales y ejecuta el bucle principal de la aplicacion de consola.
     */
    public void ejecutarAplicacion()
    {
        GeneradorDatos.inyectarDatos(this.gestionTrabjadores, this.almacen);
        
        Vista vistaActual = new VistaMenuPrincipalConsola(
            this.gestionTrabjadores,
            this.almacen,
            this.dashBoard
        );
        
        // Bucle para navegar entre las vistas
        while (true)
        {
            vistaActual.pintarVista();
            vistaActual = vistaActual.manejarEntrada();
        }
    }
}
