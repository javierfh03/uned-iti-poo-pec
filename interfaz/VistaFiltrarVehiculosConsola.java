package interfaz;

import java.util.Scanner;
import vehiculos.Vehiculo;
import vehiculos.Turismo;
import vehiculos.Deportivo;
import vehiculos.Furgoneta;
import vehiculos.EstadoVehiculo;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import interfaz.Vista;

/**
 * Write a description of class VistaFiltrarVehiculosConsola here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VistaFiltrarVehiculosConsola extends Vista
{
    public VistaFiltrarVehiculosConsola(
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
        System.out.println("|Filtrar vehiculos                         |");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Filtrar Turismos                       |");
        System.out.println("|2. Filtrar Deportivos                     |");
        System.out.println("|3. Filtrar Furgonetas                     |");
        System.out.println("|0. Volver                                 |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.print("Selecciona una opcion [0-3]: ");
    }

    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        int tipo = escaner.nextInt();
        escaner.nextLine();

        if (tipo == 0) 
        {
            return new VistaGestionAlmacenConsola(
                this.gestionTrabjadores, 
                this.almacen,
                this.dashBoard
            );
        }
        
        System.out.print("\u000C");

        filtrarVehiculosPorTipo(escaner, tipo);

        System.out.println("\nPulsa enter para continuar");
        escaner.nextLine();
        return this;
    }

    private void filtrarVehiculosPorTipo(Scanner escaner, int tipoSeleccionado) {
        System.out.println("\nCampos: \n1. Color\n2. Plazas\n3. Peso\n4. Peso Maximo");
        System.out.print("Elige campo: ");
        int campo = escaner.nextInt(); 
        escaner.nextLine();
        
        System.out.print("Valor a buscar (exacto): ");
        String valor = escaner.nextLine().toLowerCase();

        for (Vehiculo vehiculo : this.almacen.obtenerVehiculos()) {
            boolean coincidencia = false;
            boolean esTipoCorrecto = false;
            
            if (vehiculo.getEstadoVehiculo() != EstadoVehiculo.COMPLETO)
            {
                continue;
            }

            if (tipoSeleccionado == 1 && vehiculo instanceof Turismo)
            {
                 esTipoCorrecto = true;
            }
            else if (tipoSeleccionado == 2 && vehiculo instanceof Deportivo) 
            {
                esTipoCorrecto = true;
            }
            else if (tipoSeleccionado == 3 && vehiculo instanceof Furgoneta)
            {
                esTipoCorrecto = true;
            }

            if (esTipoCorrecto) {
                switch(campo) {
                    case 1: 
                        coincidencia = valor.equals(vehiculo.getColor().toLowerCase()); 
                        break;
                    case 2: 
                        coincidencia = valor.equals(String.valueOf(vehiculo.getNumeroPlazas())); 
                        break;
                    case 3: 
                        coincidencia = valor.equals(String.valueOf(vehiculo.getPeso())); 
                        break;
                    case 4: 
                        coincidencia = valor.equals(String.valueOf(vehiculo.getPesoMaximo())); 
                        break;
                }
            }
            
            if (coincidencia) {
                System.out.println(vehiculo.toString());
            }
        }
    }
}