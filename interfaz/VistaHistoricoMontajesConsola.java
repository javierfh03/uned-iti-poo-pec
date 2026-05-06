package interfaz;

import java.util.Map;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import vehiculos.Vehiculo;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import montaje.CadenaMontaje;

/**
 * Clase que representa la vista de consola para consultar el historial de montajes por cadena.
 */
public class VistaHistoricoMontajesConsola extends Vista 
{
    /**
     * Constructor de la clase que inicializa la vista del historico de montajes con los gestores del sistema.
     */
    public VistaHistoricoMontajesConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen, 
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }

    /**
     * Metodo que muestra por consola las opciones de cadenas de montaje cuyo historico se puede consultar.
     */
    @Override
    public void pintarVista() 
    {
        System.out.print("\u000C");
        System.out.println("+------------------------------------------+");
        System.out.println("|      Historial de Montajes por Cadena    |");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Historico Cadena Turismos              |");
        System.out.println("|2. Historico Cadena Deportivos            |");
        System.out.println("|3. Historico Cadena Furgonetas            |");
        System.out.println("|0. Volver                                 |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.println("Selecciona una opcion [0-3]: ");
    }

    /**
     * Metodo que gestiona la entrada del usuario y muestra el historico de la cadena de montaje seleccionada.
     */
    @Override
    public Vista manejarEntrada() 
    {
        Scanner escaner = new Scanner(System.in);
        int opcion = escaner.nextInt();
        escaner.nextLine();

        CadenaMontaje cadenaSeleccionada = null;
        String nombreCadena = "";

        switch (opcion) 
        {
            case 1:
                nombreCadena = "Turismos";
                cadenaSeleccionada = this.dashBoard.getCadenaMontajeTutismos();
                break;
            case 2:
                nombreCadena = "Deportivos";
                cadenaSeleccionada = this.dashBoard.getCadenaMontajeDeportivos();
                break;
            case 3:
                nombreCadena = "Furgonetas";
                cadenaSeleccionada = this.dashBoard.getCadenaMontajeFurgonetas();
                break;
            case 0:
                return new VistaDashboardConsola(this.gestionTrabjadores, this.almacen, this.dashBoard);
            default:
                return this;
        }

        System.out.print("\u000C");
        System.out.println("\n--- Historial de la Cadena: " + nombreCadena + " ---");
        mostrarRegistros(cadenaSeleccionada);

        System.out.println("\nPulsa enter para continuar");
        escaner.nextLine();
        
        return this;
    }

    /**
     * Metodo privado que muestra los registros del historico de una cadena de montaje formateados con fecha y hora.
     */
    private void mostrarRegistros(CadenaMontaje cadena) 
    {
        Map<LocalDateTime, Vehiculo> registros = cadena.getHistoricoVehiculos().obtenerTodos();
        
        if (registros == null || registros.isEmpty()) 
        {
            System.out.println("No hay registros en esta cadena.");
        } 
        else 
        {
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            for (Map.Entry<LocalDateTime, Vehiculo> entrada : registros.entrySet()) 
            {
                System.out.printf("[%s] -> %s\n", 
                    entrada.getKey().format(formato), 
                    entrada.getValue().toString());
            }
        }
    }
}