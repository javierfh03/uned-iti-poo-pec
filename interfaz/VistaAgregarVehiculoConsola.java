package interfaz;

import java.util.Scanner;
import vehiculos.Vehiculo;
import vehiculos.Turismo;
import vehiculos.Deportivo;
import vehiculos.Furgoneta;
import vehiculos.Motor;
import vehiculos.Tapiceria;
import vehiculos.Rueda;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import interfaz.Vista;

/**
 * Write a description of class VistaAgregarVehiculoConsola here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class VistaAgregarVehiculoConsola extends Vista
{
    public VistaAgregarVehiculoConsola(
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
        System.out.println("| Agregar nuevo vehiculo                   |");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Agregar Turismo                        |");
        System.out.println("|2. Agregar Deportivo                      |");
        System.out.println("|3. Agregar Furgoneta                      |");
        System.out.println("|0. Volver                                 |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.println("Selecciona una opcion [0-3]: ");
    }

    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        int opcion = escaner.nextInt();
        escaner.nextLine();

        if (opcion == 0) {
            return new VistaGestionAlmacenConsola(this.gestionTrabjadores, this.almacen, this.dashBoard);
        }
        System.out.print("\u000C");

        try {
            Motor[] motores = this.almacen.obtenerMotores();
            System.out.println("\n--- Selecciona un motor ---");
            for (int i = 0; i < motores.length; i++) {
                System.out.println((i + 1) + ". " + motores[i]);
            }
            System.out.print("Eleccion: ");
            int idxMotor = escaner.nextInt() - 1;
            Motor motorSeleccionado = this.almacen.extraerMotor(motores[idxMotor]);

            Tapiceria[] tapicerias = this.almacen.obtenerTapicerias();
            System.out.println("\n--- Selecciona una tapiceria ---");
            for (int i = 0; i < tapicerias.length; i++) {
                System.out.println((i + 1) + ". " + tapicerias[i]);
            }
            System.out.print("Eleccion: ");
            int idxTapiceria = escaner.nextInt() - 1;
            Tapiceria tapiceriaSeleccionada = this.almacen.extraerTapiceria(tapicerias[idxTapiceria]);

            Rueda[] stockRuedas = this.almacen.obtenerRuedas();
            System.out.println("\n--- Selecciona una rueda ---");
            for (int j = 0; j < stockRuedas.length; j++) {
                System.out.println((j + 1) + ". " + stockRuedas[j]);
            }
            System.out.print("Eleccion: ");
            int idxRueda = escaner.nextInt() - 1;
            Rueda ruedaSeleccionada = this.almacen.extraerRueda(stockRuedas[idxRueda]);
            escaner.nextLine();

            System.out.print("\nIntroduce el peso del vehiculo: ");
            double peso = escaner.nextDouble();
            
            System.out.print("Introduce el peso maximo: ");
            double pesoMaximo = escaner.nextDouble();
            escaner.nextLine();
            
            System.out.print("Introduce el color del vehiculo: ");
            String color = escaner.nextLine();

            Vehiculo nuevoVehiculo = null;

            switch (opcion) {
                case 1:
                    nuevoVehiculo = new Turismo(peso, pesoMaximo, color, motorSeleccionado, tapiceriaSeleccionada, ruedaSeleccionada);
                    break;
                case 2:
                    nuevoVehiculo = new Deportivo(peso, pesoMaximo, color, motorSeleccionado, tapiceriaSeleccionada, ruedaSeleccionada);
                    break;
                case 3:
                    nuevoVehiculo = new Furgoneta(peso, pesoMaximo, color, motorSeleccionado, tapiceriaSeleccionada, ruedaSeleccionada);
                    break;
                default:
                    return this;
            }

            if (nuevoVehiculo != null) {
                this.almacen.agregarVehiculo(nuevoVehiculo);
                System.out.print("\nVehiculo agregado correctamente");
            }

        } catch (Exception e) {
            System.err.print("\nNo se pudo agregar el vehiculo (indice invalido o falta de piezas)");
        }

        System.out.println(", pulsa enter para continuar");
        escaner.nextLine();
        
        return this;
    }
}