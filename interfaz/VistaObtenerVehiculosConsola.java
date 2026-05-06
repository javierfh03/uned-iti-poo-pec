package interfaz;

import java.util.Scanner;
import vehiculos.Vehiculo;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import interfaz.Vista;

/**
 * Clase que representa la vista de consola para listar los vehiculos almacenados filtrados por tipo.
 */
public class VistaObtenerVehiculosConsola extends Vista
{
    /**
     * Constructor de la clase que inicializa la vista de obtener vehiculos con los gestores del sistema.
     */
    public VistaObtenerVehiculosConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
    /**
     * Metodo que muestra por consola las opciones de tipos de vehiculo disponibles para listar.
     */
    @Override
    public void pintarVista()
    {
        System.out.print("\u000C");
        System.out.println("+------------------------------------------+");
        System.out.println("|Listado de vehiculos fabricados en almacen|");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Ver Turismos                           |");
        System.out.println("|2. Ver Deportivos                         |");
        System.out.println("|3. Ver Furgonetas                         |");
        System.out.println("|0. Volver                                 |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.println("Selecciona una opcion [0-3]: ");
    }

    /**
     * Metodo que gestiona la entrada del usuario y muestra los vehiculos del tipo seleccionado.
     */
    @Override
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