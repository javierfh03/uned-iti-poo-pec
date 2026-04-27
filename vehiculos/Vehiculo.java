package vehiculos;


/**
 * Write a description of class Vehiculo here.
 *
 * @author ffraga15
 * @version 1.0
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
    
    public String getColor()
    {
        return color;
    }

    public int getNumeroPlazas()
    {
        return numeroPlazas;
    }

    public double getPeso()
    {
        return peso;
    }

    public double getPesoMaximo()
    {
        return pesoMaximo;
    }

    public EstadoVehiculo getEstadoVehiculo()
    {
        return estadoVehiculo;
    }

    public Tapiceria getTapiceria()
    {
        return tapiceria;
    }

    public Motor getMotor()
    {
        return motor;
    }
    
    public Rueda getRueda()
    {
        return rueda;
    }
    
    public void siguienteEstado()
    {
        switch (this.estadoVehiculo) {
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
