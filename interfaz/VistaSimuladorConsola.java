package interfaz;
 
import gestion.GestionTrabajadoresMemoria;
import gestion.AlmacenMemoria;
import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import gestion.Scheduler;
import gestion.GestionTrabajadores;
import trabajadores.GestorPlanta;
import trabajadores.Mecanico;
import trabajadores.MecanicoEstandar;
import trabajadores.AdministradorSistema;
import trabajadores.Operario;
import trabajadores.OperarioEstandar;
import trabajadores.OperarioEstandar;
import java.util.Scanner;
import javax.naming.ServiceUnavailableException;
 
/**
 * Clase abstracta que define la logica base del simulador de montaje de vehiculos en consola.
 */
public abstract class VistaSimuladorConsola extends Vista
{
    protected Scheduler scheduler;
    
    protected static int EJECUTAR_MONTAJE_TURISMOS = 0;
    protected static int EJECUTAR_MONTAJE_DEPORTIVOS = 1;
    protected static int EJECUTAR_MONTAJE_FURGONETAS = 2;
    
    /**
     * Constructor de la clase que inicializa la vista del simulador con los gestores del sistema y el scheduler proporcionado.
     */
    public VistaSimuladorConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen, 
        DashBoard dashBoard,
        Scheduler scheduler
    ) 
    {
        super(gestionTrabjadores, almacen, dashBoard);
        this.scheduler = scheduler;
    }
    
    /**
     * Metodo que ejecuta la simulacion completa de montaje asignando operarios, ejecutando pasos y extrayendo vehiculos.
     */
    @Override
    public void pintarVista()
    {
        if (this.dashBoard.getCadenaMontajeTutismos().getVehiculo() == null
            || this.dashBoard.getCadenaMontajeDeportivos().getVehiculo() == null
            || this.dashBoard.getCadenaMontajeFurgonetas().getVehiculo() == null)
        {
            System.err.println("No se puede iniciar la simulacion. Asegurese de que las tres cadenas de montaje tienen un vehiculo asignado:");
            System.err.println(String.format(
                "Estado actual -> Turismos: %s | Deportivos: %s | Furgonetas: %s",
                this.dashBoard.getCadenaMontajeTutismos().getVehiculo() != null ? "OK" : "SIN VEHICULO",
                this.dashBoard.getCadenaMontajeDeportivos().getVehiculo() != null ? "OK" : "SIN VEHICULO",
                this.dashBoard.getCadenaMontajeFurgonetas().getVehiculo() != null ? "OK" : "SIN VEHICULO"
            ));
        } 
        else 
        {
            System.out.println("Se empieza la simulacion compleja");
            try 
            {
                this.asignarOperadoresEnCintasDeMontaje();
                
                while (true) 
                {
                    this.ejecutarMontajes(this.EJECUTAR_MONTAJE_TURISMOS);
                    this.ejecutarMontajes(this.EJECUTAR_MONTAJE_FURGONETAS);
                    this.ejecutarMontajes(this.EJECUTAR_MONTAJE_DEPORTIVOS);
                    
                    if (this.estanLosMontajesTerminados())
                    {
                        this.extraerVehiculosDeMontajes();
                        break;
                    }
                }
            } catch (InterruptedException e) {
                // Error si se interumpe el hilo de espera.
                System.err.println("Ejecucion parada por el usuario");
            } finally {
                this.extraerOperadoresDeCadenasDeMontaje();
                System.out.print("Simulacion acabada. ");
            }
        }
    }
    
    /**
     * Metodo que espera la confirmacion del usuario y retorna la vista del menu principal.
     */
    @Override
    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        
        System.out.println("Pulse enter para continuar");
        escaner.nextLine();
        
        return new VistaMenuPrincipalConsola(
            this.gestionTrabjadores,
            this.almacen,
            this.dashBoard
        );
    }
    
    /**
     * Metodo protegido que ejecuta un paso de montaje en la cadena indicada, gestionando errores con mecanicos y administradores.
     */
    protected void ejecutarMontajes(int opcion) throws InterruptedException
    {
        GestorPlanta gestor = null;
        AdministradorSistema administradorSistema = null;
        Mecanico mecanico = null;
        
        do 
        {
            try 
            {
                // Ejecutamos normalmente la cadena de montaje (SIMPLE, COMPLEJA, MUY COMPLEJA)
                switch(opcion)
                {
                    case 0:
                        System.out.printf(
                            "Ejecutamos paso de fabricacion al turismo, el turismo se encuentra en el paso %s\n",
                            this.dashBoard.getCadenaMontajeTutismos().getEstadoDelVehiculo()
                        );
                        this.scheduler.ejecutarMontajeTurismo();
                    break;
                        
                    case 1:
                        System.out.printf(
                            "Ejecutamos paso de fabricacion al deportivo, el deportivo se encuentra en el paso %s\n",
                            this.dashBoard.getCadenaMontajeDeportivos().getEstadoDelVehiculo()
                        );
                        this.scheduler.ejecutarMontajeDeportivo();
                    break;
                        
                    case 2:
                        System.out.printf(
                            "Ejecutamos paso de fabricacion a la furgoneta, la furgoneta se encuentra en el paso %s\n",
                            this.dashBoard.getCadenaMontajeFurgonetas().getEstadoDelVehiculo()
                        );
                        this.scheduler.ejecutarMontajeFurgonetas();
                    break;
                }
                System.out.println("Paso ejecutado correctamente");
                break;
            } 
            catch (IllegalStateException e)
            {
                // Manejamos a un mecanico si se estropea una cadena (COMPLEJA, MUY COMPLEJA)
                gestor = this.gestionTrabjadores.extraerGestorPlanta();
                
                System.err.println(e.getMessage());
                System.out.println("Gestor llama a tecnico");
                mecanico = gestor.llamarMecanicoAleatorio(this.gestionTrabjadores);
                
                System.out.println(mecanico);
                System.out.println("Se repara la cadena de montaje");
                Thread.sleep(mecanico.getTiempoDedicacion());
                System.out.println("Cadena de montaje reparada");
                
                mecanico.setNumeroReparacionesRealizas(mecanico.getNumeroReparacionesRealizas() + 1);
                gestor.reinsertarTrabajador(this.gestionTrabjadores, mecanico);
                
                this.gestionTrabjadores.agregar(gestor);
            }
            catch (ServiceUnavailableException e)
            {
                // Manejamos al administrador de sistema si ocurre un apagon (MUY COMPLEJA)
                gestor = this.gestionTrabjadores.extraerGestorPlanta();
                
                System.err.println(e.getMessage());
                System.out.println("Gestor llama a administrador del sistema");
                administradorSistema = gestor.llamarAdministradorSistema(this.gestionTrabjadores);
                
                System.out.println(administradorSistema);
                
                System.out.println("Se empieza a arreglar el sistema de geston");
                administradorSistema.arreglarGestion();
                System.out.println("Sistema de gestion reparado");
                
                System.out.println("Se empieza a arreglar el sistema de montaje");
                administradorSistema.arreglarMontaje();
                System.out.println("Sistema de montaje reparado");
                
                System.out.println("Apagon arreglado correctamente");
                gestor.reinsertarTrabajador(this.gestionTrabjadores, administradorSistema);
                
                this.gestionTrabjadores.agregar(gestor);
            }
        } while (true);
    }
    
    /**
     * Metodo protegido que asigna operarios a las tres cadenas de montaje a traves del gestor de planta.
     */
    protected void asignarOperadoresEnCintasDeMontaje()
    {
        GestorPlanta gestor = this.gestionTrabjadores.extraerGestorPlanta();
        
        System.out.println("Operarios se asignan al robot");
        
        gestor.asignarOperadoresConCadenaDeMontaje(
            this.dashBoard.getCadenaMontajeTutismos(), 
            this.gestionTrabjadores
        );
        gestor.asignarOperadoresConCadenaDeMontaje(
            this.dashBoard.getCadenaMontajeFurgonetas(), 
            this.gestionTrabjadores
        );
        gestor.asignarOperadoresConCadenaDeMontaje(
            this.dashBoard.getCadenaMontajeDeportivos(), 
            this.gestionTrabjadores
        );
        
        System.out.println("Cadenas de montaje listas:");
        System.out.println(this.dashBoard.getCadenaMontajeTutismos().toString());
        System.out.println(this.dashBoard.getCadenaMontajeDeportivos().toString());
        System.out.println(this.dashBoard.getCadenaMontajeFurgonetas().toString());
        
        this.gestionTrabjadores.agregar(gestor);
    }
    
    /**
     * Metodo protegido que extrae los operarios de las tres cadenas de montaje y los reinserta en el sistema.
     */
    protected void extraerOperadoresDeCadenasDeMontaje()
    {
        GestorPlanta gestor = this.gestionTrabjadores.extraerGestorPlanta();
        
        System.out.println("Los operarios abandonan los robots");
        
        gestor.extraerOperadoresDeCadenaDeMontaje(
            this.dashBoard.getCadenaMontajeTutismos(), 
            this.gestionTrabjadores
        );
        gestor.extraerOperadoresDeCadenaDeMontaje(
            this.dashBoard.getCadenaMontajeFurgonetas(), 
            this.gestionTrabjadores
        );
        gestor.extraerOperadoresDeCadenaDeMontaje(
            this.dashBoard.getCadenaMontajeDeportivos(), 
            this.gestionTrabjadores
        );
        
        this.gestionTrabjadores.agregar(gestor);
    }
    
    /**
     * Metodo protegido que extrae los vehiculos terminados de las tres cadenas de montaje y los agrega al almacen.
     */
    protected void extraerVehiculosDeMontajes()
    {
        GestorPlanta gestor = this.gestionTrabjadores.extraerGestorPlanta();
        
        System.out.println("Montaje terminado, los vehiculos se extraen de las cadenas de montaje");
        
        this.almacen.agregarVehiculo(gestor.extraerVehiculoDeMontaje(this.dashBoard.getCadenaMontajeTutismos()));
        this.almacen.agregarVehiculo(gestor.extraerVehiculoDeMontaje(this.dashBoard.getCadenaMontajeFurgonetas()));
        this.almacen.agregarVehiculo(gestor.extraerVehiculoDeMontaje(this.dashBoard.getCadenaMontajeDeportivos()));
        
        this.gestionTrabjadores.agregar(gestor);
    }
    
    /**
     * Metodo protegido que comprueba si los montajes de las tres cadenas han terminado.
     */
    protected boolean estanLosMontajesTerminados() {
        return this.dashBoard.getCadenaMontajeTutismos().isMontajeTerminado()
            && this.dashBoard.getCadenaMontajeDeportivos().isMontajeTerminado()
            && this.dashBoard.getCadenaMontajeFurgonetas().isMontajeTerminado();
    }
}
