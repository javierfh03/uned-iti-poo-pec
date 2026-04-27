package interfaz;

import java.util.Scanner;
import vehiculos.Vehiculo;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import interfaz.Vista;

public class VistaObtenerVehiculosConsola extends Vista
{
    public VistaObtenerVehiculosConsola(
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
        System.out.println("|Listado de Vehiculos en Almacen           |");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Ver Turismos                           |");
        System.out.println("|2. Ver Deportivos                         |");
        System.out.println("|3. Ver Furgonetas                         |");
        System.out.println("|0. Volver                                 |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.println("Selecciona una opcion [0-3]: ");
    }

    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        int opcion = escaner.nextInt();
        escaner.nextLine();

        Vehiculo[] vehiculosAMostrar;
        String filtro;

        switch (opcion) 
        {
            case 1: 
                filtro = "Turismos";
                vehiculosAMostrar = this.almacen.obtenerTurismos();
                break;
            case 2: 
                filtro = "Deportivos";
                vehiculosAMostrar = this.almacen.obtenerDeportivos();
                break;
            case 3: 
                filtro = "Furgonetas";
                vehiculosAMostrar = this.almacen.obtenerFurgonetas();
                break;
            case 0:
                return new VistaGestionAlmacenConsola(this.gestionTrabjadores, this.almacen, this.dashBoard);
            default: 
                return this;
        }

        System.out.println("\n--- Listado de vehiculos (" + filtro + ") ---");
        
        if (vehiculosAMostrar.length == 0) {
            System.out.println("No hay " + filtro.toLowerCase() + " en el almacen.");
        } else {
            for (Vehiculo v : vehiculosAMostrar) 
            {
                System.out.println(v.toString());
            }
        }

        System.out.println("\nPulsa enter para continuar");
        escaner.nextLine();
        
        return this;
    }
}
