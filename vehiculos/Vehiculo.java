package vehiculos;

/**
 * Clase abstracta que define los atributos y comportamientos comunes de todos los vehiculos.
 */
public abstract class Vehiculo
{
    protected int numeroPlazas;
    protected double peso;
    protected double pesoMaximo;
    protected String color;
    protected EstadoVehiculo estadoVehiculo;
    protected Tapiceria tapiceria;
    protected Motor motor;
    protected Rueda rueda;

    /**
     * Constructor de la clase que inicializa las propiedades basicas del vehiculo y establece su estado inicial.
     */
    public Vehiculo(
        int numeroPlazas, 
        double peso, 
        double pesoMaximo, 
        String color,
        Motor motor,
        Tapiceria tapiceria,
        Rueda rueda
    ) 
    {
        this.numeroPlazas = numeroPlazas;
        this.peso = peso;
        this.pesoMaximo = pesoMaximo;
        this.color = color;
        this.estadoVehiculo = EstadoVehiculo.CHASIS;
        this.motor = motor;
        this.tapiceria = tapiceria;
        this.rueda = rueda;
    }
    
    /**
     * Metodo que retorna el color del vehiculo.
     */
    public String getColor()
    {
        return color;
    }

    /**
     * Metodo que retorna el numero de plazas del vehiculo.
     */
    public int getNumeroPlazas()
    {
        return numeroPlazas;
    }

    /**
     * Metodo que retorna el peso actual del vehiculo.
     */
    public double getPeso()
    {
        return peso;
    }

    /**
     * Metodo que retorna el peso maximo permitido para el vehiculo.
     */
    public double getPesoMaximo()
    {
        return pesoMaximo;
    }

    /**
     * Metodo que retorna el estado actual de ensamblaje del vehiculo.
     */
    public EstadoVehiculo getEstadoVehiculo()
    {
        return estadoVehiculo;
    }

    /**
     * Metodo que retorna la tapiceria instalada en el vehiculo.
     */
    public Tapiceria getTapiceria()
    {
        return tapiceria;
    }

    /**
     * Metodo que retorna el motor instalado en el vehiculo.
     */
    public Motor getMotor()
    {
        return motor;
    }
    
    /**
     * Metodo que retorna el tipo de rueda que lleva el vehiculo.
     */
    public Rueda getRueda()
    {
        return rueda;
    }
    
    /**
     * Metodo que avanza el estado de ensamblaje del vehiculo al siguiente paso de la cadena.
     */
    public void siguienteEstado()
    {
        switch (this.estadoVehiculo) 
        {
            case EstadoVehiculo.CHASIS:
                this.estadoVehiculo = EstadoVehiculo.MOTOR;
                break;
            case EstadoVehiculo.MOTOR:
                this.estadoVehiculo = EstadoVehiculo.TAPICERIA;
                break;
            case EstadoVehiculo.TAPICERIA:
                this.estadoVehiculo = EstadoVehiculo.RUEDAS;
                break;
            case EstadoVehiculo.RUEDAS:
                this.estadoVehiculo = EstadoVehiculo.COMPLETO;
                break;
        }
    }
    
    /**
     * Metodo que genera una representacion en texto del vehiculo y sus componentes.
     */
    @Override
    public String toString() 
    {
        return String.format(
            "Vehiculo: %s - Plazas: %d - Peso: %.2f Kg - Peso Max: %.2f Kg - Color: %s - Estado: %s\n\t%s\n\t%s\n\tTapiceria: %s",
            this.getClass().getSimpleName(),
            this.numeroPlazas,
            this.peso,
            this.pesoMaximo,
            this.color,
            this.estadoVehiculo,
            this.rueda.toString(),
            this.motor.toString(),
            this.tapiceria
        );
    }
}