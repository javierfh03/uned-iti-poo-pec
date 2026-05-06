package interfaz;
 
import java.util.Scanner;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
 
/**
 * Clase que representa la vista de consola para seleccionar la dificultad del simulador de montaje.
 */
public class VistaIniciarSimuladorConsola extends Vista 
{
    /**
     * Constructor de la clase que inicializa la vista de iniciar simulador con los gestores del sistema.
     */
    public VistaIniciarSimuladorConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen, 
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
 
    /**
     * Metodo que muestra por consola las opciones de dificultad del simulador.
     */
    @Override
    public void pintarVista() 
    {
        System.out.print("\u000C");
        System.out.println("+------------------------------------------+");
        System.out.println("|Iniciar simulador                         |");
        System.out.println("+------------------------------------------+");
        System.out.println("| 1. Simple                                |");
        System.out.println("| 2. Complejo                              |");
        System.out.println("| 3. Muy Complejo                          |");
        System.out.println("| 0. Volver                                |");
        System.out.println("+------------------------------------------+\n\n");
        System.out.print("Selecciona dificultad [0-3]: ");
    }
    
    /**
     * Metodo que gestiona la entrada del usuario y retorna la vista del simulador con la dificultad seleccionada.
     */
    @Override
    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        int opcion = escaner.nextInt();
        
        System.out.print("\u000C");
        switch (opcion) 
        {
            case 1:
                return new VistaSimuladorSimpleConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 2:
                return new VistaSimuladorComplejaConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
                
            case 3:
                return new VistaSimuladorMuyComplejaConsola(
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
 