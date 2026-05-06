package interfaz;
 
import java.util.Scanner;
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import vehiculos.RuedaNormal;
import vehiculos.RuedaDeportiva;
import vehiculos.RuedaTodoterreno;
import gestion.DashBoard;
import java.time.LocalDate;
 
/**
 * Clase que representa la vista de consola para agregar una nueva rueda al almacen.
 */
public class VistaAgregarRuedaConsola extends Vista
{
    /**
     * Constructor de la clase que inicializa la vista de agregar rueda con los gestores del sistema.
     */
    public VistaAgregarRuedaConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
    /**
     * Metodo que muestra por consola las opciones de tipos de rueda disponibles para agregar.
     */
    @Override
    public void pintarVista()
    {
        System.out.print("\u000C");
        System.out.println("+------------------------------------------+");
        System.out.println("|Aniadir rueda                             |");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Rueda normal                           |");
        System.out.println("|2. Rueda deportiva                        |");
        System.out.println("|3. Rueda todoterreno                      |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.println("Selecciona tipo de rueda [1-3]: ");
    }
    
    /**
     * Metodo que recoge los datos de la rueda por consola y la agrega al almacen.
     */
    @Override
    public Vista manejarEntrada() {
        Scanner escaner = new Scanner(System.in);
        int opcion = escaner.nextInt();
        escaner.nextLine();
 
        if (opcion >= 1 && opcion <= 3) {
            System.out.print("- Ancho de la rueda (mm): ");
            int ancho = escaner.nextInt();
            System.out.print("\n");
            
            System.out.print("- Diametro de la llanta (pulgadas): ");
            int diametro = escaner.nextInt();
            System.out.print("\n");
            
            System.out.print("- Indice de carga (kg): ");
            int indiceCarga = escaner.nextInt();
            System.out.print("\n");
            
            System.out.print("- Codigo de velocidad (km/h): ");
            int codigoVelocidad = escaner.nextInt();
            System.out.print("\n");
            
            escaner.nextLine();
 
            switch (opcion) {
                case 1:
                    this.almacen.agregarRueda(
                        new RuedaNormal(ancho, diametro, indiceCarga, codigoVelocidad)
                    );
                    break;
                case 2:
                    this.almacen.agregarRueda(
                        new RuedaDeportiva(ancho, diametro, indiceCarga, codigoVelocidad)
                    );
                    break;
                case 3:
                    this.almacen.agregarRueda(
                        new RuedaTodoterreno(ancho, diametro, indiceCarga, codigoVelocidad)
                    );
                    break;
            }
 
            System.out.print("Nueva rueda agregada al almacen, pulse intro para continuar");
            escaner.nextLine();
        }
 
        return new VistaAgregarComponenteConsola(
            this.gestionTrabjadores,
            this.almacen,
            this.dashBoard
        );
    }
}
