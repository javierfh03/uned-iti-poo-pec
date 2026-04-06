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
        String color
    ) 
    {
        this.numeroPlazas = numeroPlazas;
        this.peso = peso;
        this.pesoMaximo = pesoMaximo;
        this.color = color;
        this.estadoVehiculo = EstadoVehiculo.CHASIS;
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

    public void setNumeroPlazas(int numeroPlazas)
    {
        this.numeroPlazas = numeroPlazas;
    }

    public void setTapiceria(Tapiceria tapiceria)
    {
        this.tapiceria = tapiceria;
    }

    public void setMotor(Motor motor)
    {
        this.motor = motor;
    }
    
    public void setRueda(Rueda rueda)
    {
        this.rueda = rueda;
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
        }
    }
    
    public String toString()
    {
        return String.format(
            "Vehiculo: " +
            "\n  - tipo: %s" +
            "\n  - plazas: %d" +
            "\n  - peso: %.2f Kg" +
            "\n  - peso maximo: %.2f Kg" +
            "\n  - color: %s" +
            "\n  - estado: %s" +
            "\n  - tapiceria: %s" +
            "\n  - motor: %s" +
            "\n  - rueda: %s" +
            "\n\n",
            this.getClass().getSimpleName(),
            this.numeroPlazas,
            this.peso,
            this.pesoMaximo,
            this.color,
            this.estadoVehiculo,
            this.tapiceria != null ? this.tapiceria : "Tapiceria sin estabñecer",
            this.motor != null ? this.motor : "Motor sin establecer",
            this.rueda != null ? this.rueda : "Rueda sin establecer"
        );
    }
}
