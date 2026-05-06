package interfaz;
 
import java.util.Scanner;
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import trabajadores.Trabajador;
import trabajadores.OperarioEstandar;
import trabajadores.MecanicoEstandar;
import trabajadores.GestorPlanta;
import trabajadores.AdministradorSistema;
import java.time.LocalDate;
 
/**
 * Clase que representa la vista de consola para agregar un nuevo trabajador al sistema.
 */
public class VistaAgregarTrabajadorConsola extends Vista
{
    /**
     * Constructor de la clase que inicializa la vista de agregar trabajador con los gestores del sistema.
     */
    public VistaAgregarTrabajadorConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
    /**
     * Metodo que muestra por consola las opciones de tipos de trabajador disponibles para agregar.
     */
    @Override
    public void pintarVista()
    {
        System.out.print("\u000C");
        System.out.println("+------------------------------------------+");
        System.out.println("|Aniadir trabajador                        |");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Operario                               |");
        System.out.println("|2. Mecanico                               |");
        System.out.println("|3. Administrador de sistema               |");
        System.out.println("|4. Gestor planta                          |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.println("Selecciona tipo de trabajador [0-4]: ");
    }
    
    /**
     * Metodo que recoge los datos del trabajador por consola y lo agrega al sistema de gestion.
     */
    @Override
    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        Trabajador trabajador = null;
        int opcion = escaner.nextInt();
        String nombre = null;
        String apellidos = null;
        String dni = null;
        String direccion = null;
        String numeroSeguridadSocial = null;
        double salario = 0;
        
        escaner.nextLine();
        
        if (opcion > 0 && opcion < 5) {
            System.out.print("\u000C");
            System.out.print("- Nombre del trabajador: ");
            nombre = escaner.nextLine();
            System.out.print("\n");
            System.out.print("- Apellidos del trabajador: ");
            apellidos = escaner.nextLine();
            System.out.print("\n");
            System.out.print("- DNI del trabajador: ");
            dni = escaner.nextLine();
            System.out.print("\n");
            System.out.print("- Direccion del trabajador: ");
            direccion = escaner.nextLine();
            System.out.print("\n");
            System.out.print("- Numero de la seguridad social del trabajador: ");
            numeroSeguridadSocial = escaner.nextLine();
            System.out.print("\n");
            System.out.print("- Salario del trabajador: ");
            salario = escaner.nextDouble();
            System.out.print("\n");
        
        
            switch (opcion) 
            {
                case 1:
                    this.gestionTrabjadores.agregar(
                        new OperarioEstandar(
                            nombre,
                            apellidos,
                            dni,
                            direccion,
                            numeroSeguridadSocial,
                            salario,
                            LocalDate.now()
                        )
                    );
                case 2:
                    this.gestionTrabjadores.agregar(
                        new MecanicoEstandar(
                            nombre,
                            apellidos,
                            dni,
                            direccion,
                            numeroSeguridadSocial,
                            salario,
                            LocalDate.now()
                        )
                    );
 
                case 3:
                    this.gestionTrabjadores.agregar(
                        new GestorPlanta(
                            nombre,
                            apellidos,
                            dni,
                            direccion,
                            numeroSeguridadSocial,
                            salario,
                            LocalDate.now()
                        )
                    );
 
                case 4:
                    this.gestionTrabjadores.agregar(
                        new AdministradorSistema(
                            nombre,
                            apellidos,
                            dni,
                            direccion,
                            numeroSeguridadSocial,
                            salario,
                            LocalDate.now()
                        )
                    );
 
            }
            
            System.out.print("Nuevo trabajador agregado, pulse intro para continuar");
            escaner.nextLine();
            escaner.nextLine();
        }
        
        return new VistaMenuGestionTrabajadoresConsola(
            this.gestionTrabjadores,
            this.almacen,
            this.dashBoard
        );
    }
}
