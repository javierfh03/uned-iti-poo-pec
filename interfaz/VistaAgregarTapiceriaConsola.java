package interfaz;
 
import java.util.Scanner;
import vehiculos.Tapiceria;
import gestion.Almacen;
import gestion.GestionTrabajadores;
import gestion.DashBoard;
 
/**
 * Clase que representa la vista de consola para agregar una nueva tapiceria al almacen.
 */
public class VistaAgregarTapiceriaConsola extends Vista
{
    /**
     * Constructor de la clase que inicializa la vista de agregar tapiceria con los gestores del sistema.
     */
    public VistaAgregarTapiceriaConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
    /**
     * Metodo que muestra por consola las opciones de tipos de tapiceria disponibles para agregar.
     */
    @Override
    public void pintarVista()
    {
        System.out.print("\u000C");
        System.out.println("+------------------------------------------+");
        System.out.println("|Aniadir tapiceria                         |");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Tela                                   |");
        System.out.println("|2. Cuero                                  |");
        System.out.println("|3. Alcantara                              |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.println("Selecciona tipo de tapiceria [1-3]: ");
    }
    
    /**
     * Metodo que recoge la seleccion de tapiceria del usuario y la agrega al almacen.
     */
    @Override
    public Vista manejarEntrada() {
        Scanner escaner = new Scanner(System.in);
        int opcion = escaner.nextInt();
        escaner.nextLine();
 
        if (opcion >= 1 && opcion <= 3) {            
            Tapiceria tipoSeleccionado = null;
            switch (opcion) {
                case 1:
                    tipoSeleccionado = Tapiceria.TELA;
                    break;
                case 2:
                    tipoSeleccionado = Tapiceria.CUERO;
                    break;
                case 3:
                    tipoSeleccionado = Tapiceria.ALCANTARA;
                    break;
            }
 
            if (tipoSeleccionado != null) {
                this.almacen.agregarTapiceria(tipoSeleccionado);
            }
 
            System.out.print("Nueva tapiceria agregada al almacen, pulse intro para continuar");
            escaner.nextLine();
        }
 
        return new VistaAgregarComponenteConsola(
            this.gestionTrabjadores,
            this.almacen,
            this.dashBoard
        );
    }
}
 
