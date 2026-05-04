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
 * Write a description of class VistaSimuladorConsola here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public abstract class VistaSimuladorConsola extends Vista
{
    protected Scheduler scheduler;
    
    protected static int EJECUTAR_MONTAJE_TURISMOS = 0;
    protected static int EJECUTAR_MONTAJE_DEPORTIVOS = 1;
    protected static int EJECUTAR_MONTAJE_FURGONETAS = 2;
    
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
    
    public void pintarVista()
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
            
        } catch (IllegalStateException e) {
            System.err.println(e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("Ejecucion parada por el usuario");
        } finally {
            this.extraerOperadoresDeCadenasDeMontaje();
        }
    }
    
    public Vista manejarEntrada()
    {
        Scanner escaner = new Scanner(System.in);
        
        System.out.println("Simulacion simple acabada, pulse enter para continuar");
        escaner.nextLine();
        
        return new VistaMenuPrincipalConsola(
            this.gestionTrabjadores,
            this.almacen,
            this.dashBoard
        );
    }
    
    protected void ejecutarMontajes(int opcion) throws InterruptedException
    {
        GestorPlanta gestor = null;
        AdministradorSistema administradorSistema = null;
        Mecanico mecanico = null;
        
        do 
        {
            try 
            {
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
                gestor = this.gestionTrabjadores.extraerGestorPlanta();
                
                System.err.println(e.getMessage());
                System.out.println("Gestor llama a tecnico");
                mecanico = gestor.llamarMecanicoAleatorio(this.gestionTrabjadores);
                
                System.out.println(mecanico);
                System.out.println("Se repara la cadena de montaje");
                Thread.sleep(mecanico.getTiempoDedicacion());
                System.out.println("Cadena de montaje reparada");
                
                gestor.reinsertarTrabajador(this.gestionTrabjadores, mecanico);
                
                this.gestionTrabjadores.agregar(gestor);
            }
            catch (ServiceUnavailableException e)
            {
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
    
    protected void extraerVehiculosDeMontajes()
    {
        GestorPlanta gestor = this.gestionTrabjadores.extraerGestorPlanta();
        
        System.out.println("Montaje terminado, los vehiculos se extraen de las cadenas de montaje");
        
        this.almacen.agregarVehiculo(gestor.extraerVehiculoDeMontaje(this.dashBoard.getCadenaMontajeTutismos()));
        this.almacen.agregarVehiculo(gestor.extraerVehiculoDeMontaje(this.dashBoard.getCadenaMontajeFurgonetas()));
        this.almacen.agregarVehiculo(gestor.extraerVehiculoDeMontaje(this.dashBoard.getCadenaMontajeDeportivos()));
        
        this.gestionTrabjadores.agregar(gestor);
    }
    
    protected boolean estanLosMontajesTerminados() {
        return this.dashBoard.getCadenaMontajeTutismos().isMontajeTerminado()
            && this.dashBoard.getCadenaMontajeDeportivos().isMontajeTerminado()
            && this.dashBoard.getCadenaMontajeFurgonetas().isMontajeTerminado();
    }
}