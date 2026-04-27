package interfaz;

import java.util.Scanner;
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;

/**
 * Write a description of class GestionUsuariosConsola here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VistaMenuGestionTrabajadoresConsola extends Vista
{
    public VistaMenuGestionTrabajadoresConsola(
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