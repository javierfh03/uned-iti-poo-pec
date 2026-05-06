package interfaz;
 
import java.util.Scanner;
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
 
/**
 * Clase que representa la vista del menu principal del sistema en consola.
 */
public class VistaMenuPrincipalConsola extends Vista
{
    /**
     * Constructor de la clase que inicializa la vista del menu principal con los gestores del sistema.
     */
    public VistaMenuPrincipalConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
    /**
     * Metodo que muestra por consola las opciones del menu principal del sistema.
     */
    @Override
    public void pintarVista()
    {
        System.out.print("\u000C");
        System.out.println("+------------------------------------------+");
        System.out.println("|Sistema de gestion de fabrica de vehiculos|");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Gestion de trabajadores                |");
        System.out.println("|2. Gestion de almacen                     |");
        System.out.println("|3. Dashboard                              |");
        System.out.println("|4. Iniciar simulador                      |");
        System.out.println("|0. Salir del sistema                      |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.println("Selecciona una opcion [0-4]: ");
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
                return new VistaMenuGestionTrabajadoresConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 2:
                return new VistaGestionAlmacenConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 3:
                return new VistaDashboardConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 4:
                return new VistaIniciarSimuladorConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 0:
                System.exit(0);
        }
        
        return this;
    }
}
