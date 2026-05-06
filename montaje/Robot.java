package montaje;

import trabajadores.Operario;
import vehiculos.Vehiculo;
import vehiculos.Motor;
import vehiculos.Tapiceria;
import vehiculos.Rueda;

/**
 * Clase que representa un robot de la cadena de montaje encargado de ensamblar un componente especifico.
 */
public class Robot
{
    private Operario operarioAsignado;
    private TipoRobot tipoRobot;
    
    /**
     * Constructor de la clase que inicializa el robot con su tipo y sin operario asignado.
     */
    public Robot (TipoRobot tipoRobot)
    {
        this.operarioAsignado = null;
        this.tipoRobot = tipoRobot;
    }
    
    /**
     * Metodo que ensambla el componente correspondiente en el vehiculo, simulando el tiempo de dedicacion del operario.
     */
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
    
    /**
     * Metodo que asigna un operario al robot.
     */
    public void setOperario(Operario operarioAsignado) 
    {
        this.operarioAsignado = operarioAsignado;
    }
    
    /**
     * Metodo que extrae y retorna el operario asignado al robot, dejandolo libre.
     */
    public Operario extraerOperario()
    {
        Operario operarioParaExtraer = this.operarioAsignado;
        
        this.operarioAsignado = null;
        
        return operarioParaExtraer;
    }
    
    /**
     * Metodo que genera una representacion en texto del robot y su operario asignado.
     */
    @Override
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