package interfaz;

import java.util.Scanner;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;

/**
 * Write a description of class VistaDashboardConsola here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VistaDashboardConsola extends Vista
{
    public VistaDashboardConsola(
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
        System.out.println("+------------------------------------------+");
        System.out.println("|Dashboard                                 |");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Preparar cadena                        |");
        System.out.println("|2. Ver historico de la cadenas de montaje |");
        System.out.println("|0. Volver                                 |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.println("Selecciona una opcion [0-6]: ");
    }
    
    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        int opcion = escaner.nextInt();
        
        switch (opcion) 
        {
            case 1:
                return new VistaPrepararCadenaConsola(
                    this.gestionTrabjadores,
                    this.almacen,
                    this.dashBoard
                );
            case 2:
                return new VistaHistoricoMontajesConsola(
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