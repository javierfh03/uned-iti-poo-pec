package interfaz;
 
import java.util.Scanner;
import vehiculos.Motor;
import vehiculos.Electrico;
import vehiculos.Gasolina;
import vehiculos.Hibrido;
import gestion.Almacen;
import gestion.GestionTrabajadores;
import gestion.DashBoard;
 
/**
 * Clase que representa la vista de consola para agregar un nuevo motor al almacen.
 */
public class VistaAgregarMotorConsola extends Vista
{
    /**
     * Constructor de la clase que inicializa la vista de agregar motor con los gestores del sistema.
     */
    public VistaAgregarMotorConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
    /**
     * Metodo que muestra por consola las opciones de tipos de motor disponibles para agregar.
     */
    @Override
    public void pintarVista()
    {
        System.out.print("\u000C");
        System.out.println("+------------------------------------------+");
        System.out.println("|Aniadir motor                             |");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Motor Electrico                        |");
        System.out.println("|2. Motor Gasolina                         |");
        System.out.println("|3. Motor Hibrido                          |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.println("Selecciona tipo de motor [1-3]: ");
    }
    
    /**
     * Metodo que recoge los datos del motor por consola y lo agrega al almacen.
     */
    @Override
    public Vista manejarEntrada() {
        Scanner escaner = new Scanner(System.in);
        int opcion = escaner.nextInt();
        escaner.nextLine();
 
        if (opcion >= 1 && opcion <= 3) {
            System.out.print("- Cilindrada (cc): ");
            double cilindrada = escaner.nextDouble();
            System.out.print("\n");
            
            System.out.print("- Potencia (cv): ");
            double potencia = escaner.nextDouble();
            System.out.print("\n");
            
            System.out.print("- Numero de cilindros: ");
            int numCilindros = escaner.nextInt();
            System.out.print("\n");
            
            escaner.nextLine();
 
            switch (opcion) {
                case 1:
                    this.almacen.agregarMotor(
                        new Electrico(cilindrada, potencia, numCilindros)
                    );
                    break;
                case 2:
                    this.almacen.agregarMotor(
                        new Gasolina(cilindrada, potencia, numCilindros)
                    );
                    break;
                case 3:
                    this.almacen.agregarMotor(
                        new Hibrido(cilindrada, potencia, numCilindros)
                    );
                    break;
            }
 
            System.out.print("Nuevo motor agregado al almacen, pulse intro para continuar");
            escaner.nextLine();
        }
 
        return new VistaAgregarComponenteConsola(
            this.gestionTrabjadores,
            this.almacen,
            this.dashBoard
        );
    }
}
