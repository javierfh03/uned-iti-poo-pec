package interfaz;
 
import java.util.Scanner;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
 
/**
 * Clase que representa la vista del menu del dashboard en consola.
 */
public class VistaDashboardConsola extends Vista
{
    /**
     * Constructor de la clase que inicializa la vista del dashboard con los gestores del sistema.
     */
    public VistaDashboardConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
    /**
     * Metodo que muestra por consola las opciones del menu del dashboard.
     */
    @Override
    public void pintarVista()
    {
        System.out.print("\u000C");
        System.out.println("+------------------------------------------+");
        System.out.println("|Dashboard                                 |");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Preparar cadena                        |");
        System.out.println("|2. Ver historico de la cadenas de montaje |");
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
                return new VistaPrepararCadenaConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 2:
                return new VistaHistoricoMontajesConsola(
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
 
