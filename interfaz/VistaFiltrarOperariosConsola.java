package interfaz;
 
import java.util.Scanner;
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import trabajadores.Operario;
import trabajadores.Trabajador;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
 
/**
 * Clase que representa la vista de consola para filtrar operarios por productividad y orden alfabetico.
 */
public class VistaFiltrarOperariosConsola extends Vista
{
    /**
     * Constructor de la clase que inicializa la vista de filtrado de operarios con los gestores del sistema.
     */
    public VistaFiltrarOperariosConsola (
        GestionTrabajadores gestionTrabjadores,
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
    /**
     * Metodo que muestra por consola la cabecera de la vista de filtrado de operarios.
     */
    @Override
    public void pintarVista()
    {
        System.out.print("\u000C");
        System.out.println("Filtro de operarios");
        System.out.println("-------------------\n");
    }
    
    /**
     * Metodo que solicita los criterios de filtrado al usuario y muestra los operarios que coinciden.
     */
    @Override
    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        int productividadMinima = 0;
        int productividadMaxima = 0;
        Operario[] operarios = this.gestionTrabjadores.obtenerTodosLosOperarios();
        boolean ordenarAlfabeticamente = true;
        
        System.out.print("\n¿Ordenar alfabeticamente? [S|N]: ");
        ordenarAlfabeticamente = escaner.next().charAt(0) == 's';
        
        System.out.print("Productividad minima: ");
        productividadMinima = escaner.nextInt();
        
        System.out.print("\nProductividad maxima: ");
        productividadMaxima = escaner.nextInt();
        
        if (ordenarAlfabeticamente) {
            Arrays.sort(operarios, Comparator.comparing(Operario::getNombre));
        }
        
        for (Operario operario : operarios)
        {
            if (
                operario.getNumeroMontajesRealizados() >= productividadMinima
                && operario.getNumeroMontajesRealizados() <= productividadMaxima
            )
            {
                System.out.println("\n" + operario.toString());
            }
        }
        
        System.out.println("\n\nPulse enter para continuar");
        escaner.nextLine();
        escaner.nextLine();
        
        return new VistaMenuGestionTrabajadoresConsola(
            this.gestionTrabjadores,
            this.almacen,
            this.dashBoard
        );
    }
}
