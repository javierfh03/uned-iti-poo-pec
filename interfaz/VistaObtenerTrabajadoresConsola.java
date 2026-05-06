package interfaz;
 
import java.util.Scanner;
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import trabajadores.Trabajador;
 
/**
 * Clase que representa la vista de consola para listar todos los trabajadores almacenados en el sistema.
 */
public class VistaObtenerTrabajadoresConsola extends Vista
{
    /**
     * Constructor de la clase que inicializa la vista de obtener trabajadores con los gestores del sistema.
     */
    public VistaObtenerTrabajadoresConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
    /**
     * Metodo que muestra por consola el listado de todos los trabajadores almacenados.
     */
    @Override
    public void pintarVista()
    {
        System.out.print("\u000C");
        
        System.out.println("Listado de trabajadores almacenados");
        System.out.println("-----------------------------------");
        for (Trabajador trabajador : this.gestionTrabjadores.obtenerTodosLosTrabajadores())
        {
            System.out.print(String.format("%s \n\n", trabajador.toString()));
        }
        System.out.println("-----------------------------------");
        System.out.println("Pulsa enter para continuar");
    }
    
    /**
     * Metodo que espera la confirmacion del usuario y retorna la vista del menu de gestion de trabajadores.
     */
    @Override
    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        escaner.nextLine();
        
        return new VistaMenuGestionTrabajadoresConsola(
            this.gestionTrabjadores,
            this.almacen,
            this.dashBoard
        );
    }
}
