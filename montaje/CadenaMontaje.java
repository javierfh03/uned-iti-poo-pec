package montaje;

import trabajadores.Operario;

import vehiculos.Vehiculo;
import vehiculos.Motor;
import vehiculos.Tapiceria;
import vehiculos.Rueda;
import vehiculos.EstadoVehiculo;

/**
 * Write a description of class CadenaMontajeBase here.
 *
 * @author ffraga15
 * @version (a version number or a date)
 */
public class CadenaMontaje<T extends Vehiculo>
{
    private Robot robotChasis;
    private Robot robotMotor;
    private Robot robotTapiceria;
    private Robot robotRuedas;
    private HistoricoVehiculos historicoVehiculos;
    private T vehiculoEnConstruccion;
    private boolean montajeTerminado;
    
    public CadenaMontaje(HistoricoVehiculos historicoVehiculos)
    {
        this.robotChasis = new Robot(TipoRobot.CHASIS);
        this.robotMotor = new Robot(TipoRobot.MOTOR);
        this.robotTapiceria = new Robot(TipoRobot.TAPICERIA);
        this.robotRuedas = new Robot(TipoRobot.RUEDAS);
        this.montajeTerminado = false;
        this.historicoVehiculos = historicoVehiculos;
    }
    
    public void asignarOperadoresConRobots(Operario[] operarios)
    {
        if (operarios.length == 4) 
        {
            robotChasis.setOperario(operarios[0]);
            robotMotor.setOperario(operarios[1]);
            robotTapiceria.setOperario(operarios[2]);
            robotRuedas.setOperario(operarios[3]);
        } 
        else
        {
            throw new IllegalStateException(
                String.format(
                    "Distinto numero de robots (4) que de operarios (%d)",
                    operarios.length
                )
            );
        }
    }
    
    public void ejecutarPaso() 
    {
        if (vehiculoEnConstruccion == null)
        {
            throw new IllegalStateException("No hay vehculo asociado en la cadena");
        }
        
        switch (vehiculoEnConstruccion.getEstadoVehiculo()) 
        {
            case EstadoVehiculo.CHASIS:
                this.robotChasis.ensamblarComponente(this.vehiculoEnConstruccion);
                break;
            case EstadoVehiculo.MOTOR:
                this.robotMotor.ensamblarComponente(this.vehiculoEnConstruccion);
                break;
            case EstadoVehiculo.TAPICERIA:
                this.robotTapiceria.ensamblarComponente(this.vehiculoEnConstruccion);
                break;
            case EstadoVehiculo.RUEDAS:
                this.robotRuedas.ensamblarComponente(this.vehiculoEnConstruccion);
                break;
            case EstadoVehiculo.COMPLETO:
                this.montajeTerminado = true;
                this.historicoVehiculos.guardarVehiculo(vehiculoEnConstruccion);
                break;
        }
    }
    
    public Operario[] extraerOperarios()
    {
        Operario[] operariosCadena = new Operario[] 
        {
            this.robotChasis.extraerOperario(),
            this.robotMotor.extraerOperario(),
            this.robotTapiceria.extraerOperario(),
            this.robotRuedas.extraerOperario(),
        };
        
        return operariosCadena;
    }
    
    public void reiniciarCadena() 
    {
        this.montajeTerminado = false;
        this.vehiculoEnConstruccion = null;
    }

    public void setVehiculoEnConstruccion(T vehiculo) 
    {
        this.vehiculoEnConstruccion = vehiculo;
    }
    
    public Vehiculo getVehiculo() 
    {
        return this.vehiculoEnConstruccion;
    }
    
    public boolean isMontajeTerminado()
    {
        return this.montajeTerminado;
    }
    
    public EstadoVehiculo getEstadoDelVehiculo() 
    {
        return vehiculoEnConstruccion.getEstadoVehiculo();
    }
    
    public HistoricoVehiculos getHistoricoVehiculos()
    {
        return this.historicoVehiculos;
    }
    
    public String toString() 
    {
        String infoVehiculo = (this.vehiculoEnConstruccion != null) 
            ? this.vehiculoEnConstruccion.toString() 
            : "VACÍA (Sin vehiculo)";
    
        return String.format(
            "CadenaMontaje: \n\t- [ %s ] \n\t- [ %s ] \n\t- [ %s ] \n\t- [ %s ] \n\t- %s",
            this.robotChasis,
            this.robotMotor,
            this.robotTapiceria,
            this.robotRuedas,
            infoVehiculo
        );
    }
}
