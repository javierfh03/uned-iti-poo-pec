package interfaz;
 
import java.util.Scanner;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
 
/**
 * Clase que representa la vista del menu de gestion del almacen en consola.
 */
public class VistaGestionAlmacenConsola extends Vista
{
    /**
     * Constructor de la clase que inicializa la vista de gestion del almacen con los gestores del sistema.
     */
    public VistaGestionAlmacenConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
    /**
     * Metodo que muestra por consola las opciones del menu de gestion del almacen.
     */
    @Override
    public void pintarVista()
    {
        System.out.print("\u000C");
        System.out.println("+------------------------------------------+");
        System.out.println("|Gestion del almacen                       |");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Añadir componentes                     |");
        System.out.println("|2. Añadir vehiculo                        |");
        System.out.println("|3. Ver componentes                        |");
        System.out.println("|4. Ver vehiculos                          |");
        System.out.println("|5. Filtrar componentes                    |");
        System.out.println("|6. Filtrar vehiculos                      |");
        System.out.println("|0. Volver                                 |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.println("Selecciona una opcion [0-6]: ");
    }
    
    /**
     * Metodo que gestiona la entrada del usuario y retorna la vista correspondiente a la opcion seleccionada.
     */
    @Override
    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        int opcion = escaner.nextInt();
        
        switch (opcion) 
        {
            case 1:
                return new VistaAgregarComponenteConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 2:
                return new VistaAgregarVehiculoConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 3:
                return new VistaObtenerComponentesConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 4:
                return new VistaObtenerVehiculosConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 5:
                return new VistaFiltrarComponentesConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 6:
                return new VistaFiltrarVehiculosConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 0:
                return new VistaMenuPrincipalConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
        }
        
        return this;
    }
}
