package interfaz;
 
import java.util.Scanner;
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import java.time.LocalDate;
 
/**
 * Clase que representa la vista de consola para seleccionar el tipo de componente a agregar al almacen.
 */
public class VistaAgregarComponenteConsola extends Vista
{
    /**
     * Constructor de la clase que inicializa la vista de agregar componente con los gestores del sistema.
     */
    public VistaAgregarComponenteConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
    /**
     * Metodo que muestra por consola las opciones de tipos de componente disponibles para agregar.
     */
    @Override
    public void pintarVista()
    {
        System.out.print("\u000C");
        System.out.println("+------------------------------------------+");
        System.out.println("|Aniadir componente                        |");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Rueda                                  |");
        System.out.println("|2. Tapiceria                              |");
        System.out.println("|3. Motor                                  |");
        System.out.println("|0. Volver                                 |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.println("Selecciona tipo de componente [0-3]: ");
    }
    
    /**
     * Metodo que gestiona la entrada del usuario y retorna la vista correspondiente al tipo de componente seleccionado.
     */
    @Override
    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        int opcion = escaner.nextInt();
        
        switch (opcion) 
        {
            case 1:
                return new VistaAgregarRuedaConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 2:
                return new VistaAgregarTapiceriaConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 3:
                return new VistaAgregarMotorConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
        }
        
        return new VistaGestionAlmacenConsola(
            this.gestionTrabjadores,
            this.almacen,
            this.dashBoard
        );
 
    }
}
