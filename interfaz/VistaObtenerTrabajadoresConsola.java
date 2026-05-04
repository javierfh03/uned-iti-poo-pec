package interfaz;

import java.util.Scanner;
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import trabajadores.Trabajador;

/**
 * Write a description of class VistaObtenerTrabajadoresConsola here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VistaObtenerTrabajadoresConsola extends Vista
{
    public VistaObtenerTrabajadoresConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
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