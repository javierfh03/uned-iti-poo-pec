package interfaz;
 
import java.util.Scanner;
import java.util.ArrayList;
import vehiculos.Vehiculo;
import vehiculos.Turismo;
import vehiculos.Deportivo;
import vehiculos.Furgoneta;
import vehiculos.EstadoVehiculo;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
 
/**
 * Clase que representa la vista de consola para asignar vehiculos a las cadenas de montaje.
 */
public class VistaPrepararCadenaConsola extends Vista
{
    /**
     * Constructor de la clase que inicializa la vista de preparar cadena con los gestores del sistema.
     */
    public VistaPrepararCadenaConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
    /**
     * Metodo que muestra por consola las opciones de cadenas de montaje disponibles para asignar vehiculos.
     */
    @Override
    public void pintarVista()
    {
        System.out.print("\u000C");
        System.out.println("+------------------------------------------+");
        System.out.println("|Preparar cadena de montaje                |");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Asignar vehiculo a cadena Turismo      |");
        System.out.println("|2. Asignar vehiculo a cadena Deportivo    |");
        System.out.println("|3. Asignar vehiculo a cadena Furgoneta    |");
        System.out.println("|0. Volver                                 |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.print("Selecciona una opcion [0-3]: ");
    }
 
    /**
     * Metodo que gestiona la entrada del usuario y ejecuta la asignacion del vehiculo a la cadena seleccionada.
     */
    @Override
    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        int opcion = escaner.nextInt();
        escaner.nextLine();
 
        if (opcion == 0) 
        {
            return new VistaDashboardConsola(
                this.gestionTrabjadores, 
                this.almacen,
                this.dashBoard
            );
        }
        
        System.out.print("\u000C");
 
        switch (opcion) 
        {
            case 1: 
                asignarVehiculoTurismo(escaner);
                break;
            case 2: 
                asignarVehiculoDeportivo(escaner);
                break;
            case 3: 
                asignarVehiculoFurgoneta(escaner);
                break;
            default:
                System.out.println("Opcion no valida.");
                break;
        }
 
        System.out.println("\nPulsa enter para continuar");
        escaner.nextLine();
        return this;
    }
 
    /**
     * Metodo privado que muestra los turismos disponibles y asigna el seleccionado a la cadena de montaje de turismos.
     */
    private void asignarVehiculoTurismo(Scanner escaner) {
        ArrayList<Turismo> disponibles = new ArrayList<>();
        
 
        for (Vehiculo vehiculo : this.almacen.obtenerVehiculos()) {
            if (vehiculo instanceof Turismo && vehiculo.getEstadoVehiculo() == EstadoVehiculo.CHASIS) {
                disponibles.add((Turismo) vehiculo);
            }
        }
 
        if (disponibles.isEmpty()) {
            System.out.println("No hay Turismos en el almacen para asignar.");
            return;
        }
 
        System.out.println("Selecciona un vehiculo turismo:");
        for (int i = 0; i < disponibles.size(); i++) {
            Turismo turismo = disponibles.get(i);
            System.out.printf("%d. %s\n", i + 1, turismo.toString());
        }
        
        System.out.print("\nOpcion: ");
        int seleccion = escaner.nextInt();
        escaner.nextLine();
 
        if (seleccion > 0 && seleccion <= disponibles.size()) {
            this.dashBoard.getCadenaMontajeTutismos().setVehiculoEnConstruccion(
                this.almacen.extraerTurismo(disponibles.get(seleccion - 1))
            );
            System.out.println("Turismo asignado correctamente a la cadena");
        } else {
            System.out.println("Seleccion invalida.");
        }
    }
 
    /**
     * Metodo privado que muestra los deportivos disponibles y asigna el seleccionado a la cadena de montaje de deportivos.
     */
    private void asignarVehiculoDeportivo(Scanner escaner) {
        ArrayList<Deportivo> disponibles = new ArrayList<>();
        
        for (Vehiculo vehiculo : this.almacen.obtenerVehiculos()) {
            if (vehiculo instanceof Deportivo && vehiculo.getEstadoVehiculo() == EstadoVehiculo.CHASIS) {
                disponibles.add((Deportivo) vehiculo);
            }
        }
 
        if (disponibles.isEmpty()) {
            System.out.println("No hay Deportivos en el almacen para asignar.");
            return;
        }
 
        System.out.println("Selecciona un vehiculo deportivo:");
        for (int i = 0; i < disponibles.size(); i++) {
            Deportivo deportivo = disponibles.get(i);
            System.out.printf("%d. %s\n",  i + 1, deportivo.toString());
        }
        
        System.out.print("\nOpcion: ");
        int seleccion = escaner.nextInt();
        escaner.nextLine();
 
        if (seleccion > 0 && seleccion <= disponibles.size()) {
            this.dashBoard.getCadenaMontajeDeportivos().setVehiculoEnConstruccion(
                this.almacen.extraerDeportivo(disponibles.get(seleccion - 1))
            );
            System.out.println("Deportivo asignado correctamente a la cadena");
        } else {
            System.out.println("Seleccion invalida.");
        }
    }
 
    /**
     * Metodo privado que muestra las furgonetas disponibles y asigna la seleccionada a la cadena de montaje de furgonetas.
     */
    private void asignarVehiculoFurgoneta(Scanner escaner) {
        ArrayList<Furgoneta> disponibles = new ArrayList<>();
        
        for (Vehiculo vehiculo : this.almacen.obtenerVehiculos()) {
            if (vehiculo instanceof Furgoneta && vehiculo.getEstadoVehiculo() == EstadoVehiculo.CHASIS) {
                disponibles.add((Furgoneta) vehiculo);
            }
        }
 
        if (disponibles.isEmpty()) {
            System.out.println("No hay Furgonetas en el almacen para asignar.");
            return;
        }
 
        System.out.println("Selecciona una furgoneta:");
        for (int i = 0; i < disponibles.size(); i++) {
            Furgoneta furgoneta = disponibles.get(i);
            System.out.printf("%d. %s\n", i + 1, furgoneta.toString());
        }
        
        System.out.print("\nOpcion: ");
        int seleccion = escaner.nextInt();
        escaner.nextLine();
 
        if (seleccion > 0 && seleccion <= disponibles.size()) {
            this.dashBoard.getCadenaMontajeFurgonetas().setVehiculoEnConstruccion(
                this.almacen.extraerFurgoneta(disponibles.get(seleccion - 1))
            );
            System.out.println("Furgoneta asignada correctamente a la cadena");
        } else {
            System.out.println("Seleccion invalida.");
        }
    }
}
