package interfaz;
 
import java.util.Scanner;
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
 
/**
 * Clase que representa la vista del menu de gestion de trabajadores en consola.
 */
public class VistaMenuGestionTrabajadoresConsola extends Vista
{
    /**
     * Constructor de la clase que inicializa la vista del menu de gestion de trabajadores con los gestores del sistema.
     */
    public VistaMenuGestionTrabajadoresConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
    /**
     * Metodo que muestra por consola las opciones del menu de gestion de trabajadores.
     */
    @Override
    public void pintarVista()
    {
        System.out.print("\u000C");
        System.out.println("+------------------------------------------+");
        System.out.println("|Gestion de trabajadores                   |");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Almacenar trabajador                   |");
        System.out.println("|2. Obtener todos los trabajadores         |");
        System.out.println("|3. Buscar trabajador                      |");
        System.out.println("|4. Filtrar Operarios                      |");
        System.out.println("|0. Volver                                 |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.println("Selecciona una opcion [0-5]: ");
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
                return new VistaAgregarTrabajadorConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 2:
                return new VistaObtenerTrabajadoresConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 3:
                return new VistaBuscarTrabajadorConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 4:
                return new VistaFiltrarOperariosConsola(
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
 
