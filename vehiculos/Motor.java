package vehiculos;


/**
 * Write a description of class Motor here.
 *
 * @author ffraga15
 * @version 1.0
 */
public abstract class Motor
{
    protected double cilindarda;
    protected double potencia;
    protected int numeroCilindros;
    
    public Motor (double cilindarda, double potencia, int numeroCilindros) 
    {
        this.cilindarda = cilindarda;
        this.potencia = potencia;
        this.numeroCilindros = numeroCilindros;
    }
    
    public double getCilindrada() {
        return this.cilindarda;
    }

    public double getPotencia() {
        return this.potencia;
    }

    public int getNumeroCilindros() {
        return this.numeroCilindros;
    }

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