package interfaz;

import java.util.Scanner;
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;

/**
 * Write a description of class GestionUsuariosConsola here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VistaMenuGestionTrabajadoresConsola extends Vista
{
    public VistaMenuGestionTrabajadoresConsola(GestionTrabajadores gestionTrabjadores, Almacen almacen) 
    {
        super(gestionTrabjadores, almacen);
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
        System.out.println("|4. Filtros de Operarios                   |");
        System.out.println("|0. Volver                                 |");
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
                return new VistaAgregarTrabajadorConsola(
                    this.gestionTrabjadores,
                    this.almacen
                );
            case 2:
                return new VistaObtenerTrabajadoresConsola(
                    this.gestionTrabjadores,
                    this.almacen
                );
            case 3:
                return new VistaBuscarTrabajadorConsola(
                    this.gestionTrabjadores,
                    this.almacen
                );
            case 0:
                return new VistaMenuPrincipalConsola(
                    this.gestionTrabjadores,
                    this.almacen
                );
        }
        
        return this;
    }
}