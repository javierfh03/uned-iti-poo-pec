package interfaz;

import java.util.Scanner;
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;

/**
 * Write a description of class MenuPrincipalConsola here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VistaMenuPrincipalConsola extends Vista
{
    public VistaMenuPrincipalConsola(GestionTrabajadores gestionTrabjadores, Almacen almacen) 
    {
        super(gestionTrabjadores, almacen);
    }
    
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
    
    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        int opcion = escaner.nextInt();
        
        switch (opcion) 
        {
            case 1:
                return new VistaMenuGestionTrabajadoresConsola(
                    this.gestionTrabjadores,
                    this.almacen
                );
            case 2:
                break;
            case 3:
                break;
            case 0:
                System.exit(0);
        }
        
        return this;
    }
}