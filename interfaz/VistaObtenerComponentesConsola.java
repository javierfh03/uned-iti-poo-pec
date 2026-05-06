package interfaz;
 
import java.util.Scanner;
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import vehiculos.Tapiceria;
import vehiculos.Rueda;
import vehiculos.Motor;
import java.time.LocalDate;
 
/**
 * Clase que representa la vista de consola para listar los componentes almacenados en el almacen.
 */
public class VistaObtenerComponentesConsola extends Vista
{
    /**
     * Constructor de la clase que inicializa la vista de obtener componentes con los gestores del sistema.
     */
    public VistaObtenerComponentesConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
    /**
     * Metodo que muestra por consola las opciones de tipos de componente disponibles para listar.
     */
    @Override
    public void pintarVista()
    {
        System.out.print("\u000C");
        System.out.println("+------------------------------------------+");
        System.out.println("|Gestion del almacen                       |");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Listar ruedas                          |");
        System.out.println("|2. Listar tapicerias                      |");
        System.out.println("|3. Listar motores                         |");
        System.out.println("|0. Volver                                 |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.println("Selecciona una opcion [0-3]: ");
    }
    
    /**
     * Metodo que gestiona la entrada del usuario y muestra el listado de componentes segun la opcion seleccionada.
     */
    @Override
    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        int opcion = escaner.nextInt();
        int cantidadTapiceriaAlcantara = 0;
        int cantidadTapiceriaCuero = 0;
        int cantidadTapiceriaTela = 0;
        String formato = "%d x %s";
        
        escaner.nextLine(); 
        
        System.out.print("\u000C");
 
        switch (opcion) 
        {
            case 1:
                System.out.println("\n--- Ruedas almacenadas ---");
                for (Rueda rueda : this.almacen.obtenerRuedas()) {
                    System.out.println(rueda);
                }
                System.out.println("\nPulsa enter para continuar");
                escaner.nextLine();
                break;
                
            case 2:
                System.out.println("\n--- Tapicerias almacenadas ---");
                for (Tapiceria tapiceria : this.almacen.obtenerTapicerias()) {
                    switch (tapiceria)
                    {
                        case Tapiceria.ALCANTARA:
                            cantidadTapiceriaAlcantara += 1;
                            continue;
                        case Tapiceria.CUERO:
                            cantidadTapiceriaCuero += 1;
                            continue;
                        case Tapiceria.TELA:
                            cantidadTapiceriaTela += 1;
                            continue;
                    }
                }
                
                System.out.println(String.format(formato, cantidadTapiceriaAlcantara, "Alcantara"));
                System.out.println(String.format(formato, cantidadTapiceriaCuero, "Cuero"));
                System.out.println(String.format(formato, cantidadTapiceriaTela, "Tela"));
 
                System.out.println("\nPulsa enter para continuar");
                escaner.nextLine();
                break;
                
            case 3:
                System.out.println("\n--- Motores almacenados ---");
                for (Motor motor : this.almacen.obtenerMotores()) {
                    System.out.println(motor);
                }
                System.out.println("\nPulsa enter para continuar");
                escaner.nextLine();
                break;
                
            case 0:
                return new VistaGestionAlmacenConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
        }
        
        return this;
    }
}
