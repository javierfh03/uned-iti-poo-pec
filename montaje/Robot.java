package montaje;

import trabajadores.Operario;
import vehiculos.Vehiculo;
import vehiculos.Motor;
import vehiculos.Tapiceria;
import vehiculos.Rueda;

/**
 * Write a description of class Robots here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Robot
{
    private Operario operarioAsignado;
    private TipoRobot tipoRobot;
    
    public Robot (TipoRobot tipoRobot)
    {
        this.operarioAsignado = null;
        this.tipoRobot = tipoRobot;
    }
    
    public void ensamblarComponente(Vehiculo vehiculo)
    {
        try {
            Thread.sleep(this.operarioAsignado.getTiempoDedicacion()); 
            
            vehiculo.siguienteEstado();
            this.operarioAsignado.setNumeroMontajesRealizados(
                this.operarioAsignado.getNumeroMontajesRealizados() + 1
            );
        } catch (InterruptedException e) {
            System.err.println("¡Error! Montaje interrumpido.");
        }
    }
    
    public void setOperario(Operario operarioAsignado) 
    {
        this.operarioAsignado = operarioAsignado;
    }
    
    public Operario extraerOperario()
    {
        Operario operarioParaExtraer = this.operarioAsignado;
        
        this.operarioAsignado = null;
        
        return operarioParaExtraer;
    }
    
    public String toString() 
    {
        String infoOperario = (this.operarioAsignado != null) 
            ? this.operarioAsignado.toString()
            : "LIBRE";
    
        return String.format(
            "Robot: Tipo: %s - [%s]",
            this.tipoRobot,
            infoOperario
        );
    }
}