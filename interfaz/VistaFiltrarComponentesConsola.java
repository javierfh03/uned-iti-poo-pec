package interfaz;
 
import java.util.Scanner;
import vehiculos.Motor;
import vehiculos.Tapiceria;
import vehiculos.Rueda;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import interfaz.Vista;
 
/**
 * Clase que representa la vista de consola para filtrar componentes del almacen por campo y valor.
 */
public class VistaFiltrarComponentesConsola extends Vista
{
    /**
     * Constructor de la clase que inicializa la vista de filtrado de componentes con los gestores del sistema.
     */
    public VistaFiltrarComponentesConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen,
        DashBoard dashBoard
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
    }
    
    /**
     * Metodo que muestra por consola las opciones de tipos de componente disponibles para filtrar.
     */
    @Override
    public void pintarVista()
    {
        System.out.print("\u000C");
        System.out.println("+------------------------------------------+");
        System.out.println("|Filtrar componentes                       |");
        System.out.println("+------------------------------------------+");
        System.out.println("|1. Filtrar Motores                        |");
        System.out.println("|2. Filtrar Tapicerias                     |");
        System.out.println("|3. Filtrar Ruedas                         |");
        System.out.println("|0. Volver                                 |");
        System.out.println("+------------------------------------------+\n\n\n");
        System.out.print("Selecciona una opcion [0-3]: ");
    }
 
    /**
     * Metodo que gestiona la entrada del usuario y ejecuta el filtrado del tipo de componente seleccionado.
     */
    @Override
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
 
        switch (tipo) 
        {
            case 1: 
                filtrarMotores(escaner); 
                break;
            case 2: 
                filtrarTapicerias(escaner); 
                break;
            case 3: 
                filtrarRuedas(escaner); 
                break;
        }
 
        System.out.println("\nPulsa enter para continuar");
        escaner.nextLine();
        return this;
    }
 
    /**
     * Metodo privado que filtra los motores del almacen por el campo y valor indicados por el usuario.
     */
    private void filtrarMotores(Scanner escaner) {
        System.out.println("\nCampos: \n1. Cilindrada\n2. Potencia\n3. Cilindros");
        System.out.print("Elige campo: ");
        int campo = escaner.nextInt(); 
        escaner.nextLine();
        
        System.out.print("Valor a buscar (exacto): ");
        String valor = escaner.nextLine().toLowerCase();
 
        for (Motor motor : this.almacen.obtenerMotores()) {
            boolean coincidencia = false;
            
            switch(campo) {
                case 1: 
                    coincidencia = valor.equals(String.valueOf(motor.getCilindrada())); 
                    break;
                case 2: 
                    coincidencia = valor.equals(String.valueOf(motor.getPotencia())); 
                    break;
                case 3: 
                    coincidencia = valor.equals(String.valueOf(motor.getNumeroCilindros())); 
                    break;
            }
            
            if (coincidencia) {
                System.out.println(motor.toString());
            }
        }
    }
 
    /**
     * Metodo privado que filtra las tapicerias del almacen por el valor indicado por el usuario.
     */
    private void filtrarTapicerias(Scanner escaner) {
        System.out.print("\nValor a buscar: ");
        String valor = escaner.nextLine().toLowerCase();
        int contador = 0;
 
        for (Tapiceria t : this.almacen.obtenerTapicerias()) {
            if (t.name().contains(valor)) {
                contador++;
            }
        }
 
        System.out.printf("Se han encontrado %d tapicerias que coinciden.\n", contador);
    }
 
    /**
     * Metodo privado que filtra las ruedas del almacen por el campo y valor indicados por el usuario.
     */
    private void filtrarRuedas(Scanner escaner) {
        System.out.println("Campos:\n1. Ancho\n2. Diametro\n3. Carga\n4. Velocidad");
        System.out.print("Elige campo: ");
        int campo = escaner.nextInt(); escaner.nextLine();
        System.out.print("\nValor a buscar: ");
        String valor = escaner.nextLine().toLowerCase();
 
        for (Rueda rueda : this.almacen.obtenerRuedas()) {
            boolean coincidencia = false;
            switch(campo) {
                case 1: 
                    coincidencia = valor.equals(String.valueOf(rueda.getAncho())); 
                    break;
                case 2: 
                    coincidencia = valor.equals(String.valueOf(rueda.getDiametroLlantaPulgadas())); 
                    break;
                case 3: 
                    coincidencia = valor.equals(String.valueOf(rueda.getIndiceCargaKg())); 
                    break;
                case 4: 
                    coincidencia = valor.equals(String.valueOf(rueda.getCodigoVelocidadKmH())); 
                    break;
            }
            
            if (coincidencia)
            {
                System.out.println(rueda.toString());
            }
        }
    }
}
 