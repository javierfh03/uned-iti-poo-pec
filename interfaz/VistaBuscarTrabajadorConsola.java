package interfaz;
 
import java.util.Scanner;
import java.util.NoSuchElementException;
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import trabajadores.Trabajador;
 
/**
 * Clase que representa la vista de consola para buscar un trabajador por su DNI.
 */
public class VistaBuscarTrabajadorConsola extends Vista
{
    /**
     * Constructor de la clase que inicializa la vista de busqueda de trabajador con los gestores del sistema.
     */
    public VistaBuscarTrabajadorConsola(
        GestionTrabajadores gestionTrabjadores,
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
    /**
     * Metodo que muestra por consola la cabecera de la vista de busqueda de trabajador.
     */
    @Override
    public void pintarVista()
    {
        System.out.print("\u000C");
        System.out.println("Buscar trabajador");
        System.out.println("-----------------\n");
    }
    
    /**
     * Metodo que solicita el DNI al usuario, busca el trabajador y muestra el resultado o un mensaje de error.
     */
    @Override
    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        
        System.out.println("Introduzca el DNI del trabajador: ");
        try 
        {
            Trabajador trabajador = this.gestionTrabjadores.buscarTrabajadorPorDni(
                escaner.nextLine()
            );
            
            System.out.println(trabajador.toString());
        }
        catch (NoSuchElementException ex)
        {
            //  Captura NoSuchElementException si no se encuentra el trabajador con el DNI proporcionado.
            System.err.println(ex.getMessage());
        }
        
        System.out.println("Pulse enter para continuar");
        escaner.nextLine();
        
        return new VistaMenuGestionTrabajadoresConsola(
            this.gestionTrabjadores,
            this.almacen,
            this.dashBoard
        );
    }
}
