package montaje;

import trabajadores.Operario;

import vehiculos.Vehiculo;
import vehiculos.Motor;
import vehiculos.Tapiceria;
import vehiculos.Rueda;
import vehiculos.EstadoVehiculo;

/**
 * Clase que gestiona el proceso de ensamblaje de un vehiculo mediante el uso de robots y operarios.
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
    
    /**
     * Constructor de la clase que inicializa la cadena de montaje con sus cuatro robots y el historico de vehiculos.
     */
    public CadenaMontaje(HistoricoVehiculos historicoVehiculos)
    {
        this.robotChasis = new Robot(TipoRobot.CHASIS);
        this.robotMotor = new Robot(TipoRobot.MOTOR);
        this.robotTapiceria = new Robot(TipoRobot.TAPICERIA);
        this.robotRuedas = new Robot(TipoRobot.RUEDAS);
        this.montajeTerminado = false;
        this.historicoVehiculos = historicoVehiculos;
    }
    
    /**
     * Metodo que asigna un array de operarios a los robots de la cadena de montaje.
     */
    public void asignarOperadoresConRobots(Operario[] operarios) throws IllegalStateException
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
    
    /**
     * Metodo que ejecuta el siguiente paso de ensamblaje segun el estado actual del vehiculo.
     */
    public void ejecutarPaso() throws IllegalStateException
    {
        if (this.vehiculoEnConstruccion == null)
        {
            throw new IllegalStateException("No hay vehculo asociado en la cadena");
        }
        
        switch (this.vehiculoEnConstruccion.getEstadoVehiculo()) 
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
    
    /**
     * Metodo que extrae y retorna los operarios asignados a cada robot de la cadena.
     */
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
    
    /**
     * Metodo que reinicia la cadena de montaje dejandola lista para un nuevo vehiculo.
     */
    public void reiniciarCadena() 
    {
        this.montajeTerminado = false;
        this.vehiculoEnConstruccion = null;
    }

    /**
     * Metodo que establece el vehiculo que sera ensamblado en la cadena de montaje.
     */
    public void setVehiculoEnConstruccion(T vehiculo) 
    {
        this.vehiculoEnConstruccion = vehiculo;
    }
    
    /**
     * Metodo que retorna el vehiculo actualmente en construccion.
     */
    public Vehiculo getVehiculo() 
    {
        return this.vehiculoEnConstruccion;
    }
    
    /**
     * Metodo que retorna si el montaje del vehiculo ha terminado.
     */
    public boolean isMontajeTerminado()
    {
        return this.montajeTerminado;
    }
    
    /**
     * Metodo que retorna el estado de ensamblaje actual del vehiculo en construccion.
     */
    public EstadoVehiculo getEstadoDelVehiculo() 
    {
        if (this.vehiculoEnConstruccion == null)
        {
            throw new IllegalStateException("No hay vehculo asociado en la cadena");
        }
        
        return vehiculoEnConstruccion.getEstadoVehiculo();
    }
    
    /**
     * Metodo que retorna el historico de vehiculos asociado a la cadena.
     */
    public HistoricoVehiculos getHistoricoVehiculos()
    {
        return this.historicoVehiculos;
    }
    
    /**
     * Metodo que genera una representacion en texto de la cadena de montaje y sus componentes.
     */
    @Override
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