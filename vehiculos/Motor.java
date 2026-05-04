package vehiculos;

/**
 * Clase abstracta que define las caracteristicas base de un motor.
 */
public abstract class Motor
{
    protected double cilindarda;
    protected double potencia;
    protected int numeroCilindros;
    
    /**
     * Constructor de la clase que inicializa la cilindrada, potencia y numero de cilindros del motor.
     */
    public Motor (double cilindarda, double potencia, int numeroCilindros) 
    {
        this.cilindarda = cilindarda;
        this.potencia = potencia;
        this.numeroCilindros = numeroCilindros;
    }
    
    /**
     * Metodo que retorna la cilindrada del motor.
     */
    public double getCilindrada() 
    {
        return this.cilindarda;
    }

    /**
     * Metodo que retorna la potencia del motor en caballos de vapor (CV).
     */
    public double getPotencia() 
    {
        return this.potencia;
    }

    /**
     * Metodo que retorna el numero de cilindros del motor.
     */
    public int getNumeroCilindros() 
    {
        return this.numeroCilindros;
    }

    /**
     * Metodo que genera una representacion en texto de las especificaciones del motor.
     */
    public String toString() 
    {
        return String.format(
            "Motor: %s - Cilindrada: %.1f L - Potencia: %.1f CV - Cilindros: %d",
            this.getClass().getSimpleName(),
            this.cilindarda,
            this.potencia,
            this.numeroCilindros
        );
    }
}