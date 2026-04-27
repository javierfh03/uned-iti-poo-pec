package interfaz;


import gestion.GestionTrabajadores;
import gestion.Almacen;
import gestion.DashBoard;
import gestion.SchedulerComplejo;


/**
 * Write a description of class VistaSimuladorSimpleConsola here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VistaSimuladorComplejaConsola extends VistaSimuladorConsola 
{
    public VistaSimuladorComplejaConsola(
        GestionTrabajadores gestionTrabjadores, 
        Almacen almacen, 
        DashBoard dashBoard
    ) 
    {
        super(
            gestionTrabjadores, 
            almacen, 
            dashBoard,
            new SchedulerComplejo(gestionTrabjadores, almacen, dashBoard)
        );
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
}