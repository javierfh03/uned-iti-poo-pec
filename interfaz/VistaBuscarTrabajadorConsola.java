package interfaz;

import java.util.Scanner;
import java.util.NoSuchElementException;
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import trabajadores.Trabajador;

/**
 * Write a description of class VistaBuscarTrabajadorConsola here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VistaBuscarTrabajadorConsola extends Vista
{
    public VistaBuscarTrabajadorConsola(GestionTrabajadores gestionTrabjadores, Almacen almacen) 
    {
        super(gestionTrabjadores, almacen);
    }
    
    public void pintarVista()
    {
        System.out.print("\u000C");
        System.out.println("Introduzca el DNI del trabajador: ");
    }
    
    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        
        try 
        {
            Trabajador trabajador = this.gestionTrabjadores.buscarTrabajadorPorDni(
                escaner.nextLine()
            );
            
            System.out.println(trabajador.toString());
        }
        catch (NoSuchElementException ex)
        {
            System.err.println(ex.getMessage());
        }
        
        System.out.println("Pulse enter para continuar");
        escaner.nextLine();
        
        return new VistaMenuGestionTrabajadoresConsola(
            this.gestionTrabjadores,
            this.almacen
        );
    }
}